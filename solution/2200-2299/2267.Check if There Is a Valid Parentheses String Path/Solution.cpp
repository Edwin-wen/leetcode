// clang-format off
// ============================================================================
// 2267. 检查是否有合法括号字符串路径 - 方法一：DFS + 剪枝
//
// 【算法思路】
// 路径长度固定为 m + n - 1；若长度为奇数、起点为 ')' 或终点为 '('，必然无合法路径，直接返回 false。
// 使用记忆化搜索 dfs(i, j, k)，表示当前位于 (i, j) 且进入该格前左括号比右括号多 k 个时，是否存在合法路径。
// 更新 k 后，若 k < 0 或 k 大于剩余可走步数（剪枝）则不可行；到达右下角时检查 k == 0；已访问过的失败状态用 vis[i][j][k] 记忆化避免重复搜索。
//
// 【图示推演】
// 以 2x2 网格 [ ['(', ')'], ['(', ')'] ] 为例（路径长 3 为奇数，直接剪枝返回 false）。
// 以 2x3 网格 [ ['(', '(', ')'], [')', '(', ')'] ] 为例（路径长 4）：
//   (0,0) '(' -> k=1 -> 向下 (1,0) ')' -> k=0
//   -> 向右 (1,1) '(' -> k=1 -> 向右 (1,2) ')' -> k=0 到达终点 -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(m * n * (m + n))，每个状态 (i, j, k) 最多访问一次。
// 空间复杂度：O(m * n * (m + n))，用于存储记忆化数组 vis 及递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    bool hasValidPath(vector<vector<char>>& grid) {
        int m = grid.size(), n = grid[0].size();
        // 路径长度为奇数、起点为右括号或终点为左括号时必无解
        if ((m + n - 1) % 2 || grid[0][0] == ')' || grid[m - 1][n - 1] == '(') {
            return false;
        }
        bool vis[m][n][m + n];
        memset(vis, false, sizeof(vis));
        int dirs[3] = {1, 0, 1};
        auto dfs = [&](this auto&& dfs, int i, int j, int k) -> bool {
            if (vis[i][j][k]) {
                return false;
            }
            vis[i][j][k] = true;
            // 更新括号平衡度 k（左括号 +1，右括号 -1）
            k += grid[i][j] == '(' ? 1 : -1;
            // 剪枝：平衡度不能为负，也不能超过剩余步数所能抵消的上限
            if (k < 0 || k > m - i + n - j) {
                return false;
            }
            if (i == m - 1 && j == n - 1) {
                return k == 0;
            }
            for (int d = 0; d < 2; ++d) {
                int x = i + dirs[d], y = j + dirs[d + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && dfs(x, y, k)) {
                    return true;
                }
            }
            return false;
        };
        return dfs(0, 0, 0);
    }
};
