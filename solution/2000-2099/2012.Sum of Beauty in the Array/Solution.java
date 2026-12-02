// clang-format off
// ============================================================================
// 2012. 数组美丽值求和 - 方法一：后缀最小值预处理 + 滚动维护前缀最大值
//
// 【算法思路】
// 下标 i 的美丽值为 2 当且仅当 nums[i] 严格大于左侧所有元素（即大于前缀最大值 l）且严格小于右侧所有元素（即小于后缀最小值 right[i + 1]）。
// 先从右往左预处理后缀最小值数组 right，其中 right[i] = min(nums[i..n-1])。
// 再从左往右遍历 i in [1, n - 2]，同时用变量 l 滚动维护前缀最大值：优先判断 l < nums[i] < right[i + 1] 得 2 分，否则判断相邻三项 nums[i - 1] < nums[i] < nums[i + 1] 得 1 分。
//
// 【图示推演】
// 以 nums = [2, 4, 6, 4] 为例：
//   预处理后缀最小 right = [2, 4, 4, 4]
//   i=1(4): l=2, r=right[2]=4 -> 2<4<4 不成立；相邻 2<4<6 成立 -> +1, l=4
//   i=2(6): l=4, r=right[3]=4 -> 不成立；相邻 4<6<4 不成立 -> +0, l=6
//   最终美丽值总和 ans = 1
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组 nums 的长度。
// 空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int sumOfBeauties(int[] nums) {
        int n = nums.length;
        int[] right = new int[n];
        right[n - 1] = nums[n - 1];
        for (int i = n - 2; i > 0; --i) {
            // 预处理后缀最小值数组 right[i] = min(nums[i..n-1])
            right[i] = Math.min(right[i + 1], nums[i]);
        }
        int ans = 0;
        int l = nums[0];
        for (int i = 1; i < n - 1; ++i) {
            int r = right[i + 1];
            // 判断当前元素是否严格介于左侧最大值与右侧最小值之间
            if (l < nums[i] && nums[i] < r) {
                ans += 2;
            // 否则判断是否仅满足局部相邻递增
            } else if (nums[i - 1] < nums[i] && nums[i] < nums[i + 1]) {
                ans += 1;
            }
            l = Math.max(l, nums[i]);
        }
        return ans;
    }
}