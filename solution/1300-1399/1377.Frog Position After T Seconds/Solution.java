// clang-format off
// ============================================================================
// 1377. T 秒后青蛙的位置 - 方法一：BFS
// 【算法思路】
// 无向树中任意两点间的简单路径唯一，青蛙每秒等概率跳向当前顶点的未访问相邻顶点，若无未访问邻居则原地停留。
// 使用邻接表建图，按秒进行层序 BFS，队列记录 (当前顶点 u, 到达该顶点的概率 p)，并用 vis 数组标记已访问节点。
// 出队时计算未访问邻居数 cnt（根节点 1 为度数，其余节点为度数减 1）：若 u == target，仅当时间耗尽 (t == 0) 或无法再跳 (cnt == 0) 时返回 p，否则青蛙会继续跳离，返回 0。
// 若尚未到达目标，则将概率均分为 p / cnt 并传递给所有未访问邻居入队。
// 【图示推演】
// 例: n=7, edges=[[1,2],[1,3],[1,7],[2,4],[2,6],[3,5]], t=2, target=4
// t=2: 队首 (1, 1.0), cnt=3 -> 邻居 2,3,7 入队, 概率各 1/3
// t=1: 出队 (2, 1/3), cnt=2 -> 邻居 4,6 入队, 概率各 1/6
//      出队 (3, 1/3), cnt=1 -> 邻居 5 入队, 概率 1/3; 出队 (7, 1/3), cnt=0
// t=0: 出队 (4, 1/6), u==target 且 t==0 -> 返回 1/6 (0.16666...)
// 【复杂度分析】
// 时间复杂度：O(n)，每个顶点和每条边至多访问一次。
// 空间复杂度：O(n)，用于存储邻接表、队列和访问标记数组。
// ============================================================================
// clang-format on

class Solution {
    public double frogPosition(int n, int[][] edges, int t, int target) {
        List<Integer>[] g = new List[n + 1];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int u = e[0], v = e[1];
            g[u].add(v);
            g[v].add(u);
        }
        Deque<Pair<Integer, Double>> q = new ArrayDeque<>();
        q.offer(new Pair<>(1, 1.0));
        boolean[] vis = new boolean[n + 1];
        vis[1] = true;
        // 按秒进行层序 BFS，每轮消耗 1 秒
        for (; !q.isEmpty() && t >= 0; --t) {
            for (int k = q.size(); k > 0; --k) {
                var x = q.poll();
                int u = x.getKey();
                double p = x.getValue();
                // 计算当前节点的未访问邻居数（非根节点减 1 扣除父节点）
                int cnt = g[u].size() - (u == 1 ? 0 : 1);
                if (u == target) {
                    // 到达目标时，仅当 t == 0 或 cnt == 0 会停留在目标节点
                    return cnt * t == 0 ? p : 0;
                }
                for (int v : g[u]) {
                    if (!vis[v]) {
                        vis[v] = true;
                        // 将当前概率均分给未访问的相邻节点并入队
                        q.offer(new Pair<>(v, p / cnt));
                    }
                }
            }
        }
        return 0;
    }
}