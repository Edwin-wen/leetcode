// clang-format off
// ============================================================================
// 697. 数组的度 - 方法一：哈希表统计频次与首末下标
//
// 【算法思路】
// 数组的「度」定义为数组中出现频次最高的元素的出现次数 degree。若一个子数组与原数组拥有相同的度，它必须完整包含至少一个频次等于 degree 的元素（众数）的所有出现位置。
// 因此，对每个众数 v，包含它的最短连续子数组恰好从其首次出现下标 left[v] 到末次出现下标 right[v]，长度为 right[v] - left[v] + 1。
// 一次遍历数组用三个哈希表分别记录每个数的出现次数 cnt、首次下标 left 与末次下标 right，同时维护最大频次 degree；再筛选所有 cnt[v] == degree 的元素，取区间长度最小值即可。
//
// 【图示推演】
// 示例：nums = [1, 2, 2, 3, 1]
// 一次遍历后：
//   1: cnt=2, left=0, right=4 -> 区间 [0..4] 长度 5
//   2: cnt=2, left=1, right=2 -> 区间 [1..2] 长度 2
//   3: cnt=1, left=3, right=3
// 最大度 degree = 2，候选众数为 1 与 2 -> 取 min(5, 2) = 2（对应子数组 [2, 2]）
//
// 【复杂度分析】
// - 时间复杂度：O(n)，两次线性遍历，哈希表查询和更新均为均摊 O(1)。
// - 空间复杂度：O(n)，哈希表 cnt、left、right 最多存储 n 个不同元素。
// ============================================================================
// clang-format on

class Solution {
public:
    int findShortestSubArray(vector<int>& nums) {
        unordered_map<int, int> cnt;
        unordered_map<int, int> left;
        unordered_map<int, int> right;
        int degree = 0;
        for (int i = 0; i < nums.size(); ++i) {
            int v = nums[i];
            // 统计频次并同步更新全局最大度 degree
            degree = max(degree, ++cnt[v]);
            // 仅在首次遇到元素 v 时记录其左端点 left[v]
            if (!left.count(v)) {
                left[v] = i;
            }
            // 每次遇到 v 都刷新其最右出现下标 right[v]
            right[v] = i;
        }
        int ans = 1e6;
        for (int v : nums) {
            if (cnt[v] == degree) {
                int t = right[v] - left[v] + 1;
                // 对所有达到最大度的元素计算首末跨度并取最小长度
                if (ans > t) {
                    ans = t;
                }
            }
        }
        return ans;
    }
};