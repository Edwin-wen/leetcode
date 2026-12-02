// clang-format off
// ============================================================================
// 915. 分割数组 - 方法一：前缀最大值 + 后缀最小值
//
// 【算法思路】
// 1. 要使左子数组 left = nums[0..i-1] 中每个元素 <= 右子数组 right = nums[i..n-1] 中每个元素，等价于 max(left) <= min(right)。
// 2. 先从右向左预处理后缀最小值数组 mi，其中 mi[i] = min(nums[i..n-1])。
// 3. 再从左向右遍历并维护前缀最大值 mx，首次满足 mx <= mi[i] 时的长度 i 即为最短合法左数组长度。
//
// 【图示推演】
// 以 nums = [5, 0, 3, 8, 6] 为例：
//   后缀最小 mi = [0, 0, 3, 6, 6, inf]
//   i=1: mx=5 > mi[1]=0 (不满足)
//   i=2: mx=5 > mi[2]=3 (不满足)
//   i=3: mx=5 <= mi[3]=6 (满足) -> 返回 3。
//
// 【复杂度分析】
// - 时间复杂度：O(n)，左右各扫描数组一次。
// - 空间复杂度：O(n)，用于存储后缀最小值数组 mi。
// ============================================================================
// clang-format on

class Solution {
    public int partitionDisjoint(int[] nums) {
        int n = nums.length;
        int[] mi = new int[n + 1];
        mi[n] = nums[n - 1];
        for (int i = n - 1; i >= 0; --i) {
            // 从右向左预处理后缀最小值 mi[i] = min(nums[i..n-1])
            mi[i] = Math.min(nums[i], mi[i + 1]);
        }
        int mx = 0;
        for (int i = 1;; ++i) {
            int v = nums[i - 1];
            // 维护前缀 nums[0..i-1] 的最大值 mx
            mx = Math.max(mx, v);
            // 首次满足前缀最大值 <= 后缀最小值，返回最短左段长度 i
            if (mx <= mi[i]) {
                return i;
            }
        }
    }
}