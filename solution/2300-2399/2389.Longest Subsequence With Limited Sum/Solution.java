// clang-format off
// ============================================================================
// 2389. 和有限的最长子序列 - 方法一：排序 + 前缀和 + 二分查找
// 【算法思路】
// 要使元素和不超过上限 queries[i] 且子序列长度最大，贪心策略必然是优先选择 nums 中最小的若干元素。
// 将 nums 升序排序并原地求前缀和，前缀和数组单调递增；对每个查询 q，二分查找第一个大于 q 的位置，其下标即为最多可选的元素个数。
// 【图示推演】
// 以 nums = [4, 5, 2, 1], queries = [3, 10, 21] 为例：
//   升序排序：nums = [1, 2, 4, 5]
//   前缀和：  pre  = [1, 3, 7, 12]
//   q=3  -> 首个 >3 的下标为 2 (选 1,2)
//   q=10 -> 首个 >10 的下标为 3 (选 1,2,4)
//   q=21 -> 首个 >21 的下标为 4 (全选)
// 【复杂度分析】
// 时间复杂度：O((n + m) log n)，排序耗时 O(n log n)，m 次二分查找耗时 O(m log n)。
// 空间复杂度：O(log n)（原地前缀和，不计返回数组与排序栈空间）。
// ============================================================================
// clang-format on

class Solution {
    public int[] answerQueries(int[] nums, int[] queries) {
        Arrays.sort(nums);
        for (int i = 1; i < nums.length; ++i) {
            // 排序后原地累加得到前缀和数组
            nums[i] += nums[i - 1];
        }
        int m = queries.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            // 二分定位 queries[i]+1 的插入点，得到最大可选个数
            int j = Arrays.binarySearch(nums, queries[i] + 1);
            ans[i] = j < 0 ? -j - 1 : j;
        }
        return ans;
    }
}