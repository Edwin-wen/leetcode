// clang-format off
// ============================================================================
// 1577. 数的平方等于两数乘积的方法数 - 方法一：哈希表 + 枚举
//
// 【题目描述】
// 给你两个整数数组 nums1 和 nums2 ，请你返回根据以下规则形成的三元组的数目（类型 1 和类型 2 ）：
//
// - 类型 1：三元组 (i, j, k) ，如果 nums1[i]^2 == nums2[j] * nums2[k] 其中 0 <= i < nums1.length 且 0 <= j < k < nums2.length
//
// - 类型 2：三元组 (i, j, k) ，如果 nums2[i]^2 == nums1[j] * nums1[k] 其中 0 <= i < nums2.length 且 0 <= j < k < nums1.length
//
// 示例 1：
//
// 输入：nums1 = [7,4], nums2 = [5,2,8,9]
// 输出：1
// 解释：类型 1：(1,1,2), nums1[1]^2 = nums2[1] * nums2[2] (4^2 = 2 * 8)
//
// 示例 2：
//
// 输入：nums1 = [1,1], nums2 = [1,1,1]
// 输出：9
// 解释：所有三元组都符合题目要求，因为 1^2 = 1 * 1
// 类型 1：(0,0,1), (0,0,2), (0,1,2), (1,0,1), (1,0,2), (1,1,2), nums1[i]^2 = nums2[j] * nums2[k]
// 类型 2：(0,0,1), (1,0,1), (2,0,1), nums2[i]^2 = nums1[j] * nums1[k]
//
// 示例 3：
//
// 输入：nums1 = [7,7,8,3], nums2 = [1,2,9,7]
// 输出：2
// 解释：有两个符合题目要求的三元组
// 类型 1：(3,0,2), nums1[3]^2 = nums2[0] * nums2[2]
// 类型 2：(3,0,1), nums2[3]^2 = nums1[0] * nums1[1]
//
// 示例 4：
//
// 输入：nums1 = [4,7,9,11,23], nums2 = [3,5,1024,12,18]
// 输出：0
// 解释：不存在符合题目要求的三元组
//
// 提示：
//
// - 1 <= nums1.length, nums2.length <= 1000
//
// - 1 <= nums1[i], nums2[i] <= 10^5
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
    public int numTriplets(int[] nums1, int[] nums2) {
        var cnt1 = count(nums1);
        var cnt2 = count(nums2);
        // 分别统计类型 2 与类型 1 的合法三元组数并求和
        return cal(cnt1, nums2) + cal(cnt2, nums1);
    }

    private Map<Long, Integer> count(int[] nums) {
        Map<Long, Integer> cnt = new HashMap<>();
        int n = nums.length;
        for (int j = 0; j < n; ++j) {
            for (int k = j + 1; k < n; ++k) {
                // 统计数组内所有无序下标对的乘积频次（用 long 防溢出）
                long x = (long) nums[j] * nums[k];
                cnt.merge(x, 1, Integer::sum);
            }
        }
        return cnt;
    }

    private int cal(Map<Long, Integer> cnt, int[] nums) {
        int ans = 0;
        for (int x : nums) {
            long y = (long) x * x;
            // 查询另一数组中乘积等于 x^2 的数对个数
            ans += cnt.getOrDefault(y, 0);
        }
        return ans;
    }
}
