// clang-format off
// ============================================================================
// 3532. 针对图的路径存在性查询 I - 方法一：分组
// 【题目描述】
// 给你一个整数 n，表示图中的节点数量，这些节点按从 0 到 n - 1 编号。
//
// 同时给你一个长度为 n 的整数数组 nums，该数组按 非递减 顺序排序，以及一个整数 maxDiff。
//
// 如果满足 |nums[i] - nums[j]| <= maxDiff（即 nums[i] 和 nums[j] 的 绝对差 至多为 maxDiff），则节点 i 和节点 j 之间存在一条 无向边 。
//
// 此外，给你一个二维整数数组 queries。对于每个 queries[i] = [u_i, v_i]，需要判断节点 u_i 和 v_i 之间是否存在路径。
//
// 返回一个布尔数组 answer，其中 answer[i] 等于 true 表示在第 i 个查询中节点 u_i 和 v_i 之间存在路径，否则为 false。
//
// 示例 1：
//
// 输入: n = 2, nums = [1,3], maxDiff = 1, queries = [[0,0],[0,1]]
//
// 输出: [true,false]
//
// 解释:
//
// - 查询 [0,0]：节点 0 有一条到自己的显然路径。
//
// - 查询 [0,1]：节点 0 和节点 1 之间没有边，因为 |nums[0] - nums[1]| = |1 - 3| = 2，大于 maxDiff。
//
// - 因此，在处理完所有查询后，最终答案为 [true, false]。
//
// 示例 2：
//
// 输入: n = 4, nums = [2,5,6,8], maxDiff = 2, queries = [[0,1],[0,2],[1,3],[2,3]]
//
// 输出: [false,false,true,true]
//
// 解释:
//
// 生成的图如下：
//
// [图示见题面]
//
// - 查询 [0,1]：节点 0 和节点 1 之间没有边，因为 |nums[0] - nums[1]| = |2 - 5| = 3，大于 maxDiff。
//
// - 查询 [0,2]：节点 0 和节点 2 之间没有边，因为 |nums[0] - nums[2]| = |2 - 6| = 4，大于 maxDiff。
//
// - 查询 [1,3]：节点 1 和节点 3 之间存在路径通过节点 2，因为 |nums[1] - nums[2]| = |5 - 6| = 1 和 |nums[2] - nums[3]| = |6 - 8| = 2，都小于等于 maxDiff。
//
// - 查询 [2,3]：节点 2 和节点 3 之间有一条边，因为 |nums[2] - nums[3]| = |6 - 8| = 2，等于 maxDiff。
//
// - 因此，在处理完所有查询后，最终答案为 [false, false, true, true]。
//
// 提示：
//
// - 1 <= n == nums.length <= 10^5
//
// - 0 <= nums[i] <= 10^5
//
// - nums 按 非递减 顺序排序。
//
// - 0 <= maxDiff <= 10^5
//
// - 1 <= queries.length <= 10^5
//
// - queries[i] == [u_i, v_i]
//
// - 0 <= u_i, v_i < n
//
// 【算法思路】
// 由于 nums 已按非递减排序，且仅当两节点值之差不超过 maxDiff 时有边相连，因此图中的每个连通分量必定是一段连续的下标区间。
// 从左到右遍历 nums 并维护当前连通分量编号 cnt：当 nums[i] - nums[i - 1] > maxDiff 时，说明 i 与之前所有节点均不连通，将 cnt 加 1 并记录 g[i] = cnt。
// 处理每个查询 (u, v) 时，只需 O(1) 判断 g[u] == g[v] 即可。
// 【图示推演】
// 以 nums = [2, 5, 6, 8], maxDiff = 2 为例：
// i=0 (2): g[0] = 0
// i=1 (5): 5 - 2 = 3 > 2 -> 新分组 cnt=1, g[1] = 1
// i=2 (6): 6 - 5 = 1 <= 2 -> 同组 g[2] = 1
// i=3 (8): 8 - 6 = 2 <= 2 -> 同组 g[3] = 1 -> g = [0, 1, 1, 1]
// 查询 [0, 1] -> g[0]!=g[1] (false)；查询 [1, 3] -> g[1]==g[3] (true)
// 【复杂度分析】
// 时间复杂度：O(n + q)，其中 n 为节点数，q 为查询次数。
// 空间复杂度：O(n)，用于存储每个节点的连通分量编号数组 g。
// ============================================================================
// clang-format on

class Solution {
    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        // 记录每个节点的连通分量编号
        int[] g = new int[n];
        int cnt = 0;
        for (int i = 1; i < n; ++i) {
            // 相邻值差超过 maxDiff，开启新连通块
            if (nums[i] - nums[i - 1] > maxDiff) {
                cnt++;
            }
            g[i] = cnt;
        }

        int m = queries.length;
        boolean[] ans = new boolean[m];
        for (int i = 0; i < m; ++i) {
            int u = queries[i][0];
            int v = queries[i][1];
            // 查询两点是否在同一连通分量中
            ans[i] = g[u] == g[v];
        }
        return ans;
    }
}
