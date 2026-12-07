// clang-format off
// ============================================================================
// 3742. 网格中得分最大的路径 - 方法一：记忆化搜索
//
// 【算法思路】
// 从右下角 (m-1, n-1) 倒推到左上角 (0, 0)，定义 dfs(i, j, k) 表示从 (0, 0) 走到 (i, j) 且总花费不超过 k 的最大得分。
// 若越界或剩余花费 k < 0，返回 -inf 表示不可达；到达起点 (0, 0) 时（题目保证 grid[0][0] == 0）返回 0。
// 对于当前格 (i, j)，得分贡献为 grid[i][j]，若 grid[i][j] > 0 则消耗 1 点花费（nk = k - 1），
// 再从上方 (i-1, j) 与左方 (i, j-1) 转移取较大值，配合三维记忆化数组避免重复计算。
//
// 【图示推演】
// 以 grid = [[0, 1], [2, 0]], k = 1 为例：
// dfs(1, 1, 1): grid[1][1]=0 (花费 0, nk=1)
//   ├─ dfs(0, 1, 1): grid[0][1]=1 (花费 1, nk=0) -> dfs(0, 0, 0)=0 => 得分 1
//   └─ dfs(1, 0, 1): grid[1][0]=2 (花费 1, nk=0) -> dfs(0, 0, 0)=0 => 得分 2
// 取较大值 0 + max(1, 2) = 2 -> 返回 2。
//
// 【复杂度分析】
// 时间复杂度：O(m * n * k)，共有 m * n * (k + 1) 个状态，每个状态转移耗时 O(1)。
// 空间复杂度：O(m * n * k)，用于存储三维记忆化数组及递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxPathScore(vector<vector<int>>& grid, int k) {
        int m = grid.size();
        int n = grid[0].size();
        int inf = 1 << 30;
        vector f(m, vector(n, vector<int>(k + 1, -1)));

        auto dfs = [&](this auto&& dfs, int i, int j, int k) -> int {
            // 越界或花费超限时返回 -inf 表示路径无效
            if (i < 0 || j < 0 || k < 0) {
                return -inf;
            }
            if (i == 0 && j == 0) {
                return 0;
            }
            if (f[i][j][k] != -1) {
                return f[i][j][k];
            }

            int res = grid[i][j];
            int nk = k;
            // 当前格非 0 时扣除 1 点允许花费
            if (grid[i][j] > 0) {
                --nk;
            }

            int a = dfs(i - 1, j, nk);
            int b = dfs(i, j - 1, nk);
            // 从上方与左方两种前驱状态中取最大得分并记忆化
            res += max(a, b);

            return f[i][j][k] = res;
        };

        int ans = dfs(m - 1, n - 1, k);
        return ans < 0 ? -1 : ans;
    }
};
