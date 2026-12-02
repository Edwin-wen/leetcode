// clang-format off
// ============================================================================
// 130. 被围绕的区域 - 方法二：并查集
//
// 【算法思路】
// 使用并查集维护所有 'O' 单元格的连通性，并额外引入一个虚拟超级节点 dummy = m * n 代表「边界连通域」。
// 遍历矩阵中的每个 'O'：若位于四条边界上，则将其与超级节点 m * n 合并；若位于内部，则将其与上下左右相邻的 'O' 合并。
// 全部合并完成后再次遍历矩阵，所有与超级节点不在同一连通分量（find(i*n+j) != find(m*n)）的 'O' 即是被完全围绕的格子，原地修改为 'X'。
//
// 【图示推演】
// 示例：虚拟节点 dummy = m * n
// 边界 'O' ---- merge ----> [dummy]
// 内部相连 'O' <-> 'O'：若某块挨着边界 -> 整块根连到 dummy -> 保留
// 内部孤立 'O' <-> 'O'：不连通 dummy   -> find(u) != find(dummy) -> 改为 'X'
//
// 【复杂度分析】
// - 时间复杂度：O(m * n * alpha(m * n))，其中 alpha 为阿克曼反函数，路径压缩下近似线性。
// - 空间复杂度：O(m * n)，并查集父指针数组 p 长度为 m * n + 1。
// ============================================================================
// clang-format on

class Solution {
public:
    void solve(vector<vector<char>>& board) {
        int m = board.size(), n = board[0].size();
        // 多开辟第 m*n 号节点作为代表所有边界的虚拟超级节点
        vector<int> p(m * n + 1);
        iota(p.begin(), p.end(), 0);
        function<int(int)> find = [&](int x) {
            return p[x] == x ? x : p[x] = find(p[x]);
        };
        int dirs[5] = {-1, 0, 1, 0, -1};
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (board[i][j] == 'O') {
                    // 位于边界上的 'O' 直接与虚拟节点 m*n 合并
                    if (i == 0 || i == m - 1 || j == 0 || j == n - 1) {
                        p[find(i * n + j)] = find(m * n);
                    } else {
                        for (int k = 0; k < 4; ++k) {
                            int x = i + dirs[k];
                            int y = j + dirs[k + 1];
                            if (board[x][y] == 'O') {
                                // 内部 'O' 与四邻域的 'O' 合并连通块
                                p[find(x * n + y)] = find(i * n + j);
                            }
                        }
                    }
                }
            }
        }
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 不与超级节点连通的 'O' 即被完全包围，替换为 'X'
                if (board[i][j] == 'O' && find(i * n + j) != find(m * n)) {
                    board[i][j] = 'X';
                }
            }
        }
    }
};