// clang-format off
// ============================================================================
// 847. 访问所有节点的最短路径 - 方法二：状态压缩 + A* 算法
// 【算法思路】
// 在状态压缩最短路模型基础上，使用小根堆代替普通队列，按 f_total = dist[u][state] + f(state) 启发式出队。
// 估价函数 f(state) 统计 state 中尚未访问的节点个数；每访问一个新节点至少需 1 步，满足 f(state) <= 真实剩余步数，具有可采纳性。
// 当首次弹出 state == (1 << n) - 1 的状态时，dist[u][state] 即为全局最短路径长度。
//
// 【图示推演】
// graph = [[1,2,3],[0],[0],[0]], n = 4
// 估价 f(state) = 4 - popcount(state)
// 初始: (0,0001) 代价 0+3=3, (1,0010) 代价 0+3=3, ...
// 扩展 (1,0010) ─> (0,0011): dist=1, f=2, 优先级 1+2=3
// 扩展 (0,0011) ─> (2,0111): dist=2, f=1, 优先级 3 ─> ... ─> (3,1111) dist=4 出队返回
//
// 【复杂度分析】
// 时间复杂度：最坏情况 O(n^2 * 2^n * log(n * 2^n))，启发式剪枝下实际探索状态数显著减少。
// 空间复杂度：O(n * 2^n)，用于存储 dist 数组和优先队列。
// ============================================================================
// clang-format on

class Solution {
    private int n;

    public int shortestPathLength(int[][] graph) {
        n = graph.length;
        int[][] dist = new int[n][1 << n];
        for (int i = 0; i < n; ++i) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }
        PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        for (int i = 0; i < n; ++i) {
            // 多源起点入优先队列，优先级为 dist + 估价函数 f
            q.offer(new int[] {f(1 << i), i, 1 << i});
            dist[i][1 << i] = 0;
        }
        while (!q.isEmpty()) {
            int[] p = q.poll();
            int u = p[1], state = p[2];
            // 全集状态首次出堆即得全局最短路径长度
            if (state == (1 << n) - 1) {
                return dist[u][state];
            }
            for (int v : graph[u]) {
                int nxt = state | (1 << v);
                // 若经过 u 转移到 (v, nxt) 更短，则松弛距离并入堆
                if (dist[v][nxt] > dist[u][state] + 1) {
                    dist[v][nxt] = dist[u][state] + 1;
                    q.offer(new int[] {dist[v][nxt] + f(nxt), v, nxt});
                }
            }
        }
        return 0;
    }

    // 计算未访问节点个数作为可采纳启发函数 f(state)
    private int f(int state) {
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (((state >> i) & 1) == 0) {
                ++ans;
            }
        }
        return ans;
    }
}