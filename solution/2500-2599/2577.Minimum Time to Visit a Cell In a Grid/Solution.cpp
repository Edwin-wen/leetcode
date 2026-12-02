// clang-format off
// ============================================================================
// 2577. 在网格图中访问一个格子的最少时间 - 方法一：最短路 + 优先队列（小根堆）
//
// 【算法思路】
// 由于不能原地停留，若起点 (0, 0) 的两个相邻格 (0, 1) 与 (1, 0) 的最早进入时间均大于 1，则第一步无法迈出，直接返回 -1。
// 否则一定可以在已访问的相邻两格之间反复横跳来「拖延时间」，每次来回耗时 2 秒。
// 因此本题转化为带等待权重的单源最短路问题，使用 Dijkstra 算法（小根堆按到达时间 t 排序）：
// 从 (i, j) 在时刻 t 走向相邻格 (x, y) 时，直接走到的时刻为 nt = t + 1：
//   - 若 nt >= grid[x][y]，则可直接进入；
//   - 若 nt < grid[x][y]，需来回拖延至不小于 grid[x][y] 且与 nt 同奇偶的最早时刻：grid[x][y] + (grid[x][y] - nt) % 2。
// 首次弹出终点 (m - 1, n - 1) 时的时刻即为最短时间。
//
// 【图示推演】
// 以 grid = [[0,1,3,2],[5,1,2,5],[4,3,8,6]] 为例：
//   起点 (0,0) t=0 -> (0,1) t=1 -> (1,1) t=2 -> (1,2) t=3
//   从 (1,2) t=3 去 (1,3) (grid=5): nt=4 < 5, 差值 1 为奇数 -> 拖延到 5+1 = 6
//   再从 (1,3) t=6 去终点 (2,3) (grid=6): nt=7 >= 6 -> 返回 7。
//
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，其中 m、n 为网格行列数，Dijkstra 堆操作耗时 O(mn log(mn))。
// 空间复杂度：O(mn)，距离数组 dist 与优先队列占用 O(mn) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumTime(vector<vector<int>>& grid) {
        // 起点右邻和下邻均大于 1 时第一步无法迈出，直接无解返回 -1
        if (grid[0][1] > 1 && grid[1][0] > 1) {
            return -1;
        }
        int m = grid.size(), n = grid[0].size();
        int dist[m][n];
        memset(dist, 0x3f, sizeof dist);
        dist[0][0] = 0;
        using tii = tuple<int, int, int>;
        priority_queue<tii, vector<tii>, greater<tii>> pq;
        pq.emplace(0, 0, 0);
        int dirs[5] = {-1, 0, 1, 0, -1};
        while (1) {
            auto [t, i, j] = pq.top();
            pq.pop();
            if (i == m - 1 && j == n - 1) {
                return t;
            }
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n) {
                    int nt = t + 1;
                    if (nt < grid[x][y]) {
                        // 若直接到达过早，通过相邻两格反复横跳调整到与 t+1 同奇偶的最早合法时刻
                        nt = grid[x][y] + (grid[x][y] - nt) % 2;
                    }
                    if (nt < dist[x][y]) {
                        // Dijkstra 松弛：发现更早到达时间则更新 dist 并入小根堆
                        dist[x][y] = nt;
                        pq.emplace(nt, x, y);
                    }
                }
            }
        }
    }
};