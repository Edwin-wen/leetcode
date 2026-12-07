// clang-format off
// ============================================================================
// 3064. 使用按位查询猜测数字 I - 方法一：枚举
//
// 【算法思路】
// API commonSetBits(num) 返回 n & num 中二进制 1 的个数。
// 当传入仅第 i 位为 1 的数 (1 << i) 时，返回值大于 0 当且仅当目标数字 n 的第 i 位为 1。
// 由于 1 <= n <= 2^30 - 1，逐位枚举 i = 0..31，若 commonSetBits(1 << i) > 0，
// 则通过按位或 n |= (1 << i) 将该位还原到答案中。
//
// 【图示推演】
// 以 n = 5 (二进制 101) 为例：
//   i = 0: commonSetBits(001) = 1 -> n |= 1 (n = 1)
//   i = 1: commonSetBits(010) = 0 -> 不变
//   i = 2: commonSetBits(100) = 1 -> n |= 4 (n = 5)
//   i >= 3: 均返回 0 -> 最终还原 n = 5。
//
// 【复杂度分析】
// 时间复杂度：O(log n)，最多调用 32 次 API（常数级）。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================
// clang-format on

/**
 * Definition of commonSetBits API (defined in the parent class Problem).
 * int commonSetBits(int num);
 */

public class Solution extends Problem {
    public int findNumber() {
        int n = 0;
        // 逐位探测目标数字 n 的二进制表示
        for (int i = 0; i < 32; ++i) {
            // 查询第 i 位是否为 1
            if (commonSetBits(1 << i) > 0) {
                // 若第 i 位为 1，则将其按位或到结果 n 中
                n |= 1 << i;
            }
        }
        return n;
    }
}