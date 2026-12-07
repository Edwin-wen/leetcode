// clang-format off
// ============================================================================
// 3753. 范围内总波动值 II - 方法一：数位 DP
//
// 【题目描述】
// 给你两个整数 num1 和 num2，表示一个 闭 区间 [num1, num2]。
//
// 一个数字的 波动值 定义为该数字中 峰 和 谷 的总数：
//
// - 如果一个数位 严格大于 其两个相邻数位，则该数位为 峰。
//
// - 如果一个数位 严格小于 其两个相邻数位，则该数位为 谷。
//
// - 数字的第一个和最后一个数位 不能 是峰或谷。
//
// - 任何少于 3 位的数字，其波动值均为 0。
//
// 返回范围 [num1, num2] 内所有数字的波动值之和。
//
// 示例 1：
//
// 输入： num1 = 120, num2 = 130
//
// 输出： 3
//
// 解释：
//
// 在范围 [120, 130] 内：
//
// - 120：中间数位 2 是峰，波动值 = 1。
//
// - 121：中间数位 2 是峰，波动值 = 1。
//
// - 130：中间数位 3 是峰，波动值 = 1。
//
// - 范围内所有其他数字的波动值均为 0。
//
// 因此，总波动值为 1 + 1 + 1 = 3。
//
// 示例 2：
//
// 输入： num1 = 198, num2 = 202
//
// 输出： 3
//
// 解释：
//
// 在范围 [198, 202] 内：
//
// - 198：中间数位 9 是峰，波动值 = 1。
//
// - 201：中间数位 0 是谷，波动值 = 1。
//
// - 202：中间数位 0 是谷，波动值 = 1。
//
// - 范围内所有其他数字的波动值均为 0。
//
// 因此，总波动值为 1 + 1 + 1 = 3。
//
// 示例 3：
//
// 输入： num1 = 4848, num2 = 4848
//
// 输出： 2
//
// 解释：
//
// 数字 4848：第二个数位 8 是峰，第三个数位 4 是谷，波动值为 2。
//
// 提示：
//
// - 1 <= num1 <= num2 <= 10^15
//
// 【算法思路】
// 数据范围增至 10^15，将区间和转化为前缀相减：calc(num2) - calc(num1 - 1)。
// 用数位 DP 从高位到低位填数，dfs(pos, prev2, prev1, started, limit) 同时返回两个值：
// (后续能构成的有效数字个数 cnt, 这些数字在后续产生的总波动值 wav)。
// 当已至少填过两位（prev2 != 10）且 prev1 严格大于或小于 prev2 与当前位 d 时，prev1 形成峰或谷（add = 1），
// 该峰/谷会对后续全部 tc 个合法数字各贡献 1 点波动值，故总波动值累加 tw + tc * add。
//
// 【图示推演】
// 以 calc(121) 为例，当高位已填 「12」(prev2=1, prev1=2) 来到个位 pos=2：
// d = 0: 2 > 1 且 2 > 0 (峰, add=1)，后续 tc=1, tw=0 -> 贡献 wav += 0 + 1*1 = 1
// d = 1: 2 > 1 且 2 > 1 (峰, add=1)，后续 tc=1, tw=0 -> 贡献 wav += 0 + 1*1 = 1
// 其余前缀同理累加，最终 calc(num2) - calc(num1 - 1) 即为区间总波动值。
//
// 【复杂度分析】
// 时间复杂度：O(L * 11 * 11 * 2 * 10)，其中 L = log10(num2) <= 16 为十进制位数。
// 空间复杂度：O(L * 11 * 11 * 2)，用于存储记忆化计数表与波动值表。
// ============================================================================
// clang-format on

class Solution {
    private char[] cs;
    private long[][][][] cnt;
    private long[][][][] wav;

    public long totalWaviness(long num1, long num2) {
        // 区间总波动值拆分为 calc(num2) - calc(num1 - 1)
        return calc(num2) - calc(num1 - 1);
    }

    private long calc(long x) {
        if (x < 0) {
            return 0;
        }
        cs = Long.toString(x).toCharArray();
        int n = cs.length;
        cnt = new long[n][11][11][2];
        wav = new long[n][11][11][2];
        for (int i = 0; i < n; ++i) {
            for (int a = 0; a < 11; ++a) {
                for (int b = 0; b < 11; ++b) {
                    Arrays.fill(cnt[i][a][b], -1);
                    Arrays.fill(wav[i][a][b], -1);
                }
            }
        }
        return dfs(0, 10, 10, 0, true)[1];
    }

    private long[] dfs(int pos, int prev2, int prev1, int started, boolean limit) {
        if (pos == cs.length) {
            return new long[] {started, 0};
        }
        // 非贴上界且已计算过时直接返回缓存结果
        if (!limit && cnt[pos][prev2][prev1][started] != -1) {
            return new long[] {cnt[pos][prev2][prev1][started], wav[pos][prev2][prev1][started]};
        }
        int up = limit ? cs[pos] - '0' : 9;
        long c = 0, w = 0;
        for (int d = 0; d <= up; ++d) {
            boolean nlimit = limit && d == up;
            int ns, np2, np1, add = 0;
            if (started == 0) {
                if (d == 0) {
                    ns = 0;
                    np2 = 10;
                    np1 = 10;
                } else {
                    ns = 1;
                    np2 = 10;
                    np1 = d;
                }
            } else {
                ns = 1;
                np2 = prev1;
                np1 = d;
                // 检查 prev1 是否构成峰或谷
                if (prev2 != 10 && ((prev1 > prev2 && prev1 > d) || (prev1 < prev2 && prev1 < d))) {
                    add = 1;
                }
            }
            long[] t = dfs(pos + 1, np2, np1, ns, nlimit);
            c += t[0];
            // 累加后续波动值与当前峰/谷对 t[0] 个数字的总贡献
            w += t[1] + t[0] * add;
        }
        if (!limit) {
            cnt[pos][prev2][prev1][started] = c;
            wav[pos][prev2][prev1][started] = w;
        }
        return new long[] {c, w};
    }
}
