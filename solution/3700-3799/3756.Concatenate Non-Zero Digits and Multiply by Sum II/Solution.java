// clang-format off
// ============================================================================
// 3756. 连接非零数字并乘以其数字和 II - 方法一：前缀和
//
// 【算法思路】
// 预处理三个长度为 n + 1 的前缀数组：sumD[i] 记录前 i 个字符的数字和，cntN0[i] 记录前 i 个字符中非零数字个数，p[i] 记录前 i 个字符中非零数字按顺序拼接后的整数（对 10^9 + 7 取模），同时预处理 10 的幂次表 pow10。
// 对于每次查询 [l, r]，区间非零数字个数 n0 = cntN0[r+1] - cntN0[l]，区间数字和 sd = sumD[r+1] - sumD[l]。
// 由拼接关系 p[r+1] = p[l] * 10^n0 + x (mod M)，可在 O(1) 时间内求出 x = (p[r+1] - p[l] * pow10[n0]) mod M，再计算 x * sd mod M 即可。
//
// 【图示推演】
// 以 s = 「10203004」, 查询 [l=1, r=3]（子串 「020」）为例：
// 索引 i :  0  1  2  3  4
// 字符   :     1  0  2  0
// sumD   :  0  1  1  3  3  -> sd = sumD[4] - sumD[1] = 3 - 1 = 2
// cntN0  :  0  1  1  2  2  -> n0 = cntN0[4] - cntN0[1] = 2 - 1 = 1
// p      :  0  1  1 12 12  -> x = p[4] - p[1] * 10^1 = 12 - 10 = 2
// 查询结果：x * sd = 2 * 2 = 4。
//
// 【复杂度分析】
// 时间复杂度：O(n + q)，预处理前缀数组需 O(n)，每次查询 O(1)。
// 空间复杂度：O(n)，用于存储三个前缀数组（pow10 为常量级静态预处理表）。
// ============================================================================
// clang-format on

class Solution {
    private static final int MX = 100001;
    private static final int MOD = 1_000_000_007;
    private static final long[] POW10 = new long[MX];

    static {
        POW10[0] = 1;
        for (int i = 1; i < MX; i++) {
            // 预处理 10^i 对 MOD 取模的结果
            POW10[i] = POW10[i - 1] * 10 % MOD;
        }
    }

    public int[] sumAndMultiply(String s, int[][] queries) {
        int n = s.length();
        int[] sumD = new int[n + 1];
        int[] cntN0 = new int[n + 1];
        long[] p = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            int d = s.charAt(i - 1) - '0';
            sumD[i] = sumD[i - 1] + d;
            cntN0[i] = cntN0[i - 1] + (d > 0 ? 1 : 0);
            // 仅在当前数字非零时将其追加到前缀拼接数 p[i] 末尾
            p[i] = d > 0 ? (p[i - 1] * 10 + d) % MOD : p[i - 1];
        }

        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int l = queries[i][0], r = queries[i][1];
            int n0 = cntN0[r + 1] - cntN0[l];
            int sd = sumD[r + 1] - sumD[l];
            // 利用前缀拼接数与 10^n0 消去前 l 位贡献，得到区间拼接数 x
            long x = (p[r + 1] - p[l] * POW10[n0] % MOD + MOD) % MOD;
            ans[i] = (int) (x * sd % MOD);
        }
        return ans;
    }
}