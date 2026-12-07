// clang-format off
// ============================================================================
// 2389. 和有限的最长子序列 - 方法二：排序 + 离线查询 + 双指针
// 【题目描述】
// 给你一个长度为 n 的整数数组 nums ，和一个长度为 m 的整数数组 queries 。
//
// 返回一个长度为 m 的数组 answer ，其中 answer[i] 是 nums 中 元素之和小于等于 queries[i] 的 子序列 的 最大 长度 。
//
// 子序列 是由一个数组删除某些元素（也可以不删除）但不改变剩余元素顺序得到的一个数组。
//
// 示例 1：
//
// 输入：nums = [4,5,2,1], queries = [3,10,21]
// 输出：[2,3,4]
// 解释：queries 对应的 answer 如下：
// - 子序列 [2,1] 的和小于或等于 3 。可以证明满足题目要求的子序列的最大长度是 2 ，所以 answer[0] = 2 。
// - 子序列 [4,5,1] 的和小于或等于 10 。可以证明满足题目要求的子序列的最大长度是 3 ，所以 answer[1] = 3 。
// - 子序列 [4,5,2,1] 的和小于或等于 21 。可以证明满足题目要求的子序列的最大长度是 4 ，所以 answer[2] = 4 。
//
// 示例 2：
//
// 输入：nums = [2,3,4,5], queries = [1]
// 输出：[0]
// 解释：空子序列是唯一一个满足元素和小于或等于 1 的子序列，所以 answer[0] = 0 。
//
// 提示：
//
// - n == nums.length
//
// - m == queries.length
//
// - 1 <= n, m <= 1000
//
// - 1 <= nums[i], queries[i] <= 10^6
//
// 【算法思路】
// 将 nums 升序排序，同时将查询下标数组 idx 按 queries[i] 升序排列，实现离线查询。
// 维护已选元素和 s 与个数 j，按查询上限从小到大遍历 idx，单调向右累加 nums[j] 直到 s + nums[j] > queries[i]，记录 ans[i] = j。
// 【图示推演】
// 以 nums = [4, 5, 2, 1], queries = [10, 3, 21] 为例：
//   nums 排序得 [1, 2, 4, 5]，idx 按 queries 排序得 [1(q=3), 0(q=10), 2(q=21)]
//   处理 q=3 : j 推进到 2 (s=3)  -> ans[1] = 2
//   处理 q=10: j 推进到 3 (s=7)  -> ans[0] = 3
//   处理 q=21: j 推进到 4 (s=12) -> ans[2] = 4
// 【复杂度分析】
// 时间复杂度：O(n log n + m log m)，排序 nums 与查询下标，双指针扫描为 O(n + m)。
// 空间复杂度：O(m)，用于存储查询下标数组 idx。
// ============================================================================
// clang-format on

class Solution {
    public int[] answerQueries(int[] nums, int[] queries) {
        Arrays.sort(nums);
        int m = queries.length;
        Integer[] idx = new Integer[m];
        for (int i = 0; i < m; ++i) {
            idx[i] = i;
        }
        // 按查询上限从小到大对下标数组排序
        Arrays.sort(idx, (i, j) -> queries[i] - queries[j]);
        int[] ans = new int[m];
        int s = 0, j = 0;
        for (int i : idx) {
            // 单调推进指针 j 累加元素和直至超过上限
            while (j < nums.length && s + nums[j] <= queries[i]) {
                s += nums[j++];
            }
            // 记录该查询对应的最大长度
            ans[i] = j;
        }
        return ans;
    }
}