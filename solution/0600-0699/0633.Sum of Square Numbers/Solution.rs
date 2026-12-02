// ============================================================================
// 633. 平方数之和 - 方法一：数学 + 双指针
//
// 【算法思路】
// 不失一般性设 a <= b，则必有 0 <= a <= b <= floor(sqrt(c))。
// 利用单调性使用相向双指针：初始 a = 0, b = floor(sqrt(c))，计算平方和 s = a^2 + b^2。若 s == c 则返回 true；若 s < c 说明和偏小，将 a 右移；若 s > c 说明和偏大，将 b 左移，直至 a > b。
//
// 【图示推演】
// c = 5, 初始 a = 0, b = floor(sqrt(5)) = 2:
//   第1步: s = 0^2 + 2^2 = 4 < 5  -> a++ (a=1)
//   第2步: s = 1^2 + 2^2 = 5 == 5 -> 返回 true
// c = 3, 初始 a = 0, b = 1: s=1<3 -> a=1, s=2<3 -> a=2>b -> false
//
// 【复杂度分析】
// 时间复杂度 O(sqrt(c))，空间复杂度 O(1)。
// ============================================================================

use std::cmp::Ordering;

impl Solution {
    pub fn judge_square_sum(c: i32) -> bool {
        // 转成 i64 进行平方运算，避免 i32 乘法溢出
        let mut a: i64 = 0;
        // 将右指针初始化为 floor(sqrt(c))
        let mut b: i64 = (c as f64).sqrt() as i64;
        while a <= b {
            let s = a * a + b * b;
            // 比较当前平方和与目标 c 的大小，依序移动左右指针
            match s.cmp(&(c as i64)) {
                Ordering::Equal => {
                    return true;
                }
                Ordering::Less => {
                    a += 1;
                }
                Ordering::Greater => {
                    b -= 1;
                }
            }
        }
        false
    }
}
