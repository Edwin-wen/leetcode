// clang-format off
// ============================================================================
// 1818. 绝对差值和 - 方法一：排序 + 二分查找
//
// 【算法思路】
// 先计算不替换时的绝对差值和 s（对 10^9 + 7 取模），并复制一份 nums1 排序得到有序数组 nums。
// 枚举每个位置 i，原差值为 d1 = |nums1[i] - nums2[i]|；在有序数组 nums 中二分查找大于等于 nums2[i] 的首个位置 j，
// 则 nums[j] 与 nums[j - 1] 中必有最接近 nums2[i] 的元素，记最小新差值为 d2，替换收益为 d1 - d2。
// 记录所有位置中的最大收益 mx，最终答案为 (s - mx + mod) % mod。
//
// 【图示推演】
// 示例: nums1 = [1, 7, 5], nums2 = [2, 3, 5]
//   排序 nums = [1, 5, 7], 原差值和 s = |1-2| + |7-3| + |5-5| = 5
//   i=1 (nums2[1]=3): 二分得相邻候选 1 和 5, d2 = 2, 收益 d1-d2 = 4-2 = 2
//   最大收益 mx = 2 -> 返回 5 - 2 = 3。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与 n 次二分查找均为 O(n log n)。
// 空间复杂度：O(n)，存储排序后的副本数组 nums。
// ============================================================================
// clang-format on

class Solution {
public:
    int minAbsoluteSumDiff(vector<int>& nums1, vector<int>& nums2) {
        const int mod = 1e9 + 7;
        vector<int> nums(nums1);
        sort(nums.begin(), nums.end());
        int s = 0, n = nums.size();
        for (int i = 0; i < n; ++i) {
            // 计算不替换时的原始绝对差值和
            s = (s + abs(nums1[i] - nums2[i])) % mod;
        }
        int mx = 0;
        for (int i = 0; i < n; ++i) {
            int d1 = abs(nums1[i] - nums2[i]);
            int d2 = 1 << 30;
            // 在有序副本中二分查找最接近 nums2[i] 的候选元素位置
            int j = lower_bound(nums.begin(), nums.end(), nums2[i]) - nums.begin();
            if (j < n) {
                d2 = min(d2, abs(nums[j] - nums2[i]));
            }
            if (j) {
                d2 = min(d2, abs(nums[j - 1] - nums2[i]));
            }
            // 更新单次替换能减少的最大差值收益 mx
            mx = max(mx, d1 - d2);
        }
        return (s - mx + mod) % mod;
    }
};