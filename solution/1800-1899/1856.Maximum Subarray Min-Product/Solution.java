// clang-format off
// ============================================================================
// 1856. 子数组最小乘积的最大值 - 方法一：单调栈 + 前缀和
//
// 【算法思路】
// 1. 数组元素均为正整数，因此以 nums[i] 作为最小值的子数组越长，其和越大、最小乘积越大。
// 2. 使用单调递增栈分别求出每个位置 i 左侧第一个严格小于 nums[i] 的下标 left[i]，以及右侧第一个小于等于 nums[i] 的下标 right[i]，则最大有效区间为 (left[i], right[i])。
// 3. 预处理前缀和数组 s，O(1) 计算每个区间的和 s[right[i]] - s[left[i] + 1]，枚举每个位置取 nums[i] * 区间和的最大值，最后对 10^9 + 7 取模。
//
// 【图示推演】
// 以 nums = [1, 2, 3, 2] 为例（前缀和 s = [0, 1, 3, 6, 8]）：
//   单调栈求边界：left = [-1, 0, 1, 0], right = [4, 3, 3, 4]
//   i=0(1): 1 * (s[4]-s[0]) = 1 * 8 = 8
//   i=1(2): 2 * (s[3]-s[1]) = 2 * 5 = 10
//   i=2(3): 3 * (s[3]-s[2]) = 3 * 3 = 9
//   i=3(2): 2 * (s[4]-s[1]) = 2 * 7 = 14 -> 最大值 14
//
// 【复杂度分析】
// - 时间复杂度：O(n)，两次单调栈遍历、前缀和与枚举答案均为线性。
// - 空间复杂度：O(n)，存储 left、right、前缀和数组与单调栈。
// ============================================================================
// clang-format on

class Solution {
    public int maxSumMinProduct(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, n);
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            // 单调栈求左侧第一个严格小于 nums[i] 的位置
            while (!stk.isEmpty() && nums[stk.peek()] >= nums[i]) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                left[i] = stk.peek();
            }
            stk.push(i);
        }
        stk.clear();
        for (int i = n - 1; i >= 0; --i) {
            // 单调栈求右侧第一个小于等于 nums[i] 的位置
            while (!stk.isEmpty() && nums[stk.peek()] > nums[i]) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                right[i] = stk.peek();
            }
            stk.push(i);
        }
        long[] s = new long[n + 1];
        for (int i = 0; i < n; ++i) {
            // 预处理前缀和数组
            s[i + 1] = s[i] + nums[i];
        }
        long ans = 0;
        for (int i = 0; i < n; ++i) {
            // 枚举每个元素作为最小值的最大乘积
            ans = Math.max(ans, nums[i] * (s[right[i]] - s[left[i] + 1]));
        }
        final int mod = (int) 1e9 + 7;
        return (int) (ans % mod);
    }
}