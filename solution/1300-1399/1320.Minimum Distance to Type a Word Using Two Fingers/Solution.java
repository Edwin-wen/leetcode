// clang-format off
// ============================================================================
// 1320. 二指输入的的最小距离 - 方法一：动态规划
// 【算法思路】
// 定义 f[i][j][k] 表示输入完 word[i] 后，左手在字母 j、右手在字母 k 时的最小总移动距离（字母映射为 0..25，坐标为 (x/6, x%6)）。
// 初始输入 word[0] 时任意一指落在 word[0]、另一指在任意位置 j 代价均为 0。转移第 i 个字母 b（上一字母为 a）时，分别考虑「继续移动刚按过 a 的手指到 b」以及「移动另一根位于 k 的手指到 b（此时刚按过 a 的手指停在 a）」两种情况。
// 【图示推演】
// 示例：word = 「CAKE」(C=2, A=0, K=10, E=4)
// i=0 (C): f[0][C][*] = 0, f[0][*][C] = 0
// i=1 (A): 左手 C->A 代价 dist(C,A)=2 -> f[1][A][K]=2
// i=2 (K): 右手初始就在 K -> f[2][A][K]=2 + dist(K,K)=2
// i=3 (E): 右手 K->E 代价 dist(K,E)=1 -> f[3][A][E]=3 => 答案 3
// 【复杂度分析】
// 时间复杂度：O(n * 26^2)，虽然内层在 j == a 时有 26 次循环，但 j == a 仅触发一次，每步实际转移为 O(26)。
// 空间复杂度：O(n * 26^2)，用于存储三维 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
    public int minimumDistance(String word) {
        int n = word.length();
        final int inf = 1 << 30;
        int[][][] f = new int[n][26][26];
        for (int[][] g : f) {
            for (int[] h : g) {
                Arrays.fill(h, inf);
            }
        }
        for (int j = 0; j < 26; ++j) {
            // 初始化首字母状态，两指起始落位零代价
            f[0][word.charAt(0) - 'A'][j] = 0;
            f[0][j][word.charAt(0) - 'A'] = 0;
        }
        for (int i = 1; i < n; ++i) {
            int a = word.charAt(i - 1) - 'A';
            int b = word.charAt(i) - 'A';
            int d = dist(a, b);
            for (int j = 0; j < 26; ++j) {
                // 同一根手指从上一字母 a 移动到当前字母 b
                f[i][b][j] = Math.min(f[i][b][j], f[i - 1][a][j] + d);
                f[i][j][b] = Math.min(f[i][j][b], f[i - 1][j][a] + d);
                if (j == a) {
                    for (int k = 0; k < 26; ++k) {
                        int t = dist(k, b);
                        // 另一根手指从位置 k 移动到 b，上一字母所在手指不动
                        f[i][b][j] = Math.min(f[i][b][j], f[i - 1][k][a] + t);
                        f[i][j][b] = Math.min(f[i][j][b], f[i - 1][a][k] + t);
                    }
                }
            }
        }
        int ans = inf;
        for (int j = 0; j < 26; ++j) {
            ans = Math.min(ans, f[n - 1][j][word.charAt(n - 1) - 'A']);
            ans = Math.min(ans, f[n - 1][word.charAt(n - 1) - 'A'][j]);
        }
        return ans;
    }

    private int dist(int a, int b) {
        int x1 = a / 6, y1 = a % 6;
        int x2 = b / 6, y2 = b % 6;
        // 计算键盘上两个字母之间的曼哈顿距离
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }
}