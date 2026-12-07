// clang-format off
// ============================================================================
// 3129. 找出所有稳定的二进制数组 I - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j, k) 表示还剩 i 个 0、j 个 1 且当前位置填数字 k 时的稳定数组方案数。
// 以 k = 0 为例，前一位可填 0 或 1，方案数为 dfs(i-1, j, 0) + dfs(i-1, j, 1)；但若前一位填 0 且加上当前位恰好连续出现 limit+1 个 0，则非法，需减去倒数第 limit+1 位为 1 的情况 dfs(i-limit-1, j, 1)。k = 1 时同理，配合记忆化避免重复计算。
//
// 【图示推演】
// 示例：zero = 1, one = 2, limit = 1
//   dfs(1, 2, 0)：填 0 后剩 (0, 2)，前一位可为 0 或 1，再减超限项：
//     dfs(0, 2, 0) = 0, dfs(0, 2, 1) = 0 (因 2 > limit) -> 0
//   dfs(1, 2, 1)：填 1 后剩 (1, 1)：
//     dfs(1, 1, 0) = dfs(0, 1, 0) + dfs(0, 1, 1) - 0 = 0 + 1 = 1  (对应 [1,0])
//     dfs(1, 1, 1) = dfs(1, 0, 0) + dfs(1, 0, 1) - 0 = 1 + 0 = 1  (对应 [0,1])
//     减去超限项 dfs(1, 0, 0) = 1 (对应连续两个 1：[0,1,1])
//     结果 = 1 + 1 - 1 = 1  (唯一合法序列 [1,0,1])
//
// 【复杂度分析】
// 时间复杂度：O(zero * one)，共有 2 * (zero + 1) * (one + 1) 个状态，每个状态 O(1) 转移。
// 空间复杂度：O(zero * one)，用于记忆化表与递归调用栈。
// ============================================================================
// clang-format on

class Solution {
    private final int mod = (int) 1e9 + 7;
    private Long[][][] f;
    private int limit;

    public int numberOfStableArrays(int zero, int one, int limit) {
        f = new Long[zero + 1][one + 1][2];
        this.limit = limit;
        return (int) ((dfs(zero, one, 0) + dfs(zero, one, 1)) % mod);
    }

    private long dfs(int i, int j, int k) {
        if (i < 0 || j < 0) {
            return 0;
        }
        // 边界条件：剩余 0 用完时，仅当当前填 1 且剩余 1 不超过 limit 合法
        if (i == 0) {
            return k == 1 && j <= limit ? 1 : 0;
        }
        if (j == 0) {
            return k == 0 && i <= limit ? 1 : 0;
        }
        // 若当前状态已计算则直接返回缓存值
        if (f[i][j][k] != null) {
            return f[i][j][k];
        }
        if (k == 0) {
            f[i][j][k]
                // 填 0 时的转移：累加前一位为 0/1 的方案并减去超限非法分支
                = (dfs(i - 1, j, 0) + dfs(i - 1, j, 1) - dfs(i - limit - 1, j, 1) + mod) % mod;
        } else {
            f[i][j][k]
                = (dfs(i, j - 1, 0) + dfs(i, j - 1, 1) - dfs(i, j - limit - 1, 0) + mod) % mod;
        }
        return f[i][j][k];
    }
}