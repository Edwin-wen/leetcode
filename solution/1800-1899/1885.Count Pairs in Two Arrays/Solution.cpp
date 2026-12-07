// clang-format off
// ============================================================================
// 1885. 统计数对 - 方法一：移项变形 + 排序 + 双指针
//
// 【题目描述】
// 给你两个长度为 n 的整数数组 nums1 和 nums2 ，找出所有满足 i < j 且 nums1[i] + nums1[j] > nums2[i] + nums2[j] 的数对 (i, j) 。
//
// 返回满足条件数对的 个数 。
//
// 示例 1：
//
// 输入：nums1 = [2,1,2,1], nums2 = [1,2,1,2]
// 输出：1
// 解释：满足条件的数对有 1 个：(0, 2) ，因为 nums1[0] + nums1[2] = 2 + 2 > nums2[0] + nums2[2] = 1 + 1
//
// 示例 2：
//
// 输入：nums1 = [1,10,6,2], nums2 = [1,4,1,5]
// 输出：5
// 解释：以下数对满足条件：
// - (0, 1) 因为 nums1[0] + nums1[1] = 1 + 10 > nums2[0] + nums2[1] = 1 + 4
// - (0, 2) 因为 nums1[0] + nums1[2] = 1 + 6 > nums2[0] + nums2[2] = 1 + 1
// - (1, 2) 因为 nums1[1] + nums1[2] = 10 + 6 > nums2[1] + nums2[2] = 4 + 1
// - (1, 3) 因为 nums1[1] + nums1[3] = 10 + 2 > nums2[1] + nums2[3] = 4 + 5
// - (2, 3) 因为 nums1[2] + nums1[3] = 6 + 2 > nums2[2] + nums2[3] = 1 + 5
//
// 提示：
//
// - n == nums1.length == nums2.length
//
// - 1 <= n <= 10^5
//
// - 1 <= nums1[i], nums2[i] <= 10^5
//
// 【算法思路】
// 将条件 nums1[i] + nums1[j] > nums2[i] + nums2[j] 移项变形为 (nums1[i] - nums2[i]) + (nums1[j] - nums2[j]) > 0。令差值数组 nums[i] = nums1[i] - nums2[i]，问题转化为统计满足 nums[i] + nums[j] > 0 的无序对数量。
// 由于加法满足交换律，排序不改变合法对数。将 nums 升序排序后使用相向双指针 l、r：固定 r 时将 l 右移至首个满足 nums[l] + nums[r] > 0 的位置，则区间 [l, r-1] 中所有下标均能与 r 构成合法数对，累加 r - l 后左移 r。
//
// 【图示推演】
// 示例: nums1 = [1, 10, 6, 2], nums2 = [1, 4, 1, 5]
// 差值 nums = [0, 6, 5, -3] -> 升序排序: [-3, 0, 5, 6]
// r=3(6): l=0(-3) -> -3+6=3>0, ans += 3-0 = 3
// r=2(5): l=0(-3) -> -3+5=2>0, ans += 2-0 = 5
// r=1(0): l=0(-3) -> -3+0<=0, l 移至 1, l==r 结束 -> 返回 5
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，排序耗时 O(n log n)，双指针扫描耗时 O(n)。
// - 空间复杂度：O(n)，用于存储差值数组 nums。
// ============================================================================
// clang-format on

class Solution {
public:
    long long countPairs(vector<int>& nums1, vector<int>& nums2) {
        int n = nums1.size();
        vector<int> nums(n);
        for (int i = 0; i < n; ++i) {
            // 构造差值数组 nums[i] = nums1[i] - nums2[i]
            nums[i] = nums1[i] - nums2[i];
        }
        ranges::sort(nums);
        int l = 0, r = n - 1;
        long long ans = 0;
        while (l < r) {
            // 右移左指针直到 nums[l] + nums[r] > 0
            while (l < r && nums[l] + nums[r] <= 0) {
                ++l;
            }
            // 区间 [l, r-1] 内所有元素与 r 配对均合法，累加 r - l
            ans += r - l;
            --r;
        }
        return ans;
    }
};
