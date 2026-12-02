// clang-format off
// ============================================================================
// 1577. 数的平方等于两数乘积的方法数 - 方法一：哈希表 + 枚举
//
// 【算法思路】
// 1. 分别枚举 nums1 与 nums2 中所有无序下标对 (j, k)（j < k），用哈希表 cnt1、cnt2 统计各两数乘积的出现次数。
// 2. 类型 1 枚举 nums1 中的每个 x，累加 cnt2[x * x]；类型 2 枚举 nums2 中的每个 x，累加 cnt1[x * x]，两者之和即为答案。
//
// 【图示推演】
// nums1 = [7, 4], nums2 = [5, 2, 8, 9]
// cnt1 = {28: 1}
// cnt2 = {10: 1, 40: 1, 45: 1, 16: 1, 18: 1, 72: 1}
// 类型 1: 7^2=49(0) + 4^2=16(1) = 1; 类型 2: 均未命中 = 0 -> 总计 1
//
// 【复杂度分析】
// - 时间复杂度：O(m^2 + n^2)，其中 m、n 分别为两数组长度。
// - 空间复杂度：O(m^2 + n^2)，哈希表存储所有数对的乘积。
// ============================================================================
// clang-format on

class Solution {
public:
    int numTriplets(vector<int>& nums1, vector<int>& nums2) {
        auto cnt1 = count(nums1);
        auto cnt2 = count(nums2);
        // 分别统计类型 2 与类型 1 的合法三元组数并求和
        return cal(cnt1, nums2) + cal(cnt2, nums1);
    }

    unordered_map<long long, int> count(vector<int>& nums) {
        unordered_map<long long, int> cnt;
        for (int i = 0; i < nums.size(); i++) {
            for (int j = i + 1; j < nums.size(); j++) {
                // 统计数组内所有无序下标对的乘积频次（用 long long 防溢出）
                cnt[(long long) nums[i] * nums[j]]++;
            }
        }
        return cnt;
    }

    int cal(unordered_map<long long, int>& cnt, vector<int>& nums) {
        int ans = 0;
        for (int x : nums) {
            // 查询另一数组中乘积等于 x^2 的数对个数
            ans += cnt[(long long) x * x];
        }
        return ans;
    }
};
