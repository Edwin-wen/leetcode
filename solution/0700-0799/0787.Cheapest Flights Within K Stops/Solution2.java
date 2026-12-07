// clang-format off
// ============================================================================
// 787. K 站中转内最便宜的航班 - 方法二：DFS + 记忆化搜索
// 【题目描述】
// 有 n 个城市通过一些航班连接。给你一个数组 flights ，其中 flights[i] = [from_i, to_i, price_i] ，表示该航班都从城市 from_i 开始，以价格 price_i 抵达 to_i。
//
// 现在给定所有的城市和航班，以及出发城市 src 和目的地 dst，你的任务是找到出一条最多经过 k 站中转的路线，使得从 src 到 dst 的 价格最便宜 ，并返回该价格。 如果不存在这样的路线，则输出 -1。
//
// 示例 1：
//
// [图示见题面]
//
// 输入:
// n = 4, flights = [[0,1,100],[1,2,100],[2,0,100],[1,3,600],[2,3,200]], src = 0, dst = 3, k = 1
// 输出: 700
// 解释: 城市航班图如上
// 从城市 0 到城市 3 经过最多 1 站的最佳路径用红色标记，费用为 100 + 600 = 700。
// 请注意，通过城市 [0, 1, 2, 3] 的路径更便宜，但无效，因为它经过了 2 站。
//
// 示例 2：
//
// [图示见题面]
//
// 输入:
// n = 3, edges = [[0,1,100],[1,2,100],[0,2,500]], src = 0, dst = 2, k = 1
// 输出: 200
// 解释:
// 城市航班图如上
// 从城市 0 到城市 2 经过最多 1 站的最佳路径标记为红色，费用为 100 + 100 = 200。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：n = 3, flights = [[0,1,100],[1,2,100],[0,2,500]], src = 0, dst = 2, k = 0
// 输出：500
// 解释：
// 城市航班图如上
// 从城市 0 到城市 2 不经过站点的最佳路径标记为红色，费用为 500。
//
// 提示：
//
// - 2 <= n <= 100
//
// - 0 <= flights.length <= (n * (n - 1) / 2)
//
// - flights[i].length == 3
//
// - 0 <= from_i, to_i < n
//
// - from_i != to_i
//
// - 1 <= price_i <= 10^4
//
// - 航班没有重复，且不存在自环
//
// - 0 <= src, dst, k < n
//
// - src != dst
//
// 【算法思路】
// 定义 dfs(u, k) 表示从城市 u 出发、最多还能乘坐 k 趟航班（即最多走 k 条边）到达 dst 的最小花费。
// 边界条件：若 u == dst 返回 0；若剩余边数 k <= 0 返回无穷大。否则枚举 u 的所有出边 (u -> v, p)，取 dfs(v, k-1) + p 的最小值。
// 使用二维记忆化表缓存 (u, k) 的结果避免重复搜索，初始调用 dfs(src, k + 1)。
// 【图示推演】
// 以 src=0, dst=2, k=1（最多 2 条边）为例：
//   dfs(0, 2)
//    ├── 飞向 1(100) + dfs(1, 1) -> 飞向 2(100) + dfs(2, 0)=0 => 总计 200
//    └── 飞向 2(500) + dfs(2, 1)=0 => 总计 500
//   取最小值 200。
// 【复杂度分析】
// 时间复杂度：O(n * k * n)（邻接矩阵）或 O((n + m) * k)（邻接表），共有 O(n * k) 个状态。
// 空间复杂度：O(n^2)（邻接矩阵与记忆化表）或 O(n * k + m)（邻接表）。
// ============================================================================
// clang-format on

class Solution {
    private int[][] memo;
    private int[][] g;
    private int dst;
    private static final int INF = (int) 1e6;

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        n += 10;
        memo = new int[n][n];
        for (int i = 0; i < n; ++i) {
            Arrays.fill(memo[i], -1);
        }
        g = new int[n][n];
        for (int[] e : flights) {
            g[e[0]][e[1]] = e[2];
        }
        this.dst = dst;
        // 最多 k 次中转对应最多 k+1 条边，启动记忆化搜索
        int ans = dfs(src, k + 1);
        return ans >= INF ? -1 : ans;
    }

    private int dfs(int u, int k) {
        if (memo[u][k] != -1) {
            return memo[u][k];
        }
        // 当前已到达终点 dst，返回花费 0
        if (u == dst) {
            return 0;
        }
        if (k <= 0) {
            return INF;
        }
        int ans = INF;
        for (int v = 0; v < g[u].length; ++v) {
            if (g[u][v] > 0) {
                // 枚举可行出边，递归转移到子问题 dfs(v, k-1)
                ans = Math.min(ans, dfs(v, k - 1) + g[u][v]);
            }
        }
        memo[u][k] = ans;
        return ans;
    }
}