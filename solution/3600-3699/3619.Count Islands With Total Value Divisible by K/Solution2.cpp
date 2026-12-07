// clang-format off
// ============================================================================
// 3619. 总价值可以被 K 整除的岛屿数目 - 方法二：显式栈
// 【算法思路】
// 为避免蛇形岛屿导致递归深度达到 mn 而引发栈溢出，使用显式栈模拟深度优先搜索遍历每座四连通岛屿。
// 遇到值大于 0 的格子时，先将其价值加入 64 位总和 s、原地清零并压栈；循环弹出栈顶坐标，将四个方向上仍为正的邻居累加到 s、清零后压栈，入栈前清零可确保每个格子至多入栈一次，栈空后判断 s 能否被 k 整除。
// 【图示推演】
// 示例 grid = [[2,1],[5,0]], k = 8：
//   起点 (0,0)=2 -> s=2, 清零, stk=[(0,0)]
//   弹出 (0,0) -> 邻居 (0,1)=1,(1,0)=5 累加并清零 -> s=8, stk=[(0,1),(1,0)]
//   依次弹出 (1,0),(0,1) 无新邻居 -> 栈空, 8 % 8 == 0 -> ans++
// 【复杂度分析】
// 时间复杂度：O(mn)，每个格子至多入栈和出栈一次；空间复杂度：O(mn)，显式栈最多存储 mn 个坐标。
// ============================================================================
// clang-format on

class Solution {
public:
    int countIslands(vector<vector<int>>& grid, int k) {
        int m = grid.size(), n = grid[0].size();
        int dirs[5] = {-1, 0, 1, 0, -1};
        vector<pair<int, int>> stk;
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (!grid[i][j]) {
                    continue;
                }
                // 使用 64 位整数累加岛屿总价值，防止溢出
                long long s = grid[i][j];
                // 入栈前原地清零，防止同一格子重复入栈
                grid[i][j] = 0;
                stk.emplace_back(i, j);
                while (!stk.empty()) {
                    auto [x0, y0] = stk.back();
                    stk.pop_back();
                    for (int d = 0; d < 4; ++d) {
                        int x = x0 + dirs[d], y = y0 + dirs[d + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y]) {
                            // 邻居累加并清零后压入显式栈继续扩展
                            s += grid[x][y];
                            grid[x][y] = 0;
                            stk.emplace_back(x, y);
                        }
                    }
                // 整座岛屿遍历完毕，判断总价值能否被 k 整除
                }
                if (s % k == 0) {
                    ++ans;
                }
            }
        }
        return ans;
    }
};
