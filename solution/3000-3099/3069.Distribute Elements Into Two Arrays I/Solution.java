// clang-format off
// ============================================================================
// 3069. 将元素分配到两个数组中 I - 方法一：模拟
//
// 【算法思路】
// 1. 初始化两个数组 arr1 = [nums[0]] 和 arr2 = [nums[1]]。
// 2. 从下标 2 开始遍历 nums，每次比较 arr1 与 arr2 的最后一个元素：若 arr1 末项更大则追加到 arr1，否则追加到 arr2。
// 3. 遍历结束后将 arr2 拼接到 arr1 末尾并返回。
//
// 【图示推演】
// 以 nums = [5, 4, 3, 8] 为例：
// 初始：arr1 = [5], arr2 = [4]
// x = 3：5 > 4 -> 追加到 arr1 -> arr1 = [5, 3], arr2 = [4]
// x = 8：3 < 4 -> 追加到 arr2 -> arr1 = [5, 3], arr2 = [4, 8]
// 拼接 arr1 + arr2 = [5, 3, 4, 8]。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组 nums 的长度。
// 空间复杂度：O(n)，用于存储 arr1 和 arr2。
//
// 【语言实现说明】
// 使用定长数组与尾指针 i、j 手动维护 arr1 和 arr2，最后将 arr2 拷贝到 arr1 尾部。
// ============================================================================
// clang-format on

class Solution {
    public int[] resultArray(int[] nums) {
        int n = nums.length;
        int[] arr1 = new int[n];
        int[] arr2 = new int[n];
        arr1[0] = nums[0];
        arr2[0] = nums[1];
        // i、j 分别指向 arr1、arr2 当前最后一个元素的位置
        int i = 0, j = 0;
        for (int k = 2; k < n; ++k) {
            // 比较两数组末尾元素，将当前数追加到较大的一侧
            if (arr1[i] > arr2[j]) {
                arr1[++i] = nums[k];
            } else {
                arr2[++j] = nums[k];
            }
        }
        // 将 arr2 中的元素依次拼接到 arr1 末尾
        for (int k = 0; k <= j; ++k) {
            arr1[++i] = arr2[k];
        }
        return arr1;
    }
}