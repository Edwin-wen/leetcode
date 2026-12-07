// ============================================================================
// 1746. 经过一次操作后的最大子数组和 - 方法一：动态规划（滚动变量）
//
// 【题目描述】
// 你有一个整数数组 nums。你只能将一个元素 nums[i] 替换为 nums[i] * nums[i]。
//
// 返回替换后的最大子数组和。
//
// 示例 1：
//
// 输入：nums = [2,-1,-4,-3]
// 输出：17
// 解释：你可以把-4替换为16(-4*(-4))，使nums = [2,-1,16,-3]. 现在，最大子数组和为 2 + -1 + 16 = 17.
//
// 示例 2：
//
// 输入：nums = [1,-1,1,1,-1,-1,1]
// 输出：4
// 解释：你可以把第一个-1替换为1，使 nums = [1,1,1,1,-1,-1,1]. 现在，最大子数组和为 1 + 1 + 1 + 1 = 4.
//
// 提示：
//
// - 1
//
// - -10^4
//
// 【算法思路】
// 在经典最大子数组和（Kadane 算法）的基础上增加「是否已执行过平方替换」的状态维度：
// 1. f：以当前元素 x 结尾、且尚未执行平方替换的最大子数组和，转移为 f' = max(f, 0) + x。
// 2. g：以当前元素 x 结尾、且恰好执行过一次平方替换的最大子数组和，可由「此前未替换并在当前位置平方」或「此前已替换并拼接当前 x」转移而来：g' = max(max(f, 0) + x * x, g + x)。
// 遍历过程中用两个滚动变量更新 f、g 并维护全局最大值即可。
//
// 【图示推演】
// 例：nums = [2, -1, -4, -3]
//   初始：f=0, g=0, ans=-inf
//   x= 2 -> f=2,  g=4,          ans=4
//   x=-1 -> f=1,  g=max(3,3)=3, ans=4
//   x=-4 -> f=-3, g=max(1+16, -1)=17, ans=17
//   x=-3 -> f=-3, g=max(0+9, 14)=14,  ans=17 -> 返回 17
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为数组长度，线性遍历一次。
// - 空间复杂度：O(1)，仅使用常数个滚动状态变量。
// ============================================================================

impl Solution {
    #[allow(dead_code)]
    pub fn max_sum_after_operation(nums: Vec<i32>) -> i32 {
        // Here f[i] represents the value of max sub-array that ends with nums[i] with no substitution
        let mut f = 0;
        // g[i] represents the case with exact one substitution
        let mut g = 0;
        let mut ret = 1 << 31;

        // Begin the actual dp process
        for e in &nums {
            // f[i] = MAX(f[i - 1], 0) + nums[i]
            // 未执行替换状态：普通 Kadane 转移
            let new_f = std::cmp::max(f, 0) + *e;
            // g[i] = MAX(MAX(f[i - 1], 0) + nums[i] * nums[i], g[i - 1] + nums[i])
            // 已执行替换状态：当前平方或延续之前已替换的子数组
            let new_g = std::cmp::max(std::cmp::max(f, 0) + *e * *e, g + *e);
            // Update f[i] & g[i]
            f = new_f;
            g = new_g;
            // Since we start at 0, update answer after updating f[i] & g[i]
            // 更新经过一次平方操作后的全局最大子数组和
            ret = std::cmp::max(ret, g);
        }

        ret
    }
}
