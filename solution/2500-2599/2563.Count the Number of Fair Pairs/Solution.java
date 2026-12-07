// clang-format off
// ============================================================================
// 2563. 统计公平数对的数目 - 方法一：排序 + 二分查找
//
// 【题目描述】
// 给你一个下标从 0 开始、长度为 n 的整数数组 nums ，和两个整数 lower 和 upper ，返回 公平数对的数目 。
//
// 如果 (i, j) 数对满足以下情况，则认为它是一个 公平数对 ：
//
// - 0 <= i < j < n，且
//
// - lower <= nums[i] + nums[j] <= upper
//
// 示例 1：
//
// 输入：nums = [0,1,7,4,4,5], lower = 3, upper = 6
// 输出：6
// 解释：共计 6 个公平数对：(0,3)、(0,4)、(0,5)、(1,3)、(1,4) 和 (1,5) 。
//
// 示例 2：
//
// 输入：nums = [1,7,9,2,5], lower = 11, upper = 11
// 输出：1
// 解释：只有单个公平数对：(2,3) 。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - nums.length == n
//
// - -10^9 <= nums[i] <= 10^9
//
// - -10^9 <= lower <= upper <= 10^9
//
// 【算法思路】
// 数对 (i, j) 的和 nums[i] + nums[j] 与元素原始位置无关，只要求选出两个不同下标组成无序对，
// 因此可以先将 nums 升序排序而不改变公平数对总数。
// 枚举较小下标 i（对应值 x = nums[i]），在右侧区间 [i+1, n-1] 中寻找满足
// lower - x <= nums[j] <= upper - x 的元素个数：通过两次 lower_bound 二分查找
// 分别定位第一个 >= lower - x 的下标 j 与第一个 >= upper - x + 1 的下标 k，累加 k - j。
//
// 【图示推演】
// 以 nums = [0, 1, 7, 4, 4, 5], lower = 3, upper = 6 为例：
//   排序后 nums = [0, 1, 4, 4, 5, 7]
//   i=0 (x=0): 右侧找 [3, 6] -> [4, 4, 5] 共 3 个
//   i=1 (x=1): 右侧找 [2, 5] -> [4, 4, 5] 共 3 个
//   i>=2: 最小两数和 4+4=8 > 6 -> 0 个，总计 3 + 3 = 6。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组长度，排序 O(n log n)，每个元素两次二分 O(log n)。
// 空间复杂度：O(log n)，排序所需的递归栈空间。
// ============================================================================
// clang-format on

class Solution {
    public long countFairPairs(int[] nums, int lower, int upper) {
        // 升序排序便于对另一元素进行二分范围统计
        Arrays.sort(nums);
        long ans = 0;
        int n = nums.length;
        for (int i = 0; i < n; ++i) {
            // 分别二分查找 >= lower - nums[i] 与 >= upper - nums[i] + 1 的边界
            int j = search(nums, lower - nums[i], i + 1);
            int k = search(nums, upper - nums[i] + 1, i + 1);
            ans += k - j;
        }
        return ans;
    }

    private int search(int[] nums, int x, int left) {
        int right = nums.length;
        // 在 [left, n) 范围内手写 lower_bound 二分查找
        while (left < right) {
            int mid = (left + right) >> 1;
            if (nums[mid] >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}