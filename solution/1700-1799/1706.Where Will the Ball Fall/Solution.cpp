// clang-format off
// ============================================================================
// 1706. 球会落何处 - 方法一：分情况讨论 + DFS
// 【算法思路】
// 对顶部每一列 j 独立模拟下落过程，定义 dfs(i, j) 返回球从 (i, j) 出发最终落出的列号（卡住返回 -1）。
// 当 i == m 时成功落出返回 j；若在左边界遇到 -1、在右边界遇到 1、或相邻两格形成「1, -1」的 V 形槽则卡住返回 -1；否则沿挡板方向递归至 (i + 1, j + grid[i][j])。
// 【图示推演】
// 挡板方向与卡住条件：
//   grid[i][j] =  1 (╲): 若 j==n-1 或右侧为 ╱ (-1) -> 卡住(-1)；否则 -> (i+1, j+1)
//   grid[i][j] = -1 (╱): 若 j==0   或左侧为 ╲ ( 1) -> 卡住(-1)；否则 -> (i+1, j-1)
//   到达 i == m 行 -> 返回当前列 j
// 【复杂度分析】
// 时间复杂度：O(mn)；空间复杂度：O(m)（递归栈深度），其中 m、n 为网格行列数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> findBall(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        vector<int> ans(n);
        function<int(int, int)> dfs = [&](int i, int j) {
            // 成功穿过所有行，返回最终落出的列号
            if (i == m) {
                return j;
            }
            if (j == 0 && grid[i][j] == -1) {
                return -1;
            }
            if (j == n - 1 && grid[i][j] == 1) {
                return -1;
            }
            // 相邻两格形成 V 形槽（右导 + 左导）时球被卡住
            if (grid[i][j] == 1 && grid[i][j + 1] == -1) {
                return -1;
            }
            if (grid[i][j] == -1 && grid[i][j - 1] == 1) {
                return -1;
            }
            // 沿当前挡板方向斜向进入下一行
            return grid[i][j] == 1 ? dfs(i + 1, j + 1) : dfs(i + 1, j - 1);
        };
        for (int j = 0; j < n; ++j) {
            ans[j] = dfs(0, j);
        }
        return ans;
    }
};