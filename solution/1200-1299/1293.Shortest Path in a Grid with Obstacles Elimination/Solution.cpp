// clang-format off
// ============================================================================
// 1293. 网格中的最短路径 - 方法一：带剩余消除次数的分层 BFS
// 【算法思路】
// 从 (0, 0) 到 (m-1, n-1) 的曼哈顿最短路径长度为 m + n - 2，途中最多经过 m + n - 3 个中间格子。若 k >= m + n - 3，直接走曼哈顿最短路径即可，立即返回 m + n - 2。
// 否则使用广度优先搜索（BFS），将状态扩展为三元组 (i, j, rem)，表示到达格子 (i, j) 时还剩余 rem 次消除障碍的机会。
// 向四邻域扩展时：遇到空地 0 保持 rem 不变，遇到障碍 1 且 rem > 0 时消耗 1 次机会变为 rem - 1；用三维数组 vis 去重，首次抵达终点时的 BFS 层数即为最短步数。
// 【图示推演】
// 示例 1：5x3 网格，k = 1（m+n-3 = 5 > k，需 BFS）
//   第 0 层：(0, 0, 1)
//   第 1~4 层：沿右侧空地推进至 (2, 2, 1)
//   第 5 层：(2, 2, 1) 向下消除 (3, 2) 处的障碍 -> 进入 (3, 2, 0)
//   第 6 层：(3, 2, 0) 向下抵达终点 (4, 2) -> 返回 6
// 【复杂度分析】
// 时间复杂度：O(m * n * min(k, m + n))，每个状态至多入队一次；空间复杂度：O(m * n * min(k, m + n))。
// ============================================================================
// clang-format on

class Solution {
public:
    int shortestPath(vector<vector<int>>& grid, int k) {
        int m = grid.size(), n = grid[0].size();
        // 若可消除次数足够覆盖曼哈顿路径上所有中间格，直接返回最短距离 m + n - 2
        if (k >= m + n - 3) return m + n - 2;
        queue<vector<int>> q;
        q.push({0, 0, k});
        vector<vector<vector<bool>>> vis(m, vector<vector<bool>>(n, vector<bool>(k + 1)));
        vis[0][0][k] = true;
        int ans = 0;
        vector<int> dirs = {-1, 0, 1, 0, -1};
        while (!q.empty()) {
            ++ans;
            for (int i = q.size(); i > 0; --i) {
                auto p = q.front();
                k = p[2];
                q.pop();
                for (int j = 0; j < 4; ++j) {
                    int x = p[0] + dirs[j], y = p[1] + dirs[j + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n) {
                        // BFS 首次抵达终点，当前层数 ans 即为最短路径步数
                        if (x == m - 1 && y == n - 1) return ans;
                        if (grid[x][y] == 0 && !vis[x][y][k]) {
                            q.push({x, y, k});
                            vis[x][y][k] = true;
                        // 遇到障碍且仍有消除次数时，消耗一次消除机会并入队
                        } else if (grid[x][y] == 1 && k > 0 && !vis[x][y][k - 1]) {
                            q.push({x, y, k - 1});
                            vis[x][y][k - 1] = true;
                        }
                    }
                }
            }
        }
        return -1;
    }
};