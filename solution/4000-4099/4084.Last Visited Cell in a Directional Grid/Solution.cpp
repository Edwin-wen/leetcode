// clang-format off
// ============================================================================
// 4084. 有向网格中的最后访问单元格 - 方法一：模拟
// 【算法思路】
// 从 (0, 0) 出发按当前格子的方向字符逐步模拟移动，并用二维布尔数组 vis 记录已访问的单元格以防止成环。
// 每一步先记录当前坐标 cur 并标记已访问，再计算下一步坐标；若下一步越界或已访问，则不执行该步，直接返回 cur。
// 【图示推演】
// 以 grid = [[「R」,「D」],[「U」,「L」]] 为例：
// (0,0) 「R」 -> 标记访问，移至 (0,1)
// (0,1) 「D」 -> 标记访问，移至 (1,1)
// (1,1) 「L」 -> 标记访问，移至 (1,0)
// (1,0) 「U」 -> 下一步 (0,0) 已访问，终止并返回 [1, 0]
// 【复杂度分析】
// 时间复杂度：O(mn)，每个单元格至多访问一次。
// 空间复杂度：O(mn)，用于维护二维访问标记数组 vis。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> lastVisitedCell(vector<vector<char>>& grid) {
        int m = grid.size(), n = grid[0].size();
        int r = 0, c = 0;
        vector<vector<bool>> vis(m, vector<bool>(n));
        while (true) {
            // 记录当前合法坐标并标记为已访问
            vector<int> cur = {r, c};
            vis[r][c] = true;
            // 根据当前单元格的方向字符更新下一步坐标
            switch (grid[r][c]) {
            case 'L': c--; break;
            case 'R': c++; break;
            case 'U': r--; break;
            case 'D': r++; break;
            }
            // 若下一步在网格内且未访问则继续移动，否则返回 cur
            if (r >= 0 && r < m && c >= 0 && c < n && !vis[r][c]) {
                continue;
            }
            return cur;
        }
    }
};