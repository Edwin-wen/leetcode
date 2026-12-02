// clang-format off
// ============================================================================
// 2101. 引爆最多的炸弹 - 方法一：有向图建模 + BFS
//
// 【算法思路】
// 1. 炸弹的引爆关系具有单向性（大半径可引爆小半径，反之未必）。枚举所有炸弹对 (i, j)，若欧氏距离 hypot(x1 - x2, y1 - y2) <= r1，则建立有向边 i -> j；若距离 <= r2，则建立有向边 j -> i。
// 2. 依次以每枚炸弹 k 为起点执行 BFS，统计从 k 出发可达的节点总数 cnt，更新最大值 ans；若某次 cnt == n，说明已引爆全部炸弹，直接提前返回 n。
//
// 【图示推演】
// bombs = [[2,1,3], [6,1,4]]
//   dist(0, 1) = 4
//   0 的半径 r0 = 3 < 4 (不能引爆 1)  -> g[0] = []
//   1 的半径 r1 = 4 >= 4 (可引爆 0)   -> g[1] = [0]
//   BFS(0) 可达 {0} (cnt=1); BFS(1) 可达 {1, 0} (cnt=2 == n -> 返回 2)
//
// 【复杂度分析】
// 时间复杂度：O(n^3)，建图 O(n^2)，最多 n 次 BFS，每次至多遍历 O(n^2) 条边。
// 空间复杂度：O(n^2)，有向图邻接表最多存储 O(n^2) 条边。
// ============================================================================
// clang-format on

class Solution {
    public int maximumDetonation(int[][] bombs) {
        int n = bombs.length;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 0; i < n - 1; ++i) {
            for (int j = i + 1; j < n; ++j) {
                int[] p1 = bombs[i], p2 = bombs[j];
                // 计算欧氏距离，按各自半径条件添加有向引爆边
                double dist = Math.hypot(p1[0] - p2[0], p1[1] - p2[1]);
                if (dist <= p1[2]) {
                    g[i].add(j);
                }
                if (dist <= p2[2]) {
                    g[j].add(i);
                }
            }
        }
        int ans = 0;
        boolean[] vis = new boolean[n];
        for (int k = 0; k < n; ++k) {
            Arrays.fill(vis, false);
            vis[k] = true;
            int cnt = 0;
            Deque<Integer> q = new ArrayDeque<>();
            q.offer(k);
            // 以炸弹 k 为源点执行 BFS 统计连锁引爆数量
            while (!q.isEmpty()) {
                int i = q.poll();
                ++cnt;
                for (int j : g[i]) {
                    if (!vis[j]) {
                        vis[j] = true;
                        q.offer(j);
                    }
                }
            }
            // 若已引爆所有炸弹则提前返回 n
            if (cnt == n) {
                return n;
            }
            ans = Math.max(ans, cnt);
        }
        return ans;
    }
}