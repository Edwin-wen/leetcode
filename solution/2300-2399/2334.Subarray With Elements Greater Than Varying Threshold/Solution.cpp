// clang-format off
// ============================================================================
// 2334. 元素值大于变化阈值的子数组 - 方法一：排序 + 并查集
// 【题目描述】
// 给你一个整数数组 nums 和一个整数 threshold 。
//
// 找到长度为 k 的 nums 子数组，满足数组中 每个 元素都 大于 threshold / k 。
//
// 请你返回满足要求的 任意 子数组的 大小 。如果没有这样的子数组，返回 -1 。
//
// 子数组 是数组中一段连续非空的元素序列。
//
// 示例 1：
//
// 输入：nums = [1,3,4,3,1], threshold = 6
// 输出：3
// 解释：子数组 [3,4,3] 大小为 3 ，每个元素都大于 6 / 3 = 2 。
// 注意这是唯一合法的子数组。
//
// 示例 2：
//
// 输入：nums = [6,5,6,5,8], threshold = 7
// 输出：1
// 解释：子数组 [8] 大小为 1 ，且 8 > 7 / 1 = 7 。所以返回 1 。
// 注意子数组 [6,5] 大小为 2 ，每个元素都大于 7 / 2 = 3.5 。
// 类似的，子数组 [6,5,6] ，[6,5,6,5] ，[6,5,6,5,8] 都是符合条件的子数组。
// 所以返回 2, 3, 4 和 5 都可以。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i], threshold <= 10^9
//
// 【算法思路】
// 将所有元素按值从大到小排序后依次激活，并用带大小统计的并查集维护相邻已激活元素组成的连通段。
// 当激活下标 i（值为 v）并与左右已激活的邻居 i-1、i+1 合并后，v 恰好是其所在连通段的最小值。
// 记该连通段长度为 sz = size[find(i)]，若 v > threshold / sz（等价于 v * sz > threshold），则该段即为合法子数组，直接返回 sz。
// 【图示推演】
// nums = [1, 3, 4, 3, 1], threshold = 6
// 降序激活: (4,idx=2) -> 段[2], sz=1, 4 > 6/1? 否
//           (3,idx=1) -> 合并[1,2], sz=2, 3 > 6/2? 否
//           (3,idx=3) -> 合并[1,2,3], sz=3, 3 > 6/3=2? 是 => 返回 3
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序占主导，并查集合并近乎 O(n)。
// 空间复杂度：O(n)，并查集数组、排序数组及访问标记均为 O(n)。
// ============================================================================
// clang-format on

using pii = pair<int, int>;

class Solution {
public:
    vector<int> p;
    vector<int> size;

    int validSubarraySize(vector<int>& nums, int threshold) {
        int n = nums.size();
        p.resize(n);
        for (int i = 0; i < n; ++i) p[i] = i;
        size.assign(n, 1);
        vector<pii> arr(n);
        for (int i = 0; i < n; ++i) arr[i] = {nums[i], i};
        // 按元素值升序排序后倒序遍历，即从大到小激活元素
        sort(arr.begin(), arr.end());
        vector<bool> vis(n);
        for (int j = n - 1; ~j; --j) {
            int v = arr[j].first, i = arr[j].second;
            // 与左右已激活邻居合并，使当前 v 成为连通段最小值
            if (i && vis[i - 1]) merge(i, i - 1);
            if (j < n - 1 && vis[i + 1]) merge(i, i + 1);
            // 检查当前连通段最小值是否大于 threshold / 段长
            if (v > threshold / size[find(i)]) return size[find(i)];
            vis[i] = true;
        }
        return -1;
    }

    int find(int x) {
        if (p[x] != x) p[x] = find(p[x]);
        return p[x];
    }

    void merge(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) return;
        p[pa] = pb;
        size[pb] += size[pa];
    }
};