// clang-format off
// ============================================================================
// 2266. 统计打字方案数 - 方法一：分组 + 动态规划
//
// 【算法思路】
// 不同数字按键的连续段彼此独立，总方案数为各连续相同字符段的方案数之积（对 10^9 + 7 取模）。
// 对单段长度为 i 的相同按键，普通键（非 '7'/'9'）每次可消耗 1~3 个字符，方案数 f[i] = f[i-1] + f[i-2] + f[i-3]；'7'/'9' 键每次可消耗 1~4 个字符，方案数 g[i] = g[i-1] + g[i-2] + g[i-3] + g[i-4]。
// 预处理打表 f 与 g 数组，再遍历字符串按连续相同字符分组并累乘对应方案数。
//
// 【图示推演】
// 以 pressedKeys = 「22233」 为例：
//   预处理：f = [1, 1, 2, 4, 7, ...], g = [1, 1, 2, 4, 8, ...]
//   分组 1：「222」(长度 3, 普通键) -> 方案数 f[3] = 4 (aaa/ab/ba/c)
//   分组 2：「33」 (长度 2, 普通键) -> 方案数 f[2] = 2 (dd/e)
//   总方案数：ans = 4 * 2 = 8
//
// 【复杂度分析】
// 时间复杂度：O(n)，预处理和分组遍历均为线性时间，其中 n 为字符串长度。
// 空间复杂度：O(N)，用于存储预处理数组 f 和 g（N = 10^5 + 10）。
// ============================================================================
// clang-format on

class Solution {
    private static final int N = 100010;
    private static final int MOD = (int) 1e9 + 7;
    private static long[] f = new long[N];
    private static long[] g = new long[N];
    static {
        f[0] = f[1] = 1;
        f[2] = 2;
        f[3] = 4;
        g[0] = g[1] = 1;
        g[2] = 2;
        g[3] = 4;
        for (int i = 4; i < N; ++i) {
            // 普通键（3 个字母）的递推：末尾可取 1~3 个字符
            f[i] = (f[i - 1] + f[i - 2] + f[i - 3]) % MOD;
            // 「7」/「9」键（4 个字母）的递推：末尾可取 1~4 个字符
            g[i] = (g[i - 1] + g[i - 2] + g[i - 3] + g[i - 4]) % MOD;
        }
    }

    public int countTexts(String pressedKeys) {
        long ans = 1;
        for (int i = 0, n = pressedKeys.length(); i < n; ++i) {
            char c = pressedKeys.charAt(i);
            int j = i;
            while (j + 1 < n && pressedKeys.charAt(j + 1) == c) {
                ++j;
            }
            int cnt = j - i + 1;
            // 按当前连续相同字符段的长度累乘对应方案数并取模
            ans = c == '7' || c == '9' ? ans * g[cnt] : ans * f[cnt];
            ans %= MOD;
            i = j;
        }
        return (int) ans;
    }
}
