// ============================================================================
// 3576. 数组元素相等转换 - 方法一：遍历计数
//
// 【算法思路】
// 数组元素仅含 1 和 -1，最终全相等只能全为 nums[0] 或全为 -nums[0]。
// 定义 check(target, k) 从左向右贪心扫描：维护当前位置受前一次操作影响的符号系数 sign。
// 若 nums[i] * sign 与 target 不等，则必须在下标 i 处操作一次，次数 cnt 加一并令 sign = -1 传递给下一位；否则 sign = 1。
// 遍历完前 n - 1 个元素后，判断 cnt <= k 且末尾元素 nums[n - 1] * sign == target 即可。
//
// 【图示推演】
// 以 nums = [1, -1, 1, -1, 1], k = 3, target = 1 为例：
// i=0: x = 1*1 = 1 == 1   -> sign = 1,  cnt = 0
// i=1: x = -1*1 = -1 != 1 -> sign = -1, cnt = 1 (翻转下标 1,2)
// i=2: x = 1*(-1) = -1 != 1 -> sign = -1, cnt = 2 (翻转下标 2,3)
// i=3: x = -1*(-1) = 1 == 1 -> sign = 1,  cnt = 2
// 末位 i=4: nums[4]*sign = 1*1 == 1 且 cnt=2 <= 3 -> 返回 true
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为数组长度。
// ============================================================================

impl Solution {
    pub fn can_make_equal(nums: Vec<i32>, k: i32) -> bool {
        fn check(target: i32, k: i32, nums: &Vec<i32>) -> bool {
            let mut cnt = 0;
            // sign 表示当前位置受前一步操作影响的符号系数
            let mut sign = 1;
            for i in 0..nums.len() - 1 {
                // 计算当前位置经过前一次翻转后的实际值
                let x = nums[i] * sign;
                if x == target {
                    sign = 1;
                } else {
                    // 与目标不等，在此处操作一次并将翻转效果传递给下一位
                    sign = -1;
                    cnt += 1;
                }
            }
            // 检查总操作次数不超过 k 且最后一个元素也等于目标值
            cnt <= k && nums[nums.len() - 1] * sign == target
        }

        // 分别尝试将数组全部变为 nums[0] 或 -nums[0]
        check(nums[0], k, &nums) || check(-nums[0], k, &nums)
    }
}
