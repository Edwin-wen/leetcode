// clang-format off
// ============================================================================
// 1891. 割绳子 - 方法一：二分答案
//
// 【算法思路】
// 若能切出至少 k 段长度为 x 的绳子，则一定也能切出至少 k 段长度小于 x 的绳子，满足单调性，因此可以在值域 [0, max(ribbons)] 上二分查找最大可行长度。
// 每次取上中位值 mid = (left + right + 1) / 2，统计所有绳子能切出的总段数 cnt = sum(ribbon / mid)：若 cnt >= k 说明 mid 可行，令 left = mid；否则令 right = mid - 1。
//
// 【图示推演】
// 示例: ribbons = [9, 7, 5], k = 3, 初始 [left=0, right=9]
// mid=5: cnt = 9/5 + 7/5 + 5/5 = 1+1+1 = 3 >= 3 -> left=5, [5, 9]
// mid=7: cnt = 9/7 + 7/7 + 5/7 = 1+1+0 = 2 < 3  -> right=6, [5, 6]
// mid=6: cnt = 9/6 + 7/6 + 5/6 = 1+1+0 = 2 < 3  -> right=5, 结束返回 5
//
// 【复杂度分析】
// - 时间复杂度：O(n log M)，其中 n 为绳子数量，M 为最长绳子长度。
// - 空间复杂度：O(1)，仅使用常量辅助变量。
// ============================================================================
// clang-format on

class Solution {
    public int maxLength(int[] ribbons, int k) {
        int left = 0, right = 0;
        for (int x : ribbons) {
            right = Math.max(right, x);
        }
        while (left < right) {
            // 无符号右移取上中位数，防止溢出及死循环
            int mid = (left + right + 1) >>> 1;
            int cnt = 0;
            for (int x : ribbons) {
                // 累加每条绳子切出长度为 mid 的段数
                cnt += x / mid;
            }
            // 若段数达到 k，提升下界 left = mid
            if (cnt >= k) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }
}