// clang-format off
// ============================================================================
// 53. 最大子数组和 - 方法二：分治
//
// 【题目描述】
// 给你一个整数数组 nums ，请你找出一个具有最大和的连续子数组（子数组最少包含一个元素），返回其最大和。
//
// 子数组 是数组中的一个连续部分。
//
// 示例 1：
//
// 输入：nums = [-2,1,-3,4,-1,2,1,-5,4]
// 输出：6
// 解释：连续子数组 [4,-1,2,1] 的和最大，为 6 。
//
// 示例 2：
//
// 输入：nums = [1]
// 输出：1
//
// 示例 3：
//
// 输入：nums = [5,4,-1,7,8]
// 输出：23
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - -10^4 <= nums[i] <= 10^4
//
// 进阶：如果你已经实现复杂度为 O(n) 的解法，尝试使用更为精妙的 分治法 求解。
//
// 【算法思路】
// 将区间 [left, right] 从中点 mid 切分为左半段 [left, mid] 和右半段 [mid + 1, right]。
// 区间内的最大子数组和必为以下三者之最大：完全落在左半段的最大和、完全落在右半段的最大和、以及跨越中点 mid 的最大和。
// 跨越中点的最大子数组由「以 mid 结尾向左延伸的最大后缀和」与「以 mid + 1 开头向右延伸的最大前缀和」相加得到。
//
// 【图示推演】
// 以 nums = [-2, 1, -3, 4, -1, 2, 1]（mid = 3，值 4）为例：
// 左半段 [-2, 1, -3, 4] 最大和 = 4；右半段 [-1, 2, 1] 最大和 = 3
// 跨越 mid=3 计算：向左从 4 起累积最大和 lmx = 4；向右从 -1 起累积最大和 rmx = -1 + 2 + 1 = 2
// 跨中点最大和 = lmx + rmx = 4 + 2 = 6 -> 取 max(4, 3, 6) = 6
//
// 【复杂度分析】
// 时间复杂度 O(n log n)：递归树深度为 log n，每层合并需线性扫描跨越中点部分耗时 O(n)。
// 空间复杂度 O(log n)：分治递归调用栈的深度为 O(log n)。
// ============================================================================
// clang-format on

class Solution {
    public int maxSubArray(int[] nums) {
        return maxSub(nums, 0, nums.length - 1);
    }

    private int maxSub(int[] nums, int left, int right) {
        if (left == right) {
            return nums[left];
        }
        int mid = (left + right) >>> 1;
        // 分治递归求解左半区间与右半区间的最大子数组和
        int lsum = maxSub(nums, left, mid);
        int rsum = maxSub(nums, mid + 1, right);
        // 在全在左、全在右和跨越中点三类子数组中取最大值
        return Math.max(Math.max(lsum, rsum), crossMaxSub(nums, left, mid, right));
    }

    private int crossMaxSub(int[] nums, int left, int mid, int right) {
        int lsum = 0, rsum = 0;
        int lmx = Integer.MIN_VALUE, rmx = Integer.MIN_VALUE;
        for (int i = mid; i >= left; --i) {
            // 必须从 mid 向左连续累加（不可间断），求跨越分界点的左半最大和
            lsum += nums[i];
            lmx = Math.max(lmx, lsum);
        }
        for (int i = mid + 1; i <= right; ++i) {
            // 必须从 mid + 1 向右连续累加，与左半拼成合法的跨越中点连续子数组
            rsum += nums[i];
            rmx = Math.max(rmx, rsum);
        }
        return lmx + rmx;
    }
}