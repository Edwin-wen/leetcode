// clang-format off
// ============================================================================
// 3788. 分割的最大得分 - 方法一：前缀和 + 枚举
// 【算法思路】
// 分割下标 i 的得分为 prefixSum(i) - suffixMin(i)，其中 suffixMin(i) 是后缀 nums[i+1..n-1] 的最小值。
// 先从右向左预处理后缀最小值数组 suf，使得 suf[i] = min(nums[i..n-1])。
// 再从左向右枚举合法分割点 i（0 <= i < n - 1），动态累加前缀和 pre，并用 pre - suf[i + 1] 更新最大得分。
// 【图示推演】
// 以 nums = [10, -1, 3, -4, -5] 为例：
// 后缀最小值 suf = [-5, -5, -5, -5, -5]
// i=0: pre=10, score=10-(-5)=15
// i=1: pre=9,  score=9-(-5)=14
// i=2: pre=12, score=12-(-5)=17（最大）
// i=3: pre=8,  score=8-(-5)=13 -> 返回 17
// 【复杂度分析】
// 时间复杂度：O(n)，预处理后缀最小值和枚举分割点各遍历一次数组。
// 空间复杂度：O(n)，用于存储后缀最小值数组 suf。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maximumScore(vector<int>& nums) {
        int n = nums.size();
        vector<long long> suf(n);
        suf[n - 1] = nums[n - 1];
        // 从右向左预处理每个位置的后缀最小值
        for (int i = n - 2; i >= 0; --i) {
            suf[i] = min((long long) nums[i], suf[i + 1]);
        }
        long long ans = LLONG_MIN;
        long long pre = 0;
        for (int i = 0; i < n - 1; ++i) {
            // 动态维护前缀和 pre
            pre += nums[i];
            // 计算当前分割点得分 pre - suf[i+1] 并更新最大值
            ans = max(ans, pre - suf[i + 1]);
        }
        return ans;
    }
};
