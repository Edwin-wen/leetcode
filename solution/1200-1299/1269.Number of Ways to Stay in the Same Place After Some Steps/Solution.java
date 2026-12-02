// clang-format off
// ============================================================================
// 1269. 停在原地的方案数 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j) 表示当前位于下标 i、还剩余 j 步操作时，最终恰好停在下标 0 的方案数，答案为 dfs(0, steps)。
// 虽然 arrLen 可达 10^6，但 steps <= 500，若当前位置 i > j 则即使每步向左也无法回到原点，直接剪枝返回 0；同样越界（i < 0 或 i >= arrLen 或 j < 0）返回 0。
// 当 i == 0 && j == 0 时找到一种合法方案返回 1；否则枚举本步偏移量 k in {-1, 0, 1}（左移、不动、右移），累加 dfs(i + k, j - 1) 并对 10^9 + 7 取模，使用二维数组 f 记忆化。
//
// 【图示推演】
// steps = 3, arrLen = 2:
// dfs(0, 3) = dfs(0, 2) + dfs(1, 2) (左移越界为 0)
// dfs(0, 2) = dfs(0, 1) + dfs(1, 1) = 1 + 1 = 2
// dfs(1, 2) = dfs(0, 1) + dfs(1, 1) = 1 + 1 = 2 (位置 2 越界) -> 总计 2 + 2 = 4
//
// 【复杂度分析】
// 时间复杂度：O(steps^2)，有效状态数不超过 steps * steps，每个状态转移 O(1)。
// 空间复杂度：O(steps^2)，用于记忆化表 f 与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private Integer[][] f;
    private int n;

    public int numWays(int steps, int arrLen) {
        f = new Integer[steps][steps + 1];
        n = arrLen;
        return dfs(0, steps);
    }

    private int dfs(int i, int j) {
        // 越界或当前位置大于剩余步数（不可能回到 0）时剪枝返回 0
        if (i > j || i >= n || i < 0 || j < 0) {
            return 0;
        }
        // 剩余 0 步且位于原点 0，返回 1 种合法方案
        if (i == 0 && j == 0) {
            return 1;
        }
        if (f[i][j] != null) {
            return f[i][j];
        }
        int ans = 0;
        final int mod = (int) 1e9 + 7;
        for (int k = -1; k <= 1; ++k) {
            // 枚举 -1、0、+1 三种移动方向累加方案数并取模
            ans = (ans + dfs(i + k, j - 1)) % mod;
        }
        return f[i][j] = ans;
    }
}