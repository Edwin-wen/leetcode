// clang-format off
// ============================================================================
// 724. 寻找数组的中心下标 - 方法一：前缀和
//
// 【算法思路】
// 设数组所有元素总和为 total，遍历下标 i 时维护左侧元素和 left 与右侧元素和 right。
// 初始令 left = 0、right = total；每经过元素 x，先从 right 中减去 x，再判断 left == right。
// 若相等则当前下标 i 即为最靠左的中心下标；否则将 x 累加到 left 中继续向右扫描。
//
// 【图示推演】
// nums = [1, 7, 3, 6, 5, 6], total = 28
// i=0: x=1 -> right=27, left=0   (0 != 27) -> left=1
// i=1: x=7 -> right=20, left=1   (1 != 20) -> left=8
// i=2: x=3 -> right=17, left=8   (8 != 17) -> left=11
// i=3: x=6 -> right=11, left=11  (11 == 11) -> 返回中心下标 3
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为数组 nums 的长度。
// ============================================================================
// clang-format on

class Solution {
    public int pivotIndex(int[] nums) {
        // 初始化 left = 0，并用流求和初始化 right 为数组总和
        int left = 0, right = Arrays.stream(nums).sum();
        for (int i = 0; i < nums.length; ++i) {
            // 先移除当前元素 nums[i]，使 right 表示右侧元素之和
            right -= nums[i];
            // 第一次出现 left == right 时即为最左中心下标
            if (left == right) {
                return i;
            }
            // 将 nums[i] 并入左侧和，推进到下一个候选下标
            left += nums[i];
        }
        return -1;
    }
}