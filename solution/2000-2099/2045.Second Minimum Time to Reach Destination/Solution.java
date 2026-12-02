// clang-format off
// ============================================================================
// 2045. 到达目的地的第二短时间 - 方法一：BFS 求严格次短路
// 【算法思路】
// 由于每条边通行时间相同且红绿灯全局同步，总耗时随经过的边数严格单调递增，因此只需先用 BFS 求出从 1 到 n 的严格次短边数 dist[n][1]。
// 对每个节点维护最短边数 dist[u][0] 和严格次短边数 dist[u][1]；BFS 扩展邻居 v 时，若 d+1 < dist[v][0] 则更新最短路并入队，若 dist[v][0] < d+1 < dist[v][1] 则更新次短路并入队。最后按 dist[n][1] 步模拟每步耗时与红灯等待即可。
// 【图示推演】
// 示例：n=5, edges=[[1,2],[1,3],[1,4],[3,4],[4,5]], time=3, change=5
// BFS 边数：1->4->5 为最短 2 边，1->3->4->5 为严格次短 3 边，故 dist[5][1] = 3
// 按 3 条边模拟时间：
//   第 1 边：ans = 3，(3/5)%2 == 0（绿灯），不等待
//   第 2 边：ans = 6，(6/5)%2 == 1（红灯），等待至 10
//   第 3 边：ans = 13，到达终点无需等待，返回 13。
// 【复杂度分析】
// 时间复杂度：O(n + m)，每个节点最多以最短和次短两种状态各入队一次，其中 m 为边数。
// 空间复杂度：O(n + m)，用于存储邻接表、距离数组与 BFS 队列。
// ============================================================================
// clang-format on

class Solution {
    public int secondMinimum(int n, int[][] edges, int time, int change) {
        List<Integer>[] g = new List[n + 1];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int[] e : edges) {
            int u = e[0], v = e[1];
            g[u].add(v);
            g[v].add(u);
        }
        Deque<int[]> q = new LinkedList<>();
        q.offerLast(new int[] {1, 0});
        // dist[u][0] 和 dist[u][1] 分别记录到达节点 u 的最短与严格次短边数
        int[][] dist = new int[n + 1][2];
        for (int i = 0; i < n + 1; ++i) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }
        dist[1][1] = 0;
        while (!q.isEmpty()) {
            int[] e = q.pollFirst();
            int u = e[0], d = e[1];
            for (int v : g[u]) {
                // 发现更短路径，更新最短边数并入队
                if (d + 1 < dist[v][0]) {
                    dist[v][0] = d + 1;
                    q.offerLast(new int[] {v, d + 1});
                // 发现严格次短路径，更新次短边数；若已到达终点 n 可提前结束扩展
                } else if (dist[v][0] < d + 1 && d + 1 < dist[v][1]) {
                    dist[v][1] = d + 1;
                    if (v == n) {
                        break;
                    }
                    q.offerLast(new int[] {v, d + 1});
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < dist[n][1]; ++i) {
            ans += time;
            // 若到达中间节点时处于红灯周期（商为奇数），需等待至下一个绿灯起点
            if (i < dist[n][1] - 1 && (ans / change) % 2 == 1) {
                ans = (ans + change) / change * change;
            }
        }
        return ans;
    }
}