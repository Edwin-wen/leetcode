// clang-format off
// ============================================================================
// 2036. 最大交替子数组和 - 方法一：动态规划（状态滚动）
//
// 【算法思路】
// 以子数组右端点分类维护两个状态：f 表示以 +nums[i]（正号项）结尾的最大交替子数组和，g 表示以 -nums[i]（负号项）结尾的最大交替子数组和。
// 遍历到 x = nums[i] 时：正号项既可接在前一位置的负号项 g 之后，也可单独作为新子数组起点，故 new_f = max(g, 0) + x；负号项只能接在前一位置的正号项 f 之后，故 new_g = f - x。
// 每步用 max(ans, f, g) 更新全局最大值，空间复杂度仅 O(1)。
//
// 【图示推演】
// 以 nums = [3, -1, 1, 2] 为例，初始 f = g = ans = -∞：
//   x=3:  f=3,       g=-∞  -> ans=3
//   x=-1: f=0+(-1),  g=3-(-1)=4 -> ans=4
//   x=1:  f=4+1=5,   g=-1-1=-2  -> ans=5
//   x=2:  f=0+2=2,   g=5-2=3    -> ans=5  ==> 返回 5
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组 nums 的长度。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maximumAlternatingSubarraySum(vector<int>& nums) {
        using ll = long long;
        const ll inf = 1LL << 60;
        ll ans = -inf, f = -inf, g = -inf;
        for (int x : nums) {
            // 以 +x 结尾可接在旧 g 后或另起新段，以 -x 结尾只能接在旧 f 后
            ll ff = max(g, 0LL) + x;
            g = f - x;
            f = ff;
            // 滚动更新全局最大交替子数组和
            ans = max({ans, f, g});
        }
        return ans;
    }
};