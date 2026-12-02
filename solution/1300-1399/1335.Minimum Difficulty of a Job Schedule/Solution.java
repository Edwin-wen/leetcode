// clang-format off
// ============================================================================
// 1335. 工作计划的最低难度 - 方法一：动态规划
// 【算法思路】
// 定义 f[i][j] 为完成前 i 项工作、恰好分成 j 天时的最小总难度，初始 f[0][0] = 0，其余为正无穷。
// 枚举第 j 天完成的工作后缀区间 [k..i]（k 从 i 倒序到 1），倒序过程中同步维护该段最大难度 mx，状态转移为 f[i][j] = min(f[i][j], f[k-1][j-1] + mx)。
// 【图示推演】
// 示例: jobDifficulty = [6, 5, 4, 3, 2, 1], d = 2
// j=1: f[1..6][1] 均为前缀最大值 6
// j=2, i=6: 倒序枚举第 2 天起点 k:
//   k=6([1]):   mx=1 -> f[5][1]+1 = 6+1 = 7
//   k=5([2,1]): mx=2 -> f[4][1]+2 = 6+2 = 8 ... 最小值为 f[6][2] = 7
// 【复杂度分析】
// 时间复杂度：O(n^2 * d)，状态数 O(n * d)，每个状态倒序转移 O(n)。
// 空间复杂度：O(n * d)，用于存储二维 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
    public int minDifficulty(int[] jobDifficulty, int d) {
        final int inf = 1 << 30;
        int n = jobDifficulty.length;
        int[][] f = new int[n + 1][d + 1];
        for (var g : f) {
            Arrays.fill(g, inf);
        }
        f[0][0] = 0;
        for (int i = 1; i <= n; ++i) {
            // 前 i 项工作最多分成 min(d, i) 天
            for (int j = 1; j <= Math.min(d, i); ++j) {
                int mx = 0;
                // 倒序枚举第 j 天的起始工作 k 并维护最大难度 mx
                for (int k = i; k > 0; --k) {
                    mx = Math.max(mx, jobDifficulty[k - 1]);
                    // 从前 k-1 项用 j-1 天的状态转移
                    f[i][j] = Math.min(f[i][j], f[k - 1][j - 1] + mx);
                }
            }
        }
        return f[n][d] >= inf ? -1 : f[n][d];
    }
}