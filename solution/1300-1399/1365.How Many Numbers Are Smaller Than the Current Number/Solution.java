// clang-format off
// ============================================================================
// 1365. 有多少小于当前数字的数字 - 方法一：排序 + 二分查找
// 【题目描述】
// 给你一个数组 nums，对于其中每个元素 nums[i]，请你统计数组中比它小的所有数字的数目。
//
// 换而言之，对于每个 nums[i] 你必须计算出有效的 j 的数量，其中 j 满足 j != i 且 nums[j] < nums[i] 。
//
// 以数组形式返回答案。
//
// 示例 1：
//
// 输入：nums = [8,1,2,2,3]
// 输出：[4,0,1,1,3]
// 解释：
// 对于 nums[0]=8 存在四个比它小的数字：（1，2，2 和 3）。
// 对于 nums[1]=1 不存在比它小的数字。
// 对于 nums[2]=2 存在一个比它小的数字：（1）。
// 对于 nums[3]=2 存在一个比它小的数字：（1）。
// 对于 nums[4]=3 存在三个比它小的数字：（1，2 和 2）。
//
// 示例 2：
//
// 输入：nums = [6,5,4,8]
// 输出：[2,1,0,3]
//
// 示例 3：
//
// 输入：nums = [7,7,7,7]
// 输出：[0,0,0,0]
//
// 提示：
//
// - 2 <= nums.length <= 500
//
// - 0 <= nums[i] <= 100
//
// 【算法思路】
// 将原数组 nums 复制一份为 arr 并升序排序。
// 遍历原数组中的每个元素 x，在有序数组 arr 中二分查找第一个大于等于 x 的下标，该下标即为严格小于 x 的元素个数。
// 【图示推演】
// nums = [8, 1, 2, 2, 3] -> 排序 arr = [1, 2, 2, 3, 8]
// lower_bound(8)=4, lower_bound(1)=0, lower_bound(2)=1, lower_bound(3)=3
// 结果 = [4, 0, 1, 1, 3]
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] arr = nums.clone();
        // 克隆并排序副本数组
        Arrays.sort(arr);
        for (int i = 0; i < nums.length; ++i) {
            // 二分查找首个 >= nums[i] 的位置
            nums[i] = search(arr, nums[i]);
        }
        return nums;
    }

    private int search(int[] nums, int x) {
        int l = 0, r = nums.length;
        while (l < r) {
            int mid = (l + r) >> 1;
            // 左闭右开二分查找下界
            if (nums[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}