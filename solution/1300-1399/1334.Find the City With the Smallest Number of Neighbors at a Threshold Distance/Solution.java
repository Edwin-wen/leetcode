// clang-format off
// ============================================================================
// 1334. 阈值距离内邻居最少的城市 - 方法一：Dijkstra 算法
// 【题目描述】
// 有 n 个城市，按从 0 到 n-1 编号。给你一个边数组 edges，其中 edges[i] = [from_i, to_i, weight_i] 代表 from_i 和 to_i_ 两个城市之间的双向加权边，距离阈值是一个整数 distanceThreshold。
//
// 返回在路径距离限制为 distanceThreshold 以内可到达城市最少的城市。如果有多个这样的城市，则返回编号最大的城市。
//
// 注意，连接城市 i 和 j 的路径的距离等于沿该路径的所有边的权重之和。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], distanceThreshold = 4
// 输出：3
// 解释：城市分布图如上。
// 每个城市阈值距离 distanceThreshold = 4 内的邻居城市分别是：
// 城市 0 -> [城市 1, 城市 2]
// 城市 1 -> [城市 0, 城市 2, 城市 3]
// 城市 2 -> [城市 0, 城市 1, 城市 3]
// 城市 3 -> [城市 1, 城市 2]
// 城市 0 和 3 在阈值距离 4 以内都有 2 个邻居城市，但是我们必须返回城市 3，因为它的编号最大。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 5, edges = [[0,1,2],[0,4,8],[1,2,3],[1,4,2],[2,3,1],[3,4,1]], distanceThreshold = 2
// 输出：0
// 解释：城市分布图如上。
// 每个城市阈值距离 distanceThreshold = 2 内的邻居城市分别是：
// 城市 0 -> [城市 1]
// 城市 1 -> [城市 0, 城市 4]
// 城市 2 -> [城市 3, 城市 4]
// 城市 3 -> [城市 2, 城市 4]
// 城市 4 -> [城市 1, 城市 2, 城市 3]
// 城市 0 在阈值距离 2 以内只有 1 个邻居城市。
//
// 提示：
//
// - 2 <= n <= 100
//
// - 1 <= edges.length <= n * (n - 1) / 2
//
// - edges[i].length == 3
//
// - 0 <= from_i < to_i < n
//
// - 1 <= weight_i, distanceThreshold <= 10^4
//
// - 所有 (from_i, to_i) 都是不同的。
//
// 【算法思路】
// 构建无向带权图的邻接矩阵 g，对每个城市作为源点运行朴素 O(n^2) Dijkstra 算法，求出其到所有其他城市的最短距离并统计不超过 distanceThreshold 的城市数。
// 从编号 n-1 倒序枚举到 0，仅在可达城市数严格更小时更新答案，从而在数量并列时自然保留编号最大的城市。
// 【图示推演】
// 示例: n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], threshold = 4
// 从 i=3 倒序跑 Dijkstra:
// i=3: dist=[5,2,1,0] -> 阈值内有 {1,2,3} 共 3 个(含自身) -> cnt=3, ans=3
// i=2: dist=[4,1,0,1] -> 阈值内共 4 个 -> 不更新
// i=1: dist=[3,0,1,2] -> 阈值内共 4 个 -> 不更新
// i=0: dist=[0,3,4,5] -> 阈值内共 3 个 (不严格小于 3) -> 保持 ans = 3
// 【复杂度分析】
// 时间复杂度：O(n^3)，对 n 个起点分别执行 O(n^2) 朴素 Dijkstra。
// 空间复杂度：O(n^2)，存储邻接矩阵 g。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private int[][] g;
    private int[] dist;
    private boolean[] vis;
    private final int inf = 1 << 30;
    private int distanceThreshold;

    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        this.n = n;
        this.distanceThreshold = distanceThreshold;
        g = new int[n][n];
        dist = new int[n];
        vis = new boolean[n];
        for (var e : g) {
            Arrays.fill(e, inf);
        }
        for (var e : edges) {
            int f = e[0], t = e[1], w = e[2];
            g[f][t] = w;
            g[t][f] = w;
        }
        int ans = n, cnt = inf;
        // 从大到小枚举起点，严格更小时更新答案
        for (int i = n - 1; i >= 0; --i) {
            int t = dijkstra(i);
            if (t < cnt) {
                cnt = t;
                ans = i;
            }
        }
        return ans;
    }

    private int dijkstra(int u) {
        Arrays.fill(dist, inf);
        Arrays.fill(vis, false);
        dist[u] = 0;
        for (int i = 0; i < n; ++i) {
            int k = -1;
            for (int j = 0; j < n; ++j) {
                // 找到未访问且当前 dist 最小的节点 k
                if (!vis[j] && (k == -1 || dist[k] > dist[j])) {
                    k = j;
                }
            }
            vis[k] = true;
            for (int j = 0; j < n; ++j) {
                // 用节点 k 松弛更新相邻节点的最短距离
                dist[j] = Math.min(dist[j], dist[k] + g[k][j]);
            }
        }
        int cnt = 0;
        for (int d : dist) {
            if (d <= distanceThreshold) {
                ++cnt;
            }
        }
        return cnt;
    }
}