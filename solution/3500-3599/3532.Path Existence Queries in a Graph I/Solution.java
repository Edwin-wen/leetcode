// clang-format off
// ============================================================================
// 3532. 针对图的路径存在性查询 I - 方法一：分组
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
