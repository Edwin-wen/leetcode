// ============================================================================
// 2873. 有序三元组中的最大值 I - 方法一：维护前缀最大值和最大差值
//
// 【算法思路】
// 目标为最大化 (nums[i] - nums[j]) * nums[k]（i < j < k），若全为负数则返回 0。
// 一次遍历枚举每个元素 x 作为 nums[k]，维护此前的最大元素 mx 与最大差值 mxDiff = max(nums[i] - nums[j])。
// 按「先更新 ans、再更新 mxDiff、最后更新 mx」的顺序执行，严格保证下标满足 i < j < k。
//
// 【图示推演】
// 示例：nums = [12, 6, 1, 2, 7]
// x=12: ans=0, mxDiff=0, mx=12
// x=6:  ans=0, mxDiff=max(0,12-6)=6, mx=12
// x=1:  ans=max(0,6*1)=6, mxDiff=max(6,12-1)=11, mx=12
// x=2:  ans=max(6,11*2)=22, mxDiff=11, mx=12
// x=7:  ans=max(22,11*7)=77 => 返回 77
//
// 【复杂度分析】
// - 时间复杂度：O(n)，单次遍历数组。
// - 空间复杂度：O(1)，仅使用常数个变量。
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
