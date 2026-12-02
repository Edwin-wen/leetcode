// clang-format off
// ============================================================================
// 1745. 分割回文串 IV - 方法一：区间动态规划预处理 + 枚举双切点
//
// 【算法思路】
// 1. 区间 DP 预处理回文表：定义 f[i][j] 表示子串 s[i..j] 是否为回文串，初始全为 true（覆盖单字符与空区间）。倒序枚举左端点 i、正序枚举右端点 j > i，状态转移为 f[i][j] = (s[i] == s[j]) && (i + 1 == j || f[i + 1][j - 1])。
// 2. 枚举两道切口 i 和 j（0 <= i < j < n - 1），将字符串划分为三段非空子串 s[0..i]、s[i+1..j]、s[j+1..n-1]，若三段在 f 表中均为 true 则返回 true。
//
// 【图示推演】
// 例：s = 「abcbdd」(n = 6)
//   DP 预处理得：f[0][0]=true(「a」), f[1][3]=true(「bcb」), f[4][5]=true(「dd」)
//   枚举切点 i=0, j=3：
//     s[0..0]=「a」 | s[1..3]=「bcb」 | s[4..5]=「dd」 -> 三段皆回文，返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，区间 DP 预处理与枚举两个切点均耗时 O(n^2)。
// - 空间复杂度：O(n^2)，用于存储二维布尔回文表 f。
// ============================================================================
// clang-format on

class Solution {
    public boolean checkPartitioning(String s) {
        int n = s.length();
        boolean[][] f = new boolean[n][n];
        for (var g : f) {
            Arrays.fill(g, true);
        }
        for (int i = n - 1; i >= 0; --i) {
            for (int j = i + 1; j < n; ++j) {
                // 区间 DP 预处理所有子串 s[i..j] 是否为回文
                f[i][j] = s.charAt(i) == s.charAt(j) && (i + 1 == j || f[i + 1][j - 1]);
            }
        }
        // 枚举两道切口 i 与 j
        for (int i = 0; i < n - 2; ++i) {
            for (int j = i + 1; j < n - 1; ++j) {
                // O(1) 校验三段非空子串是否均为回文
                if (f[0][i] && f[i + 1][j] && f[j + 1][n - 1]) {
                    return true;
                }
            }
        }
        return false;
    }
}
