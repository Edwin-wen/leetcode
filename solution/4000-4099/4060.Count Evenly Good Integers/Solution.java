// clang-format off
// ============================================================================
// 4060. 统计偶好数 - 方法一：数位 DP
// 【算法思路】
// 令 F(x) 表示 [0, x] 中偶好数的个数，答案转化为 F(r) - F(l - 1)。将 x 转为十进制字符串后，从高位到低位进行记忆化搜索 dfs(pos, st, lim)，其中 st 为已填入偶数数字个数模 2，lim 表示是否受上界约束。
// 由于 0..9 中奇偶数字各 5 个，自由位上两种奇偶方案数对称，对位数不足的数补前导零后在 [0, 10^(d-1)-1] 上与真实写法的偶好数数量恰好一致，因此无需额外维护前导零状态。
// 【图示推演】
// 示例: l = 18, r = 22 -> 计算 calc(22) - calc(17)
// dfs(pos, st, lim): 填入偶数 i 时 st 翻转 (st + (i&1^1)) % 2，填入奇数时 st 不变
// 区间 [18, 22] 逐个核对偶数数字个数:
// 18(1个偶,奇) | 19(0个偶,偶->计入) | 20(2个偶,偶->计入) | 21(1个偶,奇) | 22(2个偶,偶->计入)
// 合计 3 个偶好数 -> calc(22) - calc(17) = 3
// 【复杂度分析】
// 时间复杂度：O(log r * 10)，空间复杂度：O(log r)。
// ============================================================================
// clang-format on

class Solution {
    String s;
    long[][][] f;

    public long countEvenlyGoodIntegers(long l, long r) {
        // 前缀差分：用 [0, r] 减去 [0, l - 1] 的偶好数个数
        return calc(r) - calc(l - 1);
    }

    private long calc(long x) {
        s = String.valueOf(x);
        f = new long[s.length()][2][2];
        for (long[][] a : f) {
            for (long[] b : a) {
                Arrays.fill(b, -1);
            }
        }
        return dfs(0, 0, true);
    }

    // 数位 DP 记忆化搜索，状态为 (位置, 偶数个数奇偶性, 是否贴合上界)
    private long dfs(int pos, int st, boolean lim) {
        if (pos >= s.length()) {
            return st ^ 1;
        }
        int k = lim ? 1 : 0;
        if (f[pos][st][k] != -1) {
            return f[pos][st][k];
        }
        // 依据上界约束确定当前位可枚举的最大数字 up
        int up = lim ? s.charAt(pos) - '0' : 9;
        long res = 0;
        for (int i = 0; i <= up; ++i) {
            // 枚举数字 i，偶数字使 st 翻转，并传递新的上界约束
            res += dfs(pos + 1, (st + (i & 1 ^ 1)) % 2, lim && i == up);
        }
        return f[pos][st][k] = res;
    }
}