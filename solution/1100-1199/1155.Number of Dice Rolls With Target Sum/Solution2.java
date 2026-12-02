// clang-format off
// ============================================================================
// 1155. 掷骰子等于目标和的方法数 - 方法二：动态规划（滚动数组）
// 【算法思路】
// 观察状态转移方程可知，第 i 层的状态 f[i][j] 仅依赖于第 i - 1 层的状态 f[i - 1][j - h]。
// 因此用一维数组 f 表示上一层状态，每轮新建一维数组 g 计算当前层状态后再滚动替换 f，将空间复杂度降至 O(target)。
// 【图示推演】
// 以 n = 2, k = 6, target = 7 为例：
//   初始 f = [1, 0, 0, 0, 0, 0, 0, 0]
//   i = 1: g[1..6] = 1 -> 滚动 f = g
//   i = 2: g[7] = f[6] + f[5] + ... + f[1] = 6 -> 返回 f[7] = 6。
// 【复杂度分析】
// 时间复杂度：O(n * k * target)；空间复杂度：O(target)。
// ============================================================================
// clang-format on

class Solution {
    public int numRollsToTarget(int n, int k, int target) {
        final int mod = (int) 1e9 + 7;
        int[] f = new int[target + 1];
        // 初始化上一层状态 f[0] = 1
        f[0] = 1;
        for (int i = 1; i <= n; ++i) {
            int[] g = new int[target + 1];
            for (int j = 1; j <= Math.min(target, i * k); ++j) {
                for (int h = 1; h <= Math.min(j, k); ++h) {
                    // 枚举当前骰子点数 h 累加上一层方案数
                    g[j] = (g[j] + f[j - h]) % mod;
                }
            }
            // 滚动替换 f 为当前层数组 g
            f = g;
        }
        return f[target];
    }
}