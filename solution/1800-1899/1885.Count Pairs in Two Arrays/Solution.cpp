// clang-format off
// ============================================================================
// 1885. 统计数对 - 方法一：移项变形 + 排序 + 双指针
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
