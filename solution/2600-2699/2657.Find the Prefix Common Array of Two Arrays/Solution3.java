// clang-format off
// ============================================================================
// 2657. 找到两个数组的前缀公共数组 - 方法三：位运算（空间优化）
// 【算法思路】
// 由于 n <= 50，可以用两个 64 位整数 x 和 y 作为位集，分别用第 v 位表示数字 v 是否在 A[0..i] 或 B[0..i] 中出现过。
// 每步执行 x |= 1 << A[i] 和 y |= 1 << B[i]，则按位与 x & y 中二进制 1 的个数（popcount）即为当前前缀的公共元素个数。
// 【图示推演】
// A = [1, 3, 2, 4], B = [3, 1, 2, 4]：
//   i=0: x=0b0010, y=0b1000 -> popcount(x & y) = 0
//   i=1: x=0b1010, y=0b1010 -> popcount(x & y) = 2
//   i=2: x=0b1110, y=0b1110 -> popcount(x & y) = 3
// 【复杂度分析】
// 时间复杂度：O(n)。
// 空间复杂度：O(1)（不计返回数组）。
// ============================================================================
// clang-format on

class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int n = A.length;
        int[] ans = new int[n];
        long x = 0, y = 0;
        for (int i = 0; i < n; i++) {
            // 用 64 位 long 位掩码记录两前缀元素集合
            x |= 1L << A[i];
            y |= 1L << B[i];
            // Long.bitCount(x & y) 直接求公共元素个数
            ans[i] = Long.bitCount(x & y);
        }
        return ans;
    }
}