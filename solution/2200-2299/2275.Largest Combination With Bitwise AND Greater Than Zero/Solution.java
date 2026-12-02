// clang-format off
// ============================================================================
// 2275. 按位与结果大于零的最长组合 - 方法一：位运算
//
// 【算法思路】
// 若干正整数的按位与结果大于 0，当且仅当它们在至少某一个二进制位上全部为 1。
// 因此，最长合法组合的长度等于所有二进制位上「该位为 1 的元素个数」的最大值。
// 只需确定数组最大值 mx 的二进制位数 m，逐位统计每个数在第 i 位是否为 1 并取最大计数即可。
//
// 【图示推演】
// 以 candidates = [16, 17, 71, 62, 12, 24, 14] 为例：
//   第 4 位 (16): 16, 17, 62, 24 均为 1 -> 计数 4
//   第 3 位 (8):  62, 12, 24, 14 均为 1 -> 计数 4
//   其余各位计数均不超过 4 -> 最终返回 ans = 4
//
// 【复杂度分析】
// 时间复杂度：O(n * log M)，其中 n 为数组长度，M 为数组中的最大值。
// 空间复杂度：O(1)，仅使用常数个额外变量。
// ============================================================================
// clang-format on

class Solution {
    public int largestCombination(int[] candidates) {
        int mx = Arrays.stream(candidates).max().getAsInt();
        // 计算最大值的有效二进制位数 m
        int m = Integer.SIZE - Integer.numberOfLeadingZeros(mx);
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            int cnt = 0;
            for (int x : candidates) {
                // 统计第 i 个二进制位为 1 的元素个数
                cnt += x >> i & 1;
            }
            ans = Math.max(ans, cnt);
        }
        return ans;
    }
}
