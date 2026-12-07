// clang-format off
// ============================================================================
// 483. 最小好进制 - 方法一：二分查找
//
// 【题目描述】
// 以字符串的形式给出 n , 以字符串的形式返回 n 的最小 好进制 。
//
// 如果 n 的 k(k>=2) 进制数的所有数位全为1，则称 k(k>=2) 是 n 的一个 好进制 。
//
// 示例 1：
//
// 输入：n = "13"
// 输出："3"
// 解释：13 的 3 进制是 111。
//
// 示例 2：
//
// 输入：n = "4681"
// 输出："8"
// 解释：4681 的 8 进制是 11111。
//
// 示例 3：
//
// 输入：n = "1000000000000000000"
// 输出："999999999999999999"
// 解释：1000000000000000000 的 999999999999999999 进制是 11。
//
// 提示：
//
// - n 的取值范围是 [3, 10^18]
//
// - n 没有前导 0
//
// 【算法思路】
// 若 n 在 k 进制下全为 1 且共 len 位，则 n = 1 + k + ... + k^(len-1)。由 k >= 2 与 n <= 10^18 知最大位数不超过 63。
// 位数越多对应进制 k 越小，因此从高到低枚举位数，对固定位数在 [2, n-1] 内二分查找 k，以等比和是否达到 n 作为单调判定条件；若均无解则返回 n-1（对应「11」）。
//
// 【图示推演】
// 以 n = 「13」 为例（最终期望 3 进制「111」）：
// len = 63..4 -> k = 2 时最小等比和已大于 13，无解
// len = 3 -> 二分 k：mid = 3 时 calc(3, 3) = 1 + 3 + 9 = 13，命中
// 因从大 len 向下枚举，首次命中的 k = 3 即为最小好进制
//
// 【复杂度分析】
// 时间复杂度 O((log n)^2)，空间复杂度 O(1)。
// ============================================================================
// clang-format on

class Solution {
    public String smallestGoodBase(String n) {
        long num = Long.parseLong(n);
        // 从高位数向低位数枚举，保证首个命中结果即为最小好进制
        for (int len = 63; len >= 2; --len) {
            long radix = getRadix(len, num);
            if (radix != -1) {
                return String.valueOf(radix);
            }
        }
        return String.valueOf(num - 1);
    }

    private long getRadix(int len, long num) {
        long l = 2, r = num - 1;
        // 在 [2, num - 1] 区间内二分寻找首个使等比和不少于 num 的进制
        while (l < r) {
            long mid = l + r >>> 1;
            if (calc(mid, len) >= num)
                r = mid;
            else
                l = mid + 1;
        }
        return calc(r, len) == num ? r : -1;
    }

    private long calc(long radix, int len) {
        long p = 1;
        long sum = 0;
        // 迭代计算 1 + k + ... + k^(len-1)，溢出时返回 Long.MAX_VALUE
        for (int i = 0; i < len; ++i) {
            if (Long.MAX_VALUE - sum < p) {
                return Long.MAX_VALUE;
            }
            sum += p;
            if (Long.MAX_VALUE / p < radix) {
                p = Long.MAX_VALUE;
            } else {
                p *= radix;
            }
        }
        return sum;
    }
}