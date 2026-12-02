// clang-format off
// ============================================================================
// 1730. 获取食物的最短路径 - 方法一：广度优先搜索（BFS）
//
// 【算法思路】
// 网格中每步移动代价均为 1，求从唯一出发点 '*' 到任意食物 '#' 的最短步数，标准解法为按层扩展的 BFS。
// 1. 扫描网格找到起点 '*' 的坐标并入队。
// 2. 逐层向外扩展上下左右四个方向：首次遇到 '#' 时当前层数 ans 即为最短路径长度；遇到空地 'O' 时原地改为 'X' 标记已访问并入队，避免重复搜索。若队列为空仍未找到食物，返回 -1。
//
// 【图示推演】
// 例：grid = [['X','X','X','X'],['X','*','O','X'],['X','O','#','X'],['X','X','X','X']]
//   层 0：队列 [(1,1)]
//   层 1 (ans=1)：扩展 (1,2)='O', (2,1)='O'，原地置 'X' 并入队
//   层 2 (ans=2)：从 (1,2) 扩展到 (2,2)='#' -> 立即返回最短步数 2
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)，其中 m、n 为网格行列数，每个格子至多入队一次。
// - 空间复杂度：O(m * n)，最坏情况下 BFS 队列中同时存储 O(m * n) 个格子。
// ============================================================================
// clang-format on

class Solution {
public:
    const static inline vector<int> dirs = {-1, 0, 1, 0, -1};

    int getFood(vector<vector<char>>& grid) {
        int m = grid.size(), n = grid[0].size();
        queue<pair<int, int>> q;
        for (int i = 0, x = 1; i < m && x == 1; ++i) {
            for (int j = 0; j < n; ++j) {
                // 定位唯一起点 '*' 并加入 BFS 队列
                if (grid[i][j] == '*') {
                    q.emplace(i, j);
                    x = 0;
                    break;
                }
            }
        }
        int ans = 0;
        while (!q.empty()) {
            ++ans;
            for (int t = q.size(); t; --t) {
                auto [i, j] = q.front();
                q.pop();
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n) {
                        // 首次触达食物 '#'，当前层数 ans 即为最短路径长度
                        if (grid[x][y] == '#') return ans;
                        if (grid[x][y] == 'O') {
                            // 将已访问空地原地改为障碍 'X'，防止重复入队
                            grid[x][y] = 'X';
                            q.emplace(x, y);
                        }
                    }
                }
            }
        }
        return -1;
    }
};