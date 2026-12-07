// clang-format off
// ============================================================================
// 3459. 最长 V 形对角线段的长度 - 方法一：记忆化搜索
//
// 【算法思路】
// 将 4 个对角方向按顺时针顺序排成 dirs = {1, 1, -1, -1, 1}，使得方向 k 顺时针旋转 90 度后恰好为 (k + 1) % 4。
// 定义 dfs(i, j, k, cnt) 表示当前位于 (i, j)、下一步沿方向 k 前进且剩余可转向次数为 cnt 时，后续能延伸的最长步数。
// 下一步目标值 target 由当前格决定（1 后接 2，2 后接 0，0 后接 2）；若 (x, y) 合法且值匹配，则可选择继续沿方向 k 前进或在 cnt > 0 时转向 (k + 1) % 4，配合四维记忆化表避免重复搜索。
//
// 【图示推演】
// 顺时针方向编码 dirs = [1, 1, -1, -1, 1]:
//   k=0: (+1,+1) 右下 -> 顺时针转 -> k=1: (+1,-1) 左下
//   k=1: (+1,-1) 左下 -> 顺时针转 -> k=2: (-1,-1) 左上
//   k=2: (-1,-1) 左上 -> 顺时针转 -> k=3: (-1,+1) 右上
// 从每个值为 1 的格子出发，枚举 4 个初始方向取 dfs(i, j, k, 1) + 1 的最大值。
//
// 【复杂度分析】
// 时间复杂度：O(mn)，状态总数为 m * n * 4 * 2，每个状态转移为 O(1)。
// 空间复杂度：O(mn)，用于四维记忆化数组与递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    static constexpr int MAXN = 501;
    int f[MAXN][MAXN][4][2];

    int lenOfVDiagonal(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        int dirs[5] = {1, 1, -1, -1, 1};
        memset(f, -1, sizeof(f));

        auto dfs = [&](this auto&& dfs, int i, int j, int k, int cnt) -> int {
            if (f[i][j][k][cnt] != -1) {
                return f[i][j][k][cnt];
            }
            int x = i + dirs[k];
            int y = j + dirs[k + 1];
            // 根据当前格值推导下一格期望值：1->2, 2->0, 0->2
            int target = grid[i][j] == 1 ? 2 : (2 - grid[i][j]);
            if (x < 0 || x >= m || y < 0 || y >= n || grid[x][y] != target) {
                f[i][j][k][cnt] = 0;
                return 0;
            }
            int res = dfs(x, y, k, cnt);
            // 若仍允许转向，尝试在 (x, y) 处顺时针 90 度转向至 (k + 1) % 4
            if (cnt > 0) {
                res = max(res, dfs(x, y, (k + 1) % 4, 0));
            }
            f[i][j][k][cnt] = 1 + res;
            return 1 + res;
        };

        int ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 枚举所有值为 1 的起点与 4 个初始对角方向，更新最长长度
                if (grid[i][j] == 1) {
                    for (int k = 0; k < 4; ++k) {
                        ans = max(ans, dfs(i, j, k, 1) + 1);
                    }
                }
            }
        }
        return ans;
    }
};
