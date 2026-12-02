// clang-format off
// ============================================================================
// 1909. 删除一个元素使数组严格递增 - 方法一：定位首个破坏点 + 线性验证
//
// 【算法思路】
// 从左到右扫描数组，找到第一个不满足严格递增的位置 i（即 nums[i] >= nums[i + 1]）。
// 由于最多只能删除一个元素，为了消除这一处逆序，必须删除下标 i 或下标 i + 1 两者之一。编写辅助函数 check(k) 跳过下标 k 检查剩余元素是否严格递增，返回 check(i) || check(i + 1) 即可。
//
// 【图示推演】
// 示例: nums = [1, 2, 10, 5, 7]
// 扫描找到首个破坏点 i=2 (10 >= 5)
// check(2) 跳过 10 -> [1, 2, 5, 7] 严格递增 -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n)，最多线性扫描数组三次。
// - 空间复杂度：O(1)，无需额外拷贝数组。
// ============================================================================
// clang-format on

class Solution {
    public boolean canBeIncreasing(int[] nums) {
        int i = 0;
        // 定位第一个破坏严格递增条件的下标 i
        while (i + 1 < nums.length && nums[i] < nums[i + 1]) {
            ++i;
        }
        // 验证删除 i 或 i + 1 后数组是否严格递增
        return check(nums, i) || check(nums, i + 1);
    }

    // 跳过下标 k 检查剩余元素是否严格递增
    private boolean check(int[] nums, int k) {
        int pre = 0;
        for (int i = 0; i < nums.length; ++i) {
            if (i == k) {
                continue;
            }
            if (pre >= nums[i]) {
                return false;
            }
            pre = nums[i];
        }
        return true;
    }
}
