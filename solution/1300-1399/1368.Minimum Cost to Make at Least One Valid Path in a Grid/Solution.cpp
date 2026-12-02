// clang-format off
// ============================================================================
// 1368. 使网格图至少有一条有效路径的最小代价 - 方法一：双端队列 BFS
// 【算法思路】
// 将网格建模为边权仅为 0 或 1 的有向图：顺着格子箭头方向移动代价为 0，修改为其他三个方向移动代价为 1。
// 使用 0-1 BFS（双端队列）求从 (0, 0) 到 (m-1, n-1) 的最短路：0 权边扩展的新状态插入队首，1 权边扩展的新状态插入队尾，首次出队到达终点时即为最小代价。
// 【图示推演】
// grid = [[1,1],[2,2]] (1:右, 2:左, 3:下, 4:上)
// (0,0,d=0) -> 沿箭头右移 (0,1,d=0) 入队首；改方向下移 (1,0,d=1) 入队尾
// (0,1,d=0) -> 改方向下移 (1,1,d=1) 入队尾 -> 出队到达终点，最小代价 1
// 【复杂度分析】
// 时间复杂度：O(m * n)，空间复杂度：O(m * n)，其中 m、n 分别为网格的行数和列数。
// ============================================================================
// clang-format on

class Solution {
public:
    int minCost(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        vector<vector<bool>> vis(m, vector<bool>(n));
        vector<vector<int>> dirs = {{0, 0}, {0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        deque<pair<int, int>> q;
        q.push_back({0, 0});
        while (!q.empty()) {
            auto p = q.front();
            q.pop_front();
            int i = p.first / n, j = p.first % n, d = p.second;
            // 首次出队到达右下角即为最小修改代价
            if (i == m - 1 && j == n - 1) return d;
            if (vis[i][j]) continue;
            vis[i][j] = true;
            for (int k = 1; k <= 4; ++k) {
                int x = i + dirs[k][0], y = j + dirs[k][1];
                if (x >= 0 && x < m && y >= 0 && y < n) {
                    if (grid[i][j] == k)
                        // 沿原箭头方向移动代价为 0，插入队首优先扩展
                        q.push_front({x * n + y, d});
                    else
                        // 修改箭头方向代价为 1，插入队尾
                        q.push_back({x * n + y, d + 1});
                }
            }
        }
        return -1;
    }
};