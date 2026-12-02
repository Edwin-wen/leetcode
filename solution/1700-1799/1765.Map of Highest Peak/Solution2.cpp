// clang-format off
// ============================================================================
// 1765. 地图中的最高点 - 方法二：按层多源 BFS
//
// 【算法思路】
// 与方法一核心等价，将所有水域格子作为初始源点（高度 0）入队，陆地格子初始化为 -1。
// 在 BFS 外层循环中按当前队列长度分层弹出节点，将未访问的四邻域陆地高度设为当前高度 + 1 并加入下一层。
//
// 【图示推演】
// 以 isWater = [[0, 1], [0, 0]] 为例：
//   第 0 层：[(0,1)] -> 高度 0
//   第 1 层：[(0,0), (1,1)] -> 高度 1
//   第 2 层：[(1,0)] -> 高度 2
//   最终得到高度矩阵 [[1, 0], [2, 1]]
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个网格单元仅被访问一次。
// 空间复杂度：O(m * n)，用于存储 BFS 队列与结果矩阵。
// ============================================================================
// clang-format on

class Solution {
public:
    const int dirs[5] = {-1, 0, 1, 0, -1};

    vector<vector<int>> highestPeak(vector<vector<int>>& isWater) {
        int m = isWater.size(), n = isWater[0].size();
        vector<vector<int>> ans(m, vector<int>(n));
        queue<pair<int, int>> q;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 水域置 0 入队作为多源起点，陆地置 -1 表示未访问
                ans[i][j] = isWater[i][j] - 1;
                if (ans[i][j] == 0) {
                    q.emplace(i, j);
                }
            }
        }
        while (!q.empty()) {
            // 按当前层节点数 t 逐层推进多源 BFS
            for (int t = q.size(); t; --t) {
                auto [i, j] = q.front();
                q.pop();
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && ans[x][y] == -1) {
                        // 首次访问陆地格子时赋予高度 ans[i][j] + 1 并入队
                        ans[x][y] = ans[i][j] + 1;
                        q.emplace(x, y);
                    }
                }
            }
        }
        return ans;
    }
};