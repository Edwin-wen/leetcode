// clang-format off
// ============================================================================
// 743. 网络延迟时间 - 方法一：朴素 Dijkstra 算法
//
// 【题目描述】
// 有 n 个网络节点，标记为 1 到 n。
//
// 给你一个列表 times，表示信号经过 有向 边的传递时间。 times[i] = (u_i, v_i, w_i)，其中 u_i 是源节点，v_i 是目标节点， w_i 是一个信号从源节点传递到目标节点的时间。
//
// 现在，从某个节点 K 发出一个信号。需要多久才能使所有节点都收到信号？如果不能使所有节点收到信号，返回 -1 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2
// 输出：2
//
// 示例 2：
//
// 输入：times = [[1,2,1]], n = 2, k = 1
// 输出：1
//
// 示例 3：
//
// 输入：times = [[1,2,1]], n = 2, k = 2
// 输出：-1
//
// 提示：
//
// - 1 <= k <= n <= 100
//
// - 1 <= times.length <= 6000
//
// - times[i].length == 3
//
// - 1 <= u_i, v_i <= n
//
// - u_i != v_i
//
// - 0 <= w_i <= 100
//
// - 所有 (u_i, v_i) 对都 互不相同（即，不含重复边）
//
// 【算法思路】
// 信号到达所有节点的最短时间，等价于求源点 k 到其余所有节点单源最短路径的最大值。
// 由于节点数 n <= 100，使用邻接矩阵 g 存边（无边初始化为 inf），并维护距离数组 dist（dist[k-1] = 0）与确定标记 vis。
// 共执行 n 轮迭代：每轮线性扫描找出未标记且 dist 最小的节点 t，标记 vis[t] = true 并松弛所有出边。若最终 max(dist) 仍为 inf 说明存在不可达节点，返回 -1。
//
// 【图示推演】
// times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2 (0-based 起点为 1)
// 初始: dist = [inf, 0, inf, inf]
// 轮 1 选 t=1 (dist=0): 松弛得 dist = [1, 0, 1, inf]
// 轮 2 选 t=0 (dist=1): 无新松弛; 轮 3 选 t=2 (dist=1): 松弛节点 3 -> dist = [1, 0, 1, 2]
// 轮 4 选 t=3 (dist=2): 结束 -> max(dist) = 2
//
// 【复杂度分析】
// 时间复杂度 O(n^2 + m)，空间复杂度 O(n^2)，其中 n 为节点数，m 为边数。
// ============================================================================
// clang-format on

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        int[][] g = new int[n][n];
        int[] dist = new int[n];
        final int inf = 1 << 29;
        Arrays.fill(dist, inf);
        for (var e : g) {
            Arrays.fill(e, inf);
        }
        for (var e : times) {
            // 将有向边权重填入 0-based 邻接矩阵 g
            g[e[0] - 1][e[1] - 1] = e[2];
        }
        dist[k - 1] = 0;
        boolean[] vis = new boolean[n];
        for (int i = 0; i < n; ++i) {
            int t = -1;
            for (int j = 0; j < n; ++j) {
                if (!vis[j] && (t == -1 || dist[t] > dist[j])) {
                    t = j;
                // 从未访问集合中挑选当前距源点最近的节点 t
                }
            }
            vis[t] = true;
            for (int j = 0; j < n; ++j) {
                // 尝试经由节点 t 松弛到各节点 j 的最短距离
                dist[j] = Math.min(dist[j], dist[t] + g[t][j]);
            }
        }
        int ans = 0;
        for (int x : dist) {
            ans = Math.max(ans, x);
        }
        return ans == inf ? -1 : ans;
    }
}
