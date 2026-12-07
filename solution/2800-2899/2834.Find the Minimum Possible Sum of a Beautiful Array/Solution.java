// clang-format off
// ============================================================================
// 2834. 找出美丽数组的最小和 - 方法一：贪心 + 数学
//
// 【算法思路】
// 为使数组总和最小，从 1 开始贪心选取正整数。记 m = floor(target / 2)，
// 区间 [1, m] 中的任意两数之和均小于 target，全部可选；同时它们会禁用 [target - m, target - 1]。
// 若 n <= m，直接选 [1, n]；否则选 [1, m] 共 m 个数，再从 target 开始选 n - m 个连续整数，用等差数列公式 O(1) 求和并取模。
//
// 【图示推演】
// 以 n = 3, target = 3 为例：
//   m = floor(3 / 2) = 1 < n = 3
//   第一段：选 [1]，和 a = (1 + 1) * 1 / 2 = 1
//   第二段：从 target=3 起选 n-m=2 个数 [3, 4]，和 b = (3 + 4) * 2 / 2 = 7
//   总和 = (1 + 7) % (10^9 + 7) = 8
//
// 【复杂度分析】
// 时间复杂度：O(1)，直接通过等差数列公式计算。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int minimumPossibleSum(int n, int target) {
        final int mod = (int) 1e9 + 7;
        int m = target / 2;
        // n <= m 时直接取 1..n 的等差数列和
        if (n <= m) {
            return (int) ((1L + n) * n / 2 % mod);
        }
        long a = (1L + m) * m / 2 % mod;
        // 第二段从 target 起取 n - m 个连续整数求和
        long b = ((1L * target + target + n - m - 1) * (n - m) / 2) % mod;
        return (int) ((a + b) % mod);
    }
}