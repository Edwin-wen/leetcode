// ============================================================================
// 2874. 有序三元组中的最大值 II - 方法一：维护前缀最大值和最大差值
//
// 【算法思路】
// 与 2873 题公式相同但数据规模扩大到 n <= 10^5，必须使用线性时间算法。
// 枚举每个元素 x 作为 nums[k]，同时维护前缀最大值 mx 和最大差值 mxDiff = max(nums[i] - nums[j])。
// 严格按「先更新 ans -> 再更新 mxDiff -> 最后更新 mx」的顺序递推，保证 i < j < k。
//
// 【图示推演】
// 示例：nums = [1, 10, 3, 4, 19]
// x=1:  ans=0, mxDiff=0, mx=1
// x=10: ans=0, mxDiff=0, mx=10
// x=3:  ans=0, mxDiff=max(0,10-3)=7, mx=10
// x=4:  ans=max(0,7*4)=28, mxDiff=7, mx=10
// x=19: ans=max(28,7*19)=133 => 返回 133
//
// 【复杂度分析】
// - 时间复杂度：O(n)，单次遍历数组。
// - 空间复杂度：O(1)，仅维护常数个状态变量。
// ============================================================================

impl Solution {
    pub fn maximum_triplet_value(nums: Vec<i32>) -> i64 {
        let mut ans: i64 = 0;
        let mut mx: i32 = 0;
        let mut mx_diff: i32 = 0;

        for &x in &nums {
            // 以 x 作为 nums[k]，转为 i64 防止乘积溢出并更新答案
            ans = ans.max(mx_diff as i64 * x as i64);
            // 以 x 作为 nums[j]，更新前缀最大差值 mx - x
            mx_diff = mx_diff.max(mx - x);
            mx = mx.max(x);
        }

        ans
    }
}
