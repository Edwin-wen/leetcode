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
public:
    int sumOfBeauties(vector<int>& nums) {
        int n = nums.size();
        vector<int> right(n, nums[n - 1]);
        for (int i = n - 2; i; --i) {
            // 从右往左预处理后缀最小值数组 right
            right[i] = min(right[i + 1], nums[i]);
        }
        int ans = 0;
        for (int i = 1, l = nums[0]; i < n - 1; ++i) {
            int r = right[i + 1];
            // 严格大于前缀最大值且严格小于后缀最小值，美丽值为 2
            if (l < nums[i] && nums[i] < r) {
                ans += 2;
            // 仅满足相邻严格递增，美丽值为 1
            } else if (nums[i - 1] < nums[i] && nums[i] < nums[i + 1]) {
                ans += 1;
            }
            l = max(l, nums[i]);
        }
        return ans;
    }
};