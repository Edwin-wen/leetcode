// clang-format off
// ============================================================================
// 2117. 一个区间内所有数乘积的缩写 - 方法一：分解质因子 + 分别维护前后缀
// 【算法思路】
// 乘积末尾 0 的个数 c 等于区间 [left, right] 中所有数含有的质因子 2 与质因子 5 总数的较小值，即 c = min(cnt2, cnt5)。
// 再次遍历区间，对后缀 suf 乘以当前数并依次扣除 c 个因子 2 和 c 个因子 5（消除末尾 0），当 suf >= 10^10 时标记 gt = true 并对 10^10 取模以保留后 5 位精度；
// 同时用浮点数 pre 维护乘积的高位有效数字，每当 pre > 10^5 时不断除以 10，使其始终落在 [10^4, 10^5) 之间以保留前 5 位。
// 最后若 gt 为真（去零后位数超过 10），按 「前5位...后5位eC」 格式化输出，否则直接输出完整去零结果 「sufeC」。
// 【图示推演】
// 示例: left = 1, right = 4
// 统计因子: cnt2 = 3 (2, 4), cnt5 = 0 -> c = min(3, 0) = 0
// 累乘去零: suf = 1*2*3*4 = 24 < 10^10 -> gt = false
// 未超过 10 位，直接返回 「24e0」
// 【复杂度分析】
// 时间复杂度：O((right - left) * log(right))，用于统计因子 2、5 及区间累乘。
// 空间复杂度：O(1)，仅使用常数额外变量。
// ============================================================================
// clang-format on

class Solution {

    public String abbreviateProduct(int left, int right) {
        int cnt2 = 0, cnt5 = 0;
        // 统计区间内因子 2 和因子 5 的个数，c = min(cnt2, cnt5) 为末尾 0 数目
        for (int i = left; i <= right; ++i) {
            int x = i;
            for (; x % 2 == 0; x /= 2) {
                ++cnt2;
            }
            for (; x % 5 == 0; x /= 5) {
                ++cnt5;
            }
        }
        int c = Math.min(cnt2, cnt5);
        cnt2 = cnt5 = c;
        long suf = 1;
        double pre = 1;
        boolean gt = false;
        for (int i = left; i <= right; ++i) {
            // 扣除 c 个因子 2 和 5 消除末尾 0，并用 10^10 取模维护后缀及位数标记 gt
            for (suf *= i; cnt2 > 0 && suf % 2 == 0; suf /= 2) {
                --cnt2;
            }
            for (; cnt5 > 0 && suf % 5 == 0; suf /= 5) {
                --cnt5;
            }
            if (suf >= (long) 1e10) {
                gt = true;
                suf %= (long) 1e10;
            }
            // 使用 double 维护乘积前 5 位数字，大于 10^5 时不断除以 10
            for (pre *= i; pre > 1e5; pre /= 10) {
            }
        }
        if (gt) {
            return (int) pre + "..." + String.format("%05d", suf % (int) 1e5) + "e" + c;
        }
        return suf + "e" + c;
    }
}