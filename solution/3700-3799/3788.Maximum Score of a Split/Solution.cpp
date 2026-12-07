// clang-format off
// ============================================================================
// 3788. 分割的最大得分 - 方法一：前缀和 + 枚举
// 【题目描述】
// 给你一个长度为 n 的整数数组 nums。
//
// 请你选出一个下标 i 以分割数组，该下标满足 0 <= i < n - 1。
//
// 对于选择的分割下标 i：
//
// - 令 prefixSum(i) 表示数组前缀的和，即 nums[0] + nums[1] + ... + nums[i]。
//
// - 令 suffixMin(i) 表示数组后缀的最小值，即 nums[i + 1], nums[i + 2], ..., nums[n - 1] 中的最小值。
//
// 在下标 i 的 分割得分 定义为：
//
// score(i) = prefixSum(i) - suffixMin(i)
//
// 返回所有有效分割下标中 最大 的分割得分。
//
// 示例 1：
//
// 输入： nums = [10,-1,3,-4,-5]
//
// 输出： 17
//
// 解释：
//
// 最优的分割下标是 i = 2，score(2) = prefixSum(2) - suffixMin(2) = (10 + (-1) + 3) - (-5) = 17。
//
// 示例 2：
//
// 输入： nums = [-7,-5,3]
//
// 输出： -2
//
// 解释：
//
// 最优的分割下标是 i = 0，score(0) = prefixSum(0) - suffixMin(0) = (-7) - (-5) = -2。
//
// 示例 3：
//
// 输入： nums = [1,1]
//
// 输出： 0
//
// 解释：
//
// 唯一有效分割下标是 i = 0，score(0) = prefixSum(0) - suffixMin(0) = 1 - 1 = 0。
//
// 提示：
//
// - 2 <= nums.length <= 10^5
//
// - -10^9 <= nums[i] <= 10^9
//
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
