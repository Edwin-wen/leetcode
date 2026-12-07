// ============================================================================
// 3336. 最大公约数相等的子序列数量 - 方法二：滚动数组动态规划
// 【题目描述】
// 给你一个整数数组 nums。
//
// 请你统计所有满足以下条件的 非空 子序列 对 (seq1, seq2) 的数量：
//
// - 子序列 seq1 和 seq2 不相交，意味着 nums 中 不存在 同时出现在两个序列中的下标。
//
// - seq1 元素的 GCD 等于 seq2 元素的 GCD。
//
// 返回满足条件的子序列对的总数。
//
// 由于答案可能非常大，请返回其对 10^9 + 7 取余 的结果。
//
// 示例 1：
//
// 输入： nums = [1,2,3,4]
//
// 输出： 10
//
// 解释：
//
// 元素 GCD 等于 1 的子序列对有：
//
// - ([1, 2, 3, 4], [1, 2, 3, 4])
//
// - ([1, 2, 3, 4], [1, 2, 3, 4])
//
// - ([1, 2, 3, 4], [1, 2, 3, 4])
//
// - ([1, 2, 3, 4], [1, 2, 3, 4])
//
// - ([1, 2, 3, 4], [1, 2, 3, 4])
//
// - ([1, 2, 3, 4], [1, 2, 3, 4])
//
// - ([1, 2, 3, 4], [1, 2, 3, 4])
//
// - ([1, 2, 3, 4], [1, 2, 3, 4])
//
// - ([1, 2, 3, 4], [1, 2, 3, 4])
//
// - ([1, 2, 3, 4], [1, 2, 3, 4])
//
// 示例 2：
//
// 输入： nums = [10,20,30]
//
// 输出： 2
//
// 解释：
//
// 元素 GCD 等于 10 的子序列对有：
//
// - ([10, 20, 30], [10, 20, 30])
//
// - ([10, 20, 30], [10, 20, 30])
//
// 示例 3：
//
// 输入： nums = [1,1,1,1]
//
// 输出： 50
//
// 提示：
//
// - 1 <= nums.length <= 200
//
// - 1 <= nums[i] <= 200
//
// 【算法思路】
// 将记忆化搜索改为自底向上的递推，并用二维滚动数组 f[j][k] 表示处理完当前元素后两段子序列 GCD 分别为 j、k 的方案数，初始 f[0][0] = 1。
// 遍历每个元素 x，创建新表 g，仅对非零状态 f[j][k] 向三种去向（不选、放入第一段、放入第二段）累加转移，随后用 g 替换 f。
// 处理完所有元素后，累加对角线 f[i][i] 并减去两段均为空的 1 种方案即可。
// 【图示推演】
// 示例：nums = [10, 20, 30]
// 初始：f[0][0] = 1
// 处理 10：非零态 (0,0)->1, (10,0)->1, (0,10)->1
// 处理 20、30 后，对角线非零项为 f[0][0]=1, f[10][10]=2
// 最终答案：(1 + 2 - 1) = 2
// 【复杂度分析】
// 时间复杂度：O(n * m^2 * log m)，跳过 f[j][k] == 0 状态可显著降低实际常数。
// 空间复杂度：O(m^2)，仅需两个二维滚动数组 f 与 g。
//
// 【语言实现说明】
// 本实现使用固定大小 201x201 栈上数组并按当前元素预处理 gcd_with_value 表，直接复制 dp 作为不选分支，最后从 gcd_value = 1 开始求和以自然排除空序列对。
// ============================================================================

impl Solution {
    pub fn subsequence_pair_count(nums: Vec<i32>) -> i32 {
        fn gcd(mut first: usize, mut second: usize) -> usize {
            while second != 0 {
                let remainder = first % second;
                first = second;
                second = remainder;
            }
            first
        }
        const MOD: i32 = 1_000_000_007;
        const GCD_STATE_COUNT: usize = 201;
        let mut dp = [[0i32; GCD_STATE_COUNT]; GCD_STATE_COUNT];
        // 初始两段子序列均为空，GCD 均为 0，方案数为 1
        dp[0][0] = 1;
        for &num in nums.iter() {
            let value = num as usize;
            let mut gcd_with_value = [0usize; GCD_STATE_COUNT];
            for gcd_value in 0..GCD_STATE_COUNT {
                // 预处理当前元素与各 GCD 状态的最大公约数，避免内层重复计算
                gcd_with_value[gcd_value] = gcd(gcd_value, value);
            }
            // 复制 dp 作为不选当前元素的默认转移结果
            let mut next_dp = dp;
            for first_gcd in 0..GCD_STATE_COUNT {
                for second_gcd in 0..GCD_STATE_COUNT {
                    let count = dp[first_gcd][second_gcd];
                    if count == 0 {
                        continue;
                    }
                    let next_first_gcd = gcd_with_value[first_gcd];
                    let next_second_gcd = gcd_with_value[second_gcd];
                    // 将当前元素放入第一段子序列并累加方案数
                    next_dp[next_first_gcd][second_gcd] += count;
                    if next_dp[next_first_gcd][second_gcd] >= MOD {
                        next_dp[next_first_gcd][second_gcd] -= MOD;
                    }
                    // 将当前元素放入第二段子序列并累加方案数
                    next_dp[first_gcd][next_second_gcd] += count;
                    if next_dp[first_gcd][next_second_gcd] >= MOD {
                        next_dp[first_gcd][next_second_gcd] -= MOD;
                    }
                }
            }
            dp = next_dp;
        }
        let mut answer = 0;
        // 从 1 开始累加对角线，自然排除两段均为空的情况
        for gcd_value in 1..GCD_STATE_COUNT {
            answer += dp[gcd_value][gcd_value];
            if answer >= MOD {
                answer -= MOD;
            }
        }
        answer
    }
}
