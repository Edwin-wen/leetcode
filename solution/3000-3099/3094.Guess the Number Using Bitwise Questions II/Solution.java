// clang-format off
// ============================================================================
// 3094. 使用按位查询猜测数字 II - 方法一：位运算
//
// 【题目描述】
// 你需要找到一个在 0 和 2^30 - 1 （均包含）之间的数字 n。
//
// 有一个预定义的 API int commonBits(int num) 能帮助你完成任务。但挑战是每次你调用这个函数，n 都会以某种方式改变。但是记住，你需要找到的是 n 的 初始值。
//
// commonBits(int num) 的操作如下：
//
// - 计算 n 和 num 的二进制表示中值相同的二进制位的位的数量 count。
//
// - n = n XOR num
//
// - 返回 count。
//
// 返回数字 n。
//
// 注意：在这个世界中，所有数字都在 0 和 2^30 - 1 之间（均包含），因此在计算公共二进制位时，我们只看那些数字的前 30 个二进制位。
//
// 提示：
//
// - 0 <= n <= 2^30 - 1
//
// - 0 <= num <= 2^30 - 1
//
// - 如果你查询的 num 超出了给定的范围，输出将会是不可靠的。
//
// 【算法思路】
// 1. 每次调用 commonBits(num) 会返回当前 n 与 num 相同二进制位的个数，随后执行 n ^= num。
// 2. 对同一掩码 1 << i 连续调用两次 commonBits(1 << i)：第二次调用会把 n 异或回原值，不破坏后续查询。
// 3. 比较两次返回值 count1 和 count2：第一次查询后仅第 i 位被翻转；若原来第 i 位为 1，翻转后变成 0 会导致与 1 << i 的相同位数减少 1（即 count1 > count2），据此逐位还原 n。
//
// 【图示推演】
// 假设隐藏数字 n 的第 i 位为 1，其余 29 位中有 k 个 0（与 1<<i 的 0 相同）：
// 第 1 次 commonBits(1<<i)：第 i 位同为 1，返回 count1 = k + 1，随后 n 的第 i 位翻为 0
// 第 2 次 commonBits(1<<i)：第 i 位不同，返回 count2 = k，随后 n 的第 i 位翻回 1
// 因为 count1 > count2，确认原 n 的第 i 位为 1，执行 n |= (1 << i)。
//
// 【复杂度分析】
// 时间复杂度：O(log n)，固定探测 32 个二进制位（每位调用两次 API）。
// 空间复杂度：O(1)，仅使用常数个额外变量。
// ============================================================================
// clang-format on

/**
 * Definition of commonBits API (defined in the parent class Problem).
 * int commonBits(int num);
 */

public class Solution extends Problem {
    public int findNumber() {
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            // 对 1 << i 连续调用两次，第二次自动将隐藏数还原
            int count1 = commonBits(1 << i);
            int count2 = commonBits(1 << i);
            // count1 > count2 表明原数第 i 位为 1
            if (count1 > count2) {
                // 将结果 n 的第 i 位置 1
                n |= 1 << i;
            }
        }
        return n;
    }
}