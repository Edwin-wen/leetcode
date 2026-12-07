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

class Solution {
    private int[] p;
    private int[] size;

    public int validSubarraySize(int[] nums, int threshold) {
        int n = nums.length;
        p = new int[n];
        size = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
            size[i] = 1;
        }
        int[][] arr = new int[n][2];
        for (int i = 0; i < n; ++i) {
            arr[i][0] = nums[i];
            arr[i][1] = i;
        }
        // 按元素值降序排列，依次激活并合并相邻已激活块
        Arrays.sort(arr, (a, b) -> b[0] - a[0]);
        boolean[] vis = new boolean[n];
        for (int[] e : arr) {
            int v = e[0], i = e[1];
            // 与左右已激活邻居合并并累加连通块大小
            if (i > 0 && vis[i - 1]) {
                merge(i, i - 1);
            }
            if (i < n - 1 && vis[i + 1]) {
                merge(i, i + 1);
            }
            // 若当前最小值 v > threshold / 块长则直接返回块长
            if (v > threshold / size[find(i)]) {
                return size[find(i)];
            }
            vis[i] = true;
        }
        return -1;
    }

    private int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    private void merge(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return;
        }
        p[pa] = pb;
        size[pb] += size[pa];
    }
}