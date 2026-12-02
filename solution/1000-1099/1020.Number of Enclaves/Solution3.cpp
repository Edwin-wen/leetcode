// clang-format off
// ============================================================================
// 1020. 飞地的数量 - 方法三：显式栈
//
// 【算法思路】
// 当网格中存在贴近边界蜿蜒数千格的陆地长链时，递归 DFS 存在栈溢出风险；而淹没操作只关心能否走到并标 0，不依赖递归返回值。
// 因此使用显式栈（迭代 DFS）代替系统调用栈：从边界陆地出发，先将该格置 0 后压入栈中。
// 循环弹出栈顶坐标，检查四个方向上仍为 1 的邻居，立即置 0 并入栈；全部边界淹没完毕后统计剩余 1 的总数。
//
// 【图示推演】
// 以边界陆地 (0,1) 连通 (0,2) -> (1,2) 为例：
// 起点 (0,1) 置 0 入栈: stk = [(0,1)]
// 弹出 (0,1)，发现 (0,2)==1 -> 置 0 入栈: stk = [(0,2)]
// 弹出 (0,2)，发现 (1,2)==1 -> 置 0 入栈: stk = [(1,2)]
// 弹出 (1,2)，无新陆地，栈空结束；最后累加矩阵剩余的 1。
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个单元格最多入栈和弹出各一次。
// 空间复杂度：O(m * n)，显式栈最多保存 O(m * n) 个坐标。
// ============================================================================
// clang-format on

class Solution {
public:
    int numEnclaves(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        const int dirs[5] = {-1, 0, 1, 0, -1};
        auto flood = [&](int i, int j) {
            // 使用显式栈迭代淹没连通块，避免深层递归爆栈
            vector<pair<int, int>> stk{{i, j}};
            grid[i][j] = 0;
            while (!stk.empty()) {
                auto [a, b] = stk.back();
                stk.pop_back();
                for (int k = 0; k < 4; ++k) {
                    int x = a + dirs[k], y = b + dirs[k + 1];
                    // 邻居为陆地时先置 0 再压栈，确保每格仅入栈一次
                    if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1) {
                        grid[x][y] = 0;
                        stk.emplace_back(x, y);
                    }
                }
            }
        };
        // 从上下边界陆地触发显式栈淹没
        for (int j = 0; j < n; ++j) {
            for (int i : {0, m - 1}) {
                if (grid[i][j] == 1) {
                    flood(i, j);
                }
            }
        }
        // 从左右边界陆地触发显式栈淹没
        for (int i = 0; i < m; ++i) {
            for (int j : {0, n - 1}) {
                if (grid[i][j] == 1) {
                    flood(i, j);
                }
            }
        }
        // 汇总矩阵中残留的 1
        int ans = 0;
        for (const auto& row : grid) {
            ans += accumulate(row.begin(), row.end(), 0);
        }
        return ans;
    }
};
