// clang-format off
// ============================================================================
// 1030. 距离顺序排列矩阵单元格 - 方法一：BFS
//
// 【算法思路】
// 曼哈顿距离等价于网格图上四连通的最短步数，因此从中心点 (rCenter, cCenter) 出发进行广度优先搜索（BFS），每扩展一层，曼哈顿距离恰好增加 1。
// 使用队列按层遍历，配合二维访问数组 vis 避免重复入队，节点出队顺序即满足距离从小到大的要求。
//
// 【图示推演】
// 示例：rows=2, cols=2, center=(0,1)
// 距离 0: 队列 [(0,1)] -> 输出 (0,1)，入队 (0,0), (1,1)
// 距离 1: 队列 [(0,0),(1,1)] -> 输出 (0,0), (1,1)，入队 (1,0)
// 距离 2: 队列 [(1,0)] -> 输出 (1,0) => 结果 [[0,1],[0,0],[1,1],[1,0]]
//
// 【复杂度分析】
// - 时间复杂度：O(rows * cols)，每个单元格恰好入队和出队一次。
// - 空间复杂度：O(rows * cols)，用于存储访问标记数组 vis 与队列。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> allCellsDistOrder(int rows, int cols, int rCenter, int cCenter) {
        queue<pair<int, int>> q;
        q.emplace(rCenter, cCenter);
        vector<vector<int>> ans;
        bool vis[rows][cols];
        memset(vis, false, sizeof(vis));
        vis[rCenter][cCenter] = true;
        // 相邻四方向偏移量：上、右、下、左
        int dirs[5] = {-1, 0, 1, 0, -1};
        while (!q.empty()) {
            for (int n = q.size(); n; --n) {
                auto [i, j] = q.front();
                q.pop();
                // 按 BFS 层序出队，距离自然由小到大
                ans.push_back({i, j});
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k];
                    int y = j + dirs[k + 1];
                    // 检查边界与访问状态，未访问的邻格标记后入队
                    if (x >= 0 && x < rows && y >= 0 && y < cols && !vis[x][y]) {
                        vis[x][y] = true;
                        q.emplace(x, y);
                    }
                }
            }
        }
        return ans;
    }
};