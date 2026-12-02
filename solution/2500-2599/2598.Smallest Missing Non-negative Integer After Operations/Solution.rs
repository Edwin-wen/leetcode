// ============================================================================
// 2598. 执行操作后的最大 MEX - 方法一：计数
//
// 【算法思路】
// 1. 每个元素可任意加减 value，等价于它可以变成同余类 r = ((x % value) + value) % value 中的任意非负整数 r, r + value, r + 2 * value, ...。
// 2. 用计数数组 cnt 统计每个余数 r ∈ [0, value - 1] 出现的次数。
// 3. 从 i = 0 开始依次尝试构造非负整数 i：若 cnt[i % value] == 0，说明无法构造出 i，直接返回 i；否则消耗一次该余数并继续。
//
// 【图示推演】
// 示例: nums = [1, -10, 7, 13, 6, 8], value = 5
// 各数模 5 的非负余数: 1, 0, 2, 3, 1, 3 -> cnt = [1, 2, 1, 2, 0]
// i=0: cnt[0]=1->0 | i=1: cnt[1]=2->1 | i=2: cnt[2]=1->0 | i=3: cnt[3]=2->1
// i=4: cnt[4]=0，无法构造 4，返回 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(value)。
// ============================================================================

impl Solution {
    pub fn find_smallest_integer(nums: Vec<i32>, value: i32) -> i32 {
        let mut cnt = vec![0; value as usize];
        for &x in &nums {
            // 将余数规范化到 [0, value - 1] 范围
            let idx = ((x % value + value) % value) as usize;
            cnt[idx] += 1;
        }

        let mut i = 0;
        loop {
            let idx = (i % value) as usize;
            // 对应余数耗尽时直接返回 i
            if cnt[idx] == 0 {
                return i;
            }
            // 消耗一个同余元素以构造当前整数 i
            cnt[idx] -= 1;
            i += 1;
        }
    }
}
