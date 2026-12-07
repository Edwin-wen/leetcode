// clang-format off
// ============================================================================
// 2824. 统计和小于目标的下标对数目 - 方法一：排序 + 二分查找
//
// 【题目描述】
// 给你一个下标从 0 开始长度为 n 的整数数组 nums 和一个整数 target ，请你返回满足 0 <= i < j < n 且 nums[i] + nums[j] < target 的下标对 (i, j) 的数目。
//
// 示例 1：
//
// 输入：nums = [-1,1,2,3,1], target = 2
// 输出：3
// 解释：总共有 3 个下标对满足题目描述：
// - (0, 1) ，0 < 1 且 nums[0] + nums[1] = 0 < target
// - (0, 2) ，0 < 2 且 nums[0] + nums[2] = 1 < target
// - (0, 4) ，0 < 4 且 nums[0] + nums[4] = 0 < target
// 注意 (0, 3) 不计入答案因为 nums[0] + nums[3] 不是严格小于 target 。
//
// 示例 2：
//
// 输入：nums = [-6,2,5,-2,-7,-1,3], target = -2
// 输出：10
// 解释：总共有 10 个下标对满足题目描述：
// - (0, 1) ，0 < 1 且 nums[0] + nums[1] = -4 < target
// - (0, 3) ，0 < 3 且 nums[0] + nums[3] = -8 < target
// - (0, 4) ，0 < 4 且 nums[0] + nums[4] = -13 < target
// - (0, 5) ，0 < 5 且 nums[0] + nums[5] = -7 < target
// - (0, 6) ，0 < 6 且 nums[0] + nums[6] = -3 < target
// - (1, 4) ，1 < 4 且 nums[1] + nums[4] = -5 < target
// - (3, 4) ，3 < 4 且 nums[3] + nums[4] = -9 < target
// - (3, 5) ，3 < 5 且 nums[3] + nums[5] = -3 < target
// - (4, 5) ，4 < 5 且 nums[4] + nums[5] = -8 < target
// - (4, 6) ，4 < 6 且 nums[4] + nums[6] = -4 < target
//
// 提示：
//
// - 1 <= nums.length == n <= 50
//
// - -50 <= nums[i], target <= 50
//
// 【算法思路】
// 两数之和与元素在原数组中的相对顺序无关，因此可以先将数组 nums 升序排序。
// 枚举右端点下标 j，在有序前缀 [0, j) 中使用二分查找（lower_bound）定位第一个大于等于 target - nums[j] 的位置 i。
// 则区间 [0, i) 内的所有下标均满足 nums[k] + nums[j] < target，将 i 累加到答案中。
//
// 【图示推演】
// nums = [-1, 1, 2, 3, 1], target = 2 -> 排序后 [-1, 1, 1, 2, 3]
// j=1(1): 在 [-1] 中找 >= 1 -> i=1 -> ans += 1
// j=2(1): 在 [-1,1] 中找 >= 1 -> i=1 -> ans += 1
// j=3(2): 在 [-1,1,1] 中找 >= 0 -> i=1 -> ans += 1
// j=4(3): 在 [-1,1,1,2] 中找 >= -1 -> i=0 -> ans += 0。总计 3
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(log n)（排序栈空间），其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int countPairs(List<Integer> nums, int target) {
        // 升序排序后，对每个右端点可在有序前缀中二分计数
        Collections.sort(nums);
        int ans = 0;
        for (int j = 0; j < nums.size(); ++j) {
            int x = nums.get(j);
            // 在 [0, j) 中二分查找首个 >= target - x 的位置
            int i = search(nums, target - x, j);
            ans += i;
        }
        return ans;
    }

    private int search(List<Integer> nums, int x, int r) {
        int l = 0;
        while (l < r) {
            int mid = (l + r) >> 1;
            // 收缩右边界寻找左起第一个大于等于 x 的下标
            if (nums.get(mid) >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}