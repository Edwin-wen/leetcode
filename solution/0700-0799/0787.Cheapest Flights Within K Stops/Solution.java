// clang-format off
// ============================================================================
// 787. K 站中转内最便宜的航班 - 方法一：Bellman-Ford 算法
// 【算法思路】
// 最多经过 k 站中转等价于路径最多包含 k+1 条边，适合使用限制松弛轮次的 Bellman-Ford 算法。
// 每轮松弛前先将当前的 dist 数组拷贝到 backup，再遍历所有航班 (f, t, p)，用 backup[f] + p 更新 dist[t]，防止同一轮内连续松弛导致串联走多条边。
// 经过 k+1 轮松弛后，若 dist[dst] 仍为无穷大则不可达返回 -1，否则返回 dist[dst]。
// 【图示推演】
// 以 n=3, flights=[[0,1,100],[1,2,100],[0,2,500]], src=0, dst=2, k=1 为例：
//   初始: dist = [0, INF, INF]
//   第 1 轮(最多 1 条边): backup=[0,INF,INF] -> dist=[0, 100, 500]
//   第 2 轮(最多 2 条边): backup=[0,100,500] -> dist=[0, 100, min(500, 100+100)=200]
//   最终 dist[2] = 200。
// 【复杂度分析】
// 时间复杂度：O((n + m) * k)，其中 m 为航班数，共进行 k+1 轮，每轮拷贝 O(n) 并松弛 m 条边。
// 空间复杂度：O(n)，用于存储距离数组 dist 与备份数组 backup。
// ============================================================================
// clang-format on

class Solution {
    private static final int INF = 0x3f3f3f3f;

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] dist = new int[n];
        int[] backup = new int[n];
        Arrays.fill(dist, INF);
        dist[src] = 0;
        // 最多 k 次中转即最多 k+1 条边，迭代 k+1 轮
        for (int i = 0; i < k + 1; ++i) {
            // 将 dist 备份到 backup，防止同轮内连续松弛多条边
            System.arraycopy(dist, 0, backup, 0, n);
            for (int[] e : flights) {
                int f = e[0], t = e[1], p = e[2];
                // 根据上一轮 backup[f] 松弛更新到达 t 的最小花费
                dist[t] = Math.min(dist[t], backup[f] + p);
            }
        }
        return dist[dst] == INF ? -1 : dist[dst];
    }
}