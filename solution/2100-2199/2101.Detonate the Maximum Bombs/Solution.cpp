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
public:
    int maximumDetonation(vector<vector<int>>& bombs) {
        int n = bombs.size();
        vector<int> g[n];
        for (int i = 0; i < n - 1; ++i) {
            for (int j = i + 1; j < n; ++j) {
                auto& p1 = bombs[i];
                auto& p2 = bombs[j];
                // 计算两枚炸弹圆心之间的欧氏距离并建立单向引爆边
                auto dist = hypot(p1[0] - p2[0], p1[1] - p2[1]);
                if (dist <= p1[2]) {
                    g[i].push_back(j);
                }
                if (dist <= p2[2]) {
                    g[j].push_back(i);
                }
            }
        }
        int ans = 0;
        bool vis[n];
        for (int k = 0; k < n; ++k) {
            memset(vis, false, sizeof(vis));
            queue<int> q;
            q.push(k);
            vis[k] = true;
            int cnt = 0;
            // 以炸弹 k 为起点进行 BFS，统计连锁引爆的炸弹总数
            while (!q.empty()) {
                int i = q.front();
                q.pop();
                ++cnt;
                for (int j : g[i]) {
                    if (!vis[j]) {
                        vis[j] = true;
                        q.push(j);
                    }
                }
            }
            // 若已引爆全部炸弹则提前返回最优解 n
            if (cnt == n) {
                return n;
            }
            ans = max(ans, cnt);
        }
        return ans;
    }
};