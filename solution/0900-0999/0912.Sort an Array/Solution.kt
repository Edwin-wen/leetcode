// ============================================================================
// 912. 排序数组 - 方法一：快速排序
//
// 【算法思路】
// 1. 分治思想：在区间 [l, r] 中选取基准值 pivot（如中点元素或随机元素），将小于等于 pivot 的元素划分到左侧，大于等于 pivot 的元素划分到右侧。
// 2. 使用 Hoare 双向扫描指针 i、j 相向移动并交换逆序对，划分结束后以 j 为界递归排序 [l, j] 与 [j+1, r]。
// 3. 若采用三路划分（荷兰国旗问题），可将等于 pivot 的元素聚集在中间，避免大量重复元素导致退化。
//
// 【图示推演】
// 以 nums = [5, 2, 3, 1] 为例（中点基准 x = 2）：
//   初始: [5, 2, 3, 1], i 停在 5，j 停在 1 -> 交换得 [1, 2, 3, 5]
//   继续: i 停在 2，j 停在 2 -> 划分完成，j=1
//   递归: [1, 2] 与 [3, 5] 分别有序 -> [1, 2, 3, 5]。
//
// 【复杂度分析】
// - 时间复杂度：平均 O(n log n)，最坏 O(n^2)。
// - 空间复杂度：平均 O(log n)，为递归调用栈深度。
//
// 【语言实现说明】
// Kotlin 实现选取左端点 nums[left] 作为 Hoare 划分基准值。
// ============================================================================

class Solution {
    fun sortArray(nums: IntArray): IntArray {
        fun quickSort(left: Int, right: Int) {
            if (left >= right) {
                return
            }
            var i = left - 1
            var j = right + 1
            // 选取左端点元素作为基准值 pivot
            val pivot = nums[left]
            while (i < j) {
                // Hoare 双指针双向扫描并交换逆序元素
                while (nums[++i] < pivot) ;
                while (nums[--j] > pivot) ;
                if (i < j) {
                    val temp = nums[i]
                    nums[i] = nums[j]
                    nums[j] = temp
                }
            }
            // 递归排序划分后的左右两个子区间
            quickSort(left, j)
            quickSort(j + 1, right)
        }
        quickSort(0, nums.size - 1)
        return nums
    }
}
