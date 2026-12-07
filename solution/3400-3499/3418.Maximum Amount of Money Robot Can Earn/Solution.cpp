// clang-format off
// ============================================================================
// 3418. 机器人可以获得的最大金币数 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义状态 dfs(i, j, k) 表示机器人位于 (i, j) 且剩余 k 次感化机会时，走到终点 (m - 1, n - 1) 能获得的最大金币数。
// 在每个格子上，常规转移为收取 coins[i][j] 后向右或向下走；若 coins[i][j] < 0 且 k > 0，还可消耗 1 次感化机会免于扣费，直接取向右或向下且剩余 k - 1 次的最大值。
// 终点处若 k > 0 则取 max(0, coins[m-1][n-1])，越界返回极小值，配合三维记忆化数组避免重复计算。
//
// 【图示推演】
// 示例: coins = [[0, 1, -1], [1, -2, 3], [2, -3, 4]]
// 最优路径与剩余感化次数 k:
//   (0,0,k=2) +0 -> (0,1,k=2) +1 -> (1,1,k=2) 遇到-2 感化(k->1) +0
//   -> (1,2,k=1) +3 -> (2,2,k=1) +4，总金币 = 0 + 1 + 0 + 3 + 4 = 8
//
// 【复杂度分析】
// 时间复杂度：O(mn)，状态数为 3mn，每个状态转移为 O(1)。
// 空间复杂度：O(mn)，用于记忆化表与递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumAmount(vector<vector<int>>& coins) {
        int m = coins.size(), n = coins[0].size();
        vector<vector<vector<int>>> f(m, vector<vector<int>>(n, vector<int>(3, -1)));
        auto dfs = [&](this auto&& dfs, int i, int j, int k) -> int {
            if (i >= m || j >= n) {
                return INT_MIN / 2;
            }
            if (f[i][j][k] != -1) {
                return f[i][j][k];
            }
            // 到达终点：若仍有感化次数且为负值，则可感化为 0
            if (i == m - 1 && j == n - 1) {
                return k > 0 ? max(0, coins[i][j]) : coins[i][j];
            }
            // 不使用感化：收取当前格金币并向下方或右方转移
            int ans = coins[i][j] + max(dfs(i + 1, j, k), dfs(i, j + 1, k));
            // 当前为负值且仍有感化次数：尝试消耗 1 次感化免除扣费
            if (coins[i][j] < 0 && k > 0) {
                ans = max({ans, dfs(i + 1, j, k - 1), dfs(i, j + 1, k - 1)});
            }
            return f[i][j][k] = ans;
        };
        return dfs(0, 0, 2);
    }
};
