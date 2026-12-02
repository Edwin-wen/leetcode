// clang-format off
// ============================================================================
// 417. 太平洋大西洋水流问题 - 方法一：多源 BFS 逆流搜索
//
// 【算法思路】
// 正向从每个格子往低处流水需要重复探索大量公共路径。逆向思考：水只能从高处或等高处流向低处，因此从太平洋边界（左、上）和大西洋边界（右、下）各自出发，逆流向「高度不低于当前格」的邻格爬坡。
// 分别用队列 q1、q2 和访问矩阵 vis1、vis2 对两大洋执行多源广度优先搜索（BFS）。
// 搜索结束后，同时被 vis1[i][j] 和 vis2[i][j] 标记为 true 的单元格即为雨水可同时流向太平洋和大西洋的坐标。
//
// 【图示推演】
// 逆流规则：当前格 (x, y) -> 邻格 (nx, ny) 需满足 heights[nx][ny] >= heights[x][y]
//   太平洋边界 (上边 & 左边) ===多源 BFS===> 标记 vis1
//   大西洋边界 (下边 & 右边) ===多源 BFS===> 标记 vis2
//   最终答案 = { (i, j) | vis1[i][j] && vis2[i][j] }
//
// 【复杂度分析】
// 时间复杂度：O(mn)，两次 BFS 中每个单元格最多入队一次。
// 空间复杂度：O(mn)，两个布尔访问矩阵与队列最多存储 mn 个元素。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> pacificAtlantic(vector<vector<int>>& heights) {
        int m = heights.size(), n = heights[0].size();
        vector<vector<bool>> vis1(m, vector<bool>(n, false)), vis2(m, vector<bool>(n, false));
        queue<pair<int, int>> q1, q2;
        vector<int> dirs = {-1, 0, 1, 0, -1};

        for (int i = 0; i < m; ++i) {
            // 分别将左边界（太平洋）与右边界（大西洋）格子作为多源 BFS 起点
            q1.emplace(i, 0);
            vis1[i][0] = true;
            q2.emplace(i, n - 1);
            vis2[i][n - 1] = true;
        }
        for (int j = 0; j < n; ++j) {
            // 分别将上边界（太平洋）与下边界（大西洋）格子加入对应队列
            q1.emplace(0, j);
            vis1[0][j] = true;
            q2.emplace(m - 1, j);
            vis2[m - 1][j] = true;
        }

        auto bfs = [&](queue<pair<int, int>>& q, vector<vector<bool>>& vis) {
            while (!q.empty()) {
                auto [x, y] = q.front();
                q.pop();
                // 逆流爬坡：仅当相邻格高度不低于当前格且未访问时入队
                for (int k = 0; k < 4; ++k) {
                    int nx = x + dirs[k], ny = y + dirs[k + 1];
                    if (nx >= 0 && nx < m && ny >= 0 && ny < n
                        && !vis[nx][ny]
                        && heights[nx][ny] >= heights[x][y]) {
                        vis[nx][ny] = true;
                        q.emplace(nx, ny);
                    }
                }
            }
        };

        bfs(q1, vis1);
        bfs(q2, vis2);

        vector<vector<int>> ans;
        for (int i = 0; i < m; ++i)
            for (int j = 0; j < n; ++j)
                // 收集同时能逆流到达两大洋边界的交集坐标
                if (vis1[i][j] && vis2[i][j])
                    ans.push_back({i, j});
        return ans;
    }
};
