// clang-format off
// ============================================================================
// 2367. 等差三元组的数目 - 方法二：数组或哈希表
//
// 【算法思路】
// 由于数组严格递增且元素值域不超过 200，可先将所有元素存入布尔数组 vis（或哈希集合）实现 O(1) 存在性查询。
// 再遍历每个元素 x，检查 x + diff 与 x + 2 * diff 是否同时存在于 vis 中，若同时存在则必然对应唯一的等差三元组，答案加一。
//
// 【图示推演】
// 示例：nums = [0, 1, 4, 6, 7, 10], diff = 3，vis = {0, 1, 4, 6, 7, 10}
//   x=0: 3 不在 vis | x=1: 4, 7 均在 vis -> ans=1
//   x=4: 7, 10 均在 vis -> ans=2 | x=6,7,10: 后续元素不在 vis
//   最终返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，建表与查询各遍历数组一次。
// 空间复杂度：O(C) 或 O(n)，其中 C = 301 为值域上界。
// ============================================================================
// clang-format on

class Solution {
    public int arithmeticTriplets(int[] nums, int diff) {
        boolean[] vis = new boolean[301];
        for (int x : nums) {
            // 用布尔数组记录所有出现过的元素
            vis[x] = true;
        }
        int ans = 0;
        for (int x : nums) {
            // 判断 x + diff 和 x + 2*diff 是否同时在数组中
            if (vis[x + diff] && vis[x + diff + diff]) {
                ++ans;
            }
        }
        return ans;
    }
}