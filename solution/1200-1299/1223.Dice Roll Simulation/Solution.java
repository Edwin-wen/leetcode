// clang-format off
// ============================================================================
// 1223. 掷骰子模拟 - 方法一：记忆化搜索
// 【算法思路】
// 1. 定义 dfs(i, j, x) 表示已掷 i 次、上一次点数为 j 且已连续出现 x 次时，完成剩余 n - i 次投掷的合法方案数，初始调用 dfs(0, 0, 0)。
// 2. 递归边界 i >= n 返回 1；否则枚举本次点数 k in [1..6]：若 k != j 则重置连续次数为 1（转移到 dfs(i+1, k, 1)），若 k == j 且 x < rollMax[j-1] 则转移到 dfs(i+1, j, x+1)，结果记忆化并模 10^9 + 7。
// 【图示推演】
// n = 2, rollMax = [1, 1, 2, 2, 2, 3]
// dfs(0,0,0) -> 第 1 次可掷 1..6 共 6 种，进入 dfs(1, k, 1)
// dfs(1,1,1): k=1 受 rollMax[0]=1 限制不可续掷，仅 k=2..6 合法 -> 返回 5
// 同理 k=2 返回 5，k=3..6 各返回 6 -> 总计 5 + 5 + 6*4 = 34
// 【复杂度分析】
// 时间复杂度：O(n * 6^2 * M)，M <= 15 为最大连续限制；空间复杂度：O(n * 6 * M)。
// ============================================================================
// clang-format on

class Solution {
    private Integer[][][] f;
    private int[] rollMax;

    public int dieSimulator(int n, int[] rollMax) {
        f = new Integer[n][7][16];
        this.rollMax = rollMax;
        return dfs(0, 0, 0);
    }

    private int dfs(int i, int j, int x) {
        if (i >= f.length) {
            return 1;
        }
        // 记忆化剪枝，避免重复计算相同子问题
        if (f[i][j][x] != null) {
            return f[i][j][x];
        }
        long ans = 0;
        for (int k = 1; k <= 6; ++k) {
            if (k != j) {
                // 换面掷出点数 k，连续次数归 1
                ans += dfs(i + 1, k, 1);
            } else if (x < rollMax[j - 1]) {
                // 未超连续上限时继续掷出点数 j
                ans += dfs(i + 1, j, x + 1);
            }
        }
        ans %= 1000000007;
        return f[i][j][x] = (int) ans;
    }
}
