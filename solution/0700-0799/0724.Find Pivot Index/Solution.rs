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

impl Solution {
    pub fn pivot_index(nums: Vec<i32>) -> i32 {
        // 初始化左侧和 left = 0，右侧和 right 为全数组总和
        let (mut left, mut right): (i32, i32) = (0, nums.iter().sum());
        for i in 0..nums.len() {
            // 扣除 nums[i] 后，right 即为 i 右侧元素总和
            right -= nums[i];
            // 匹配左右和相等即返回当前下标
            if left == right {
                return i as i32;
            }
            // 未命中时将 nums[i] 累计到 left
            left += nums[i];
        }
        -1
    }
}
