// clang-format off
// ============================================================================
// 882. 细分图中的可到达节点 - 方法一：Dijkstra 最短路
//
// 【题目描述】
// 给你一个无向图（原始图），图中有 n 个节点，编号从 0 到 n - 1 。你决定将图中的每条边 细分 为一条节点链，每条边之间的新节点数各不相同。
//
// 图用由边组成的二维数组 edges 表示，其中 edges[i] = [u_i, v_i, cnt_i] 表示原始图中节点 u_i 和 v_i 之间存在一条边，cnt_i 是将边 细分 后的新节点总数。注意，cnt_i == 0 表示边不可细分。
//
// 要 细分 边 [ui, vi] ，需要将其替换为 (cnt_i + 1) 条新边，和 cnt_i 个新节点。新节点为 x_1, x_2, ..., x_cnti ，新边为 [u_i, x_1], [x_1, x_2], [x_2, x_3], ..., [x_cnti-1, x_cnti], [x_cnti, v_i] 。
//
// 现在得到一个 新的细分图 ，请你计算从节点 0 出发，可以到达多少个节点？如果节点间距离是 maxMoves 或更少，则视为 可以到达 。
//
// 给你原始图和 maxMoves ，返回 新的细分图中从节点 0 出发 可到达的节点数 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：edges = [[0,1,10],[0,2,1],[1,2,2]], maxMoves = 6, n = 3
// 输出：13
// 解释：边的细分情况如上图所示。
// 可以到达的节点已经用黄色标注出来。
//
// 示例 2：
//
// 输入：edges = [[0,1,4],[1,2,6],[0,2,8],[1,3,1]], maxMoves = 10, n = 4
// 输出：23
//
// 示例 3：
//
// 输入：edges = [[1,2,4],[1,4,5],[1,3,1],[2,3,4],[3,4,5]], maxMoves = 17, n = 5
// 输出：1
// 解释：节点 0 与图的其余部分没有连通，所以只有节点 0 可以到达。
//
// 提示：
//
// - 0 <= edges.length <= min(n * (n - 1) / 2, 10^4)
//
// - edges[i].length == 3
//
// - 0 <= u_i < v_i < n
//
// - 图中 不存在平行边
//
// - 0 <= cnt_i <= 10^4
//
// - 0 <= maxMoves <= 10^9
//
// - 1 <= n <= 3000
//
// 【算法思路】
// 边 [u, v, cnt] 细分出 cnt 个新节点后，u 到 v 的边权等价于 cnt + 1。无需显式建出细分点，直接在原图上以 cnt + 1 为边权跑堆优化 Dijkstra，求出节点 0 到所有原节点的最短距离 dist[u]。
// 首先统计所有 dist[u] <= maxMoves 的原节点数量。再枚举每条原边 (u, v, cnt)：从 u 端出发最多能覆盖边上 a = min(cnt, max(0, maxMoves - dist[u])) 个细分点，从 v 端出发最多能覆盖 b = min(cnt, max(0, maxMoves - dist[v])) 个细分点。
// 两端覆盖可能重叠，但总数不超过该边上的细分点数 cnt，因此该边贡献的可达细分点数为 min(cnt, a + b)，全部累加即得答案。
//
// 【图示推演】
// 示例：edges = [[0,1,10],[0,2,1],[1,2,2]], maxMoves = 6, n = 3
// 原图边权：(0,1)=11, (0,2)=2, (1,2)=3
// Dijkstra 最短路：dist[0]=0, dist[2]=2, dist[1]=5（均 <= 6，原节点可达 3 个）
// 各边细分点贡献：
//   边(0,1,cnt=10): a=6, b=1 -> min(10, 6+1) = 7
//   边(0,2,cnt=1):  a=1, b=1 -> min(1, 1+1)  = 1
//   边(1,2,cnt=2):  a=1, b=2 -> min(2, 1+2)  = 2
// 总计：3 + 7 + 1 + 2 = 13
//
// 【复杂度分析】
// - 时间复杂度：O(n + m log m)，其中 n 为原节点数，m 为边数，Dijkstra 堆操作耗时 O(m log m)。
// - 空间复杂度：O(n + m)，用于存储邻接表、距离数组与优先队列。
// ============================================================================
// clang-format on

class Solution {
    public int reachableNodes(int[][] edges, int maxMoves, int n) {
        List<int[]>[] g = new List[n];
        Arrays.setAll(g, e -> new ArrayList<>());
        for (var e : edges) {
            // 细分 cnt 个新节点后，u 与 v 之间边权为 cnt + 1
            int u = e[0], v = e[1], cnt = e[2] + 1;
            g[u].add(new int[] {v, cnt});
            g[v].add(new int[] {u, cnt});
        }
        int[] dist = new int[n];
        Arrays.fill(dist, 1 << 30);
        PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        q.offer(new int[] {0, 0});
        dist[0] = 0;
        while (!q.isEmpty()) {
            var p = q.poll();
            int d = p[0], u = p[1];
            for (var nxt : g[u]) {
                int v = nxt[0], cnt = nxt[1];
                // Dijkstra 松弛操作：更新最短距离并加入小根堆
                if (d + cnt < dist[v]) {
                    dist[v] = d + cnt;
                    q.offer(new int[] {dist[v], v});
                }
            }
        }
        int ans = 0;
        for (int d : dist) {
            // 统计可达的原图节点数
            if (d <= maxMoves) {
                ++ans;
            }
        }
        for (var e : edges) {
            int u = e[0], v = e[1], cnt = e[2];
            int a = Math.min(cnt, Math.max(0, maxMoves - dist[u]));
            int b = Math.min(cnt, Math.max(0, maxMoves - dist[v]));
            // 两端剩余步数覆盖的细分点之和不超过 cnt
            ans += Math.min(cnt, a + b);
        }
        return ans;
    }
}