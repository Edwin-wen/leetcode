// clang-format off
// ============================================================================
// 1191. K 次串联后最大子数组之和 - 方法一：前缀和 + 分类讨论
// 【题目描述】
// 给定一个整数数组 arr 和一个整数 k ，通过重复 k 次来修改数组。
//
// 例如，如果 arr = [1, 2] ， k = 3 ，那么修改后的数组将是 [1, 2, 1, 2, 1, 2] 。
//
// 返回修改后的数组中的最大的子数组之和。注意，子数组长度可以是 0，在这种情况下它的总和也是 0。
//
// 由于 结果可能会很大，需要返回结果对 10^9 + 7 取 模。
//
// 示例 1：
//
// 输入：arr = [1,2], k = 3
// 输出：9
//
// 示例 2：
//
// 输入：arr = [1,-2,1], k = 5
// 输出：2
//
// 示例 3：
//
// 输入：arr = [-1,-2], k = 7
// 输出：0
//
// 提示：
//
// - 1 <= arr.length <= 10^5
//
// - 1 <= k <= 10^5
//
// - -10^4 <= arr[i] <= 10^4
//
// 【算法思路】
// 1. 遍历单份数组 arr，同步维护总和 s、最大前缀和 mxPre、最小前缀和 miPre 以及单份内的最大子数组和 mxSub = max(s - miPre)。
// 2. 若 k == 1，直接返回 mxSub；若 k >= 2，横跨两份的最大子数组和为 mxSuf + mxPre（其中最大后缀和 mxSuf = s - miPre）；若总和 s > 0，还可在中间夹入 (k - 2) 个整段，取最大值后对 10^9 + 7 取模。
// 【图示推演】
// arr = [1, -2, 1], k = 5
// 单份扫描: s = 0, mxPre = 1, miPre = -1, mxSub = 1
// 最大后缀: mxSuf = s - miPre = 0 - (-1) = 1
// k >= 2 跨两段: mxSuf + mxPre = 1 + 1 = 2; s = 0 不加中间段 -> 答案 2
// 【复杂度分析】
// 时间复杂度：O(n)，仅遍历一次 arr；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int kConcatenationMaxSum(int[] arr, int k) {
        long s = 0, mxPre = 0, miPre = 0, mxSub = 0;
        for (int x : arr) {
            s += x;
            mxPre = Math.max(mxPre, s);
            miPre = Math.min(miPre, s);
            // 当前前缀和减去最小前缀和，更新单份最大子数组和
            mxSub = Math.max(mxSub, s - miPre);
        }
        long ans = mxSub;
        final int mod = (int) 1e9 + 7;
        if (k == 1) {
            return (int) (ans % mod);
        }
        // 计算单份数组的最大后缀和 mxSuf
        long mxSuf = s - miPre;
        ans = Math.max(ans, mxPre + mxSuf);
        if (s > 0) {
            // 若整段和 s > 0，中间可加入 k - 2 个整段
            ans = Math.max(ans, (k - 2) * s + mxPre + mxSuf);
        }
        return (int) (ans % mod);
    }
}