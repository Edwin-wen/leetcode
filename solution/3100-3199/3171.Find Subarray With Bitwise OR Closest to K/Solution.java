// clang-format off
// ============================================================================
// 3171. 找到按位或最接近 K 的子数组 - 方法一：双指针 + 位运算
//
// 【算法思路】
// 子数组按位或值随区间扩大单调不减，利用滑动窗口（双指针）维护当前窗口 [i, j] 的按位或值 s。
// 使用数组 cnt[h] 统计窗口内第 h 个二进制位为 1 的元素个数：右端点 j 移入时更新 s 与 cnt，并尝试更新最小差值 |s - k|。
// 当 s > k 且 i < j 时不断右移左端点 i，扣减对应二进制位计数，某位计数归零则通过异或清除 s 的该位，并在每次收缩后更新答案。
//
// 【图示推演】
// 以 nums = [1, 2, 4, 5], k = 3 为例：
//   j=0 (1): 窗口 [0..0], s=1, |1-3|=2 -> ans=2
//   j=1 (2): 窗口 [0..1], s=1|2=3, |3-3|=0 -> ans=0
//   j=2 (4): 窗口 [0..2], s=7 > 3 -> 收缩 i=0(s=6), i=1(s=4)
//   j=3 (5): 窗口 [2..3], s=5 > 3 -> 收缩 i=2(s=5)
//   最终最小绝对差为 0
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，空间复杂度：O(log M)，其中 n 为数组长度，M 为数组最大值。
// ============================================================================
// clang-format on

class Solution {
    public int minimumDifference(int[] nums, int k) {
        int mx = 0;
        for (int x : nums) {
            mx = Math.max(mx, x);
        }
        // 计算数组最大值的有效二进制位数
        int m = 32 - Integer.numberOfLeadingZeros(mx);
        int[] cnt = new int[m];
        int n = nums.length;
        int ans = Integer.MAX_VALUE;
        for (int i = 0, j = 0, s = 0; j < n; ++j) {
            // 右端点纳入窗口，更新按位或值与当前最优差值
            s |= nums[j];
            ans = Math.min(ans, Math.abs(s - k));
            for (int h = 0; h < m; ++h) {
                if ((nums[j] >> h & 1) == 1) {
                    ++cnt[h];
                }
            }
            while (i < j && s > k) {
                for (int h = 0; h < m; ++h) {
                    // 左端点移出窗口，某位计数归零时用异或清除 s 中该位
                    if ((nums[i] >> h & 1) == 1 && --cnt[h] == 0) {
                        s ^= 1 << h;
                    }
                }
                ++i;
                // 窗口收缩后再次尝试更新最小绝对差
                ans = Math.min(ans, Math.abs(s - k));
            }
        }
        return ans;
    }
}