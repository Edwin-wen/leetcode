// clang-format off
// ============================================================================
// 3159. 查询数组中元素的出现位置 - 方法一：预处理下标列表
//
// 【题目描述】
// 给你一个整数数组 nums ，一个整数数组 queries 和一个整数 x 。
//
// 对于每个查询 queries[i] ，你需要找到 nums 中第 queries[i] 个 x 的位置，并返回它的下标。如果数组中 x 的出现次数少于 queries[i] ，该查询的答案为 -1 。
//
// 请你返回一个整数数组 answer ，包含所有查询的答案。
//
// 示例 1：
//
// 输入：nums = [1,3,1,7], queries = [1,3,2,4], x = 1
//
// 输出：[0,-1,2,-1]
//
// 解释：
//
// - 第 1 个查询，第一个 1 出现在下标 0 处。
//
// - 第 2 个查询，nums 中只有两个 1 ，所以答案为 -1 。
//
// - 第 3 个查询，第二个 1 出现在下标 2 处。
//
// - 第 4 个查询，nums 中只有两个 1 ，所以答案为 -1 。
//
// 示例 2：
//
// 输入：nums = [1,2,3], queries = [10], x = 5
//
// 输出：[-1]
//
// 解释：
//
// - 第 1 个查询，nums 中没有 5 ，所以答案为 -1 。
//
// 提示：
//
// - 1 <= nums.length, queries.length <= 10^5
//
// - 1 <= queries[i] <= 10^5
//
// - 1 <= nums[i], x <= 10^4
//
// 【算法思路】
// 先线性扫描一遍 nums，将所有等于目标值 x 的元素下标按顺序存入数组 ids。
// 这样第 k 次（1-indexed）出现的 x 的下标就是 ids[k - 1]。
// 遍历每个查询 q：若 q - 1 < len(ids) 则返回 ids[q - 1]，否则说明 x 出现次数不足，返回 -1。
//
// 【图示推演】
// 以 nums = [1, 3, 1, 7], x = 1, queries = [1, 3, 2, 4] 为例：
//   预处理得到 ids = [0, 2]（共出现 2 次）
//   查询 1 -> ids[0] = 0
//   查询 3 -> 2 >= len(ids) -> -1
//   查询 2 -> ids[1] = 2；查询 4 -> -1，最终返回 [0, -1, 2, -1]。
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为 nums 长度，m 为 queries 长度。
// 空间复杂度：O(n)，最坏情况下所有元素均为 x，ids 长度为 n。
// ============================================================================
// clang-format on

class Solution {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {
        List<Integer> ids = new ArrayList<>();
        for (int i = 0; i < nums.length; ++i) {
            // 将所有值为 x 的下标按出现顺序加入列表 ids
            if (nums[i] == x) {
                ids.add(i);
            }
        }
        int m = queries.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            // 将 1-based 的查询次数转为 0-based 索引 j
            int j = queries[i] - 1;
            // 若索引合法则返回对应下标，否则返回 -1
            ans[i] = j < ids.size() ? ids.get(j) : -1;
        }
        return ans;
    }
}