// ============================================================================
// 167. 两数之和 II - 输入有序数组 - 方法二：双指针
//
// 【算法思路】
// 利用数组非递减的有序性，设置左指针 i = 0 指向最小值、右指针 j = n - 1 指向最大值。
// 每步计算当前两数之和 x = numbers[i] + numbers[j]：
// 若 x == target，直接返回 1-based 下标 [i + 1, j + 1]；
// 若 x < target，说明 numbers[i] 与当前最大的 numbers[j] 相加仍偏小，故 numbers[i] 不可能与任何 <= j 的元素配对，可安全右移 i；
// 若 x > target，说明 numbers[j] 与当前最小的 numbers[i] 相加仍偏大，故可安全左移 j。
//
// 【图示推演】
// numbers = [2, 3, 4], target = 6
//   初始: i=0 (2), j=2 (4) -> 2 + 4 = 6 == target -> 直接命中!
//   (若 target=7: 2+4=6 < 7 -> 舍弃 2 令 i=1 -> 3+4=7 命中)
//   返回 1-based 下标 [1, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，双指针相向移动，合计最多访问每个元素一次。
// 空间复杂度：O(1)，仅使用两个索引指针。
// ============================================================================

use std::cmp::Ordering;

impl Solution {
    pub fn two_sum(numbers: Vec<i32>, target: i32) -> Vec<i32> {
        let n = numbers.len();
        let mut l = 0;
        let mut r = n - 1;
        loop {
            // 利用有序性比较双指针元素之和与 target 的大小关系
            match (numbers[l] + numbers[r]).cmp(&target) {
                // 和偏小：左端 l 与任意剩余右端元素相加均不足，右移 l
                Ordering::Less => {
                    l += 1;
                }
                // 和偏大：右端 r 与任意剩余左端元素相加均过大，左移 r
                Ordering::Greater => {
                    r -= 1;
                }
                Ordering::Equal => {
                    break;
                }
            }
        }
        vec![(l as i32) + 1, (r as i32) + 1]
    }
}
