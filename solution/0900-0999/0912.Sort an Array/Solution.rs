// ============================================================================
// 912. 排序数组 - 方法一：快速排序
//
// 【题目描述】
// 给你一个整数数组 nums，请你将该数组升序排列。
//
// 你必须在 不使用任何内置函数 的情况下解决问题，时间复杂度为 O(nlog(n))，并且空间复杂度尽可能小。
//
// 示例 1：
//
// 输入：nums = [5,2,3,1]
// 输出：[1,2,3,5]
// 解释：数组排序后，某些数字的位置没有改变（例如，2 和 3），而其他数字的位置发生了改变（例如，1 和 5）。
//
// 示例 2：
//
// 输入：nums = [5,1,1,2,0,0]
// 输出：[0,0,1,1,2,5]
// 解释：请注意，nums 的值不一定唯一。
//
// 提示：
//
// - 1 <= nums.length <= 5 * 10^4
//
// - -5 * 10^4 <= nums[i] <= 5 * 10^4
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
// Rust 实现选取左端点 nums[left] 作为 Hoare 划分基准值。
// ============================================================================

impl Solution {
    pub fn sort_array(mut nums: Vec<i32>) -> Vec<i32> {
        let n = nums.len();
        Self::quick_sort(&mut nums, 0, n - 1);
        return nums;
    }

    fn quick_sort(nums: &mut Vec<i32>, left: usize, right: usize) {
        if left >= right {
            return;
        }
        let mut i = left as i32 - 1;
        let mut j = right as i32 + 1;
        // 选取左端点元素作为基准值 pivot
        let pivot = nums[left];
        while i < j {
            // Hoare 双指针双向扫描并交换逆序元素
            loop {
                i += 1;
                if nums[i as usize] >= pivot {
                    break;
                }
            }
            loop {
                j -= 1;
                if nums[j as usize] <= pivot {
                    break;
                }
            }
            if i < j {
                nums.swap(i as usize, j as usize);
            }
        }
        // 递归排序划分后的左右两个子区间
        Self::quick_sort(nums, left, j as usize);
        Self::quick_sort(nums, j as usize + 1, right);
    }
}
