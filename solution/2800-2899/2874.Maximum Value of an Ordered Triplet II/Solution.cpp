// clang-format off
// ============================================================================
// 2874. 有序三元组中的最大值 II - 方法一：维护前缀最大值和最大差值
//
// 【算法思路】
// 与 2873 题公式相同但数据规模扩大到 n <= 10^5，必须使用线性时间算法。
// 枚举每个元素 x 作为 nums[k]，同时维护前缀最大值 mx 和最大差值 mxDiff = max(nums[i] - nums[j])。
// 严格按「先更新 ans -> 再更新 mxDiff -> 最后更新 mx」的顺序递推，保证 i < j < k。
//
// 【图示推演】
// 示例：nums = [1, 10, 3, 4, 19]
// x=1:  ans=0, mxDiff=0, mx=1
// x=10: ans=0, mxDiff=0, mx=10
// x=3:  ans=0, mxDiff=max(0,10-3)=7, mx=10
// x=4:  ans=max(0,7*4)=28, mxDiff=7, mx=10
// x=19: ans=max(28,7*19)=133 => 返回 133
//
// 【复杂度分析】
// - 时间复杂度：O(n)，单次遍历数组。
// - 空间复杂度：O(1)，仅维护常数个状态变量。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maximumTripletValue(vector<int>& nums) {
        long long ans = 0, mxDiff = 0;
        int mx = 0;
        for (int x : nums) {
            // 以 x 作为 nums[k]，结合此前最大差值更新答案
            ans = max(ans, mxDiff * x);
            // 以 x 作为 nums[j]，更新前缀最大差值 mx - x
            mxDiff = max(mxDiff, 1LL * mx - x);
            mx = max(mx, x);
        }
        return ans;
    }
};
