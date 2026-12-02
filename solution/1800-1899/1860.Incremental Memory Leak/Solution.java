// clang-format off
// ============================================================================
// 1860. 增长的内存泄露 - 方法一：直接模拟
//
// 【算法思路】
// 1. 从第 i = 1 秒开始循环模拟：只要两个内存条中较大者仍 >= i（即至少有一根内存条够用），就将 i 位内存分配给剩余较多的一根（相等时分配给 memory1）。
// 2. 当两根内存条剩余量均小于 i 时退出循环，此时 i 即为意外退出时刻，返回 [i, memory1, memory2]。
// 3. 因为前 t - 1 秒总消耗为 t(t-1)/2 <= memory1 + memory2，循环次数仅为 O(sqrt(m1 + m2))，直接模拟即可高效通过。
//
// 【图示推演】
// 以 memory1 = 2, memory2 = 2 为例：
//   i=1: memory1 >= memory2 -> memory1 = 2 - 1 = 1 (剩余 1, 2)
//   i=2: memory2 > memory1  -> memory2 = 2 - 2 = 0 (剩余 1, 0)
//   i=3: max(1, 0) < 3，退出循环 -> 返回 [3, 1, 0]
//
// 【复杂度分析】
// - 时间复杂度：O(sqrt(memory1 + memory2))，每秒消耗线性增长，总步数为平方根级别。
// - 空间复杂度：O(1)，仅使用常数级变量。
// ============================================================================
// clang-format on

class Solution {
    public int[] memLeak(int memory1, int memory2) {
        int i = 1;
        // 只要最大剩余内存 >= i，继续第 i 秒分配
        for (; i <= Math.max(memory1, memory2); ++i) {
            // 优先扣除剩余较多者（相等扣 memory1）
            if (memory1 >= memory2) {
                memory1 -= i;
            } else {
                memory2 -= i;
            }
        }
        return new int[] {i, memory1, memory2};
    }
}