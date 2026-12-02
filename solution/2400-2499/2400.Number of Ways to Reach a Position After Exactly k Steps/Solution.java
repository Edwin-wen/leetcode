// clang-format off
// ============================================================================
// 2400. 恰好移动 k 步到达某一位置的方法数目 - 方法一：记忆化搜索
// 【算法思路】
// 数轴具有平移对称性，方案数仅取决于「当前位置到终点的距离 i」和「剩余步数 j」，因此定义 dfs(i, j) 表示距离终点为 i、还剩 j 步时的合法方案数。
// 若 i > j 说明即使全朝终点走也无法到达，剪枝返回 0；若 j == 0 则当且仅当 i == 0 返回 1；否则分别向远离终点（距离 i+1）与靠近终点（距离 |i-1|）各走一步并记忆化取模。
// 【图示推演】
// 以 startPos = 1, endPos = 2, k = 3 为例，初始距离 i = |1 - 2| = 1：
//   dfs(1, 3) = dfs(2, 2) + dfs(0, 2)
//   dfs(2, 2) = dfs(3, 1)[0] + dfs(1, 1)[1] = 1
//   dfs(0, 2) = dfs(1, 1)[1] + dfs(1, 1)[1] = 2
//   总方案数 = 1 + 2 = 3
// 【复杂度分析】
// 时间复杂度：O(k^2)，状态 (i, j) 满足 0 <= i <= j <= k，每个状态计算一次。
// 空间复杂度：O(k^2)，用于存储记忆化表格 f 与递归调用栈。
// ============================================================================
// clang-format on

class Solution {
    private Integer[][] f;
    private final int mod = (int) 1e9 + 7;

    public int numberOfWays(int startPos, int endPos, int k) {
        f = new Integer[k + 1][k + 1];
        // 以初始绝对距离和总步数 k 为入口进行记忆化搜索
        return dfs(Math.abs(startPos - endPos), k);
    }

    private int dfs(int i, int j) {
        // 剪枝：当前距离超过剩余步数时无解
        if (i > j || j < 0) {
            return 0;
        }
        if (j == 0) {
            return i == 0 ? 1 : 0;
        }
        if (f[i][j] != null) {
            return f[i][j];
        }
        // 状态转移：分别向远离与靠近终点方向移动一步
        int ans = dfs(i + 1, j - 1) + dfs(Math.abs(i - 1), j - 1);
        ans %= mod;
        return f[i][j] = ans;
    }
}