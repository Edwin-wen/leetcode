// clang-format off
// ============================================================================
// 2911. 得到 K 个半回文串的最少修改次数 - 方法一：预处理 + 动态规划
//
// 【算法思路】
// 先预处理每个子串 s[i..j]（1-based）变为半回文串的最少修改次数 g[i][j]：枚举子串长度 m 的所有真因数 d，将按步长 d 分组后的对称位置配对统计不同字符数并取最小值。
// 再做划分型动态规划：设 f[i][j] 表示将前 i 个字符划分为 j 个半回文串的最少修改次数，枚举上一段的结束位置 h（满足最后一段长度至少为 2），状态转移为 f[i][j] = min(f[h][j - 1] + g[h + 1][i])。
//
// 【图示推演】
// 以 s = 「abcac」, k = 2 为例：
//   预处理子串代价 g（1-based）：
//     s[1..2]=「ab」 (d=1) -> g[1][2]=1；s[3..5]=「cac」 (d=1) -> g[3][5]=0
//     s[1..3]=「abc」 (d=1) -> g[1][3]=1；s[4..5]=「ac」 (d=1) -> g[4][5]=1
//   划分 DP 转移（j=2, i=5）：
//     h=2: f[2][1] + g[3][5] = 1 + 0 = 1
//     h=3: f[3][1] + g[4][5] = 1 + 1 = 2
//   最终 f[5][2] = 1
//
// 【复杂度分析】
// 时间复杂度：O(n^3 * d(n) + n^2 * k)，其中 n 为字符串长度，d(n) 为 n 以内数的最大因数个数，预处理子串代价与划分 DP 均在可接受范围内。
// 空间复杂度：O(n^2 + n * k)，用于存储预处理数组 g 和 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
    public int minimumChanges(String s, int k) {
        int n = s.length();
        int[][] g = new int[n + 1][n + 1];
        int[][] f = new int[n + 1][k + 1];
        final int inf = 1 << 30;
        for (int i = 0; i <= n; ++i) {
            Arrays.fill(g[i], inf);
            Arrays.fill(f[i], inf);
        }
        for (int i = 1; i <= n; ++i) {
            for (int j = i; j <= n; ++j) {
                int m = j - i + 1;
                for (int d = 1; d < m; ++d) {
                    if (m % d == 0) {
                        int cnt = 0;
                        for (int l = 0; l < m; ++l) {
                            // 计算下标 l 在步长 d 分组下的回文对称位置 r
                            int r = (m / d - 1 - l / d) * d + l % d;
                            if (l >= r) {
                                break;
                            }
                            if (s.charAt(i - 1 + l) != s.charAt(i - 1 + r)) {
                                ++cnt;
                            }
                        }
                        // 更新子串 s[i..j] 变为半回文串的最少修改次数
                        g[i][j] = Math.min(g[i][j], cnt);
                    }
                }
            }
        }
        f[0][0] = 0;
        for (int i = 1; i <= n; ++i) {
            for (int j = 1; j <= k; ++j) {
                for (int h = 0; h < i - 1; ++h) {
                    // 枚举上一段右端点 h，转移前 i 个字符划分 j 段的最小代价
                    f[i][j] = Math.min(f[i][j], f[h][j - 1] + g[h + 1][i]);
                }
            }
        }
        return f[n][k];
    }
}