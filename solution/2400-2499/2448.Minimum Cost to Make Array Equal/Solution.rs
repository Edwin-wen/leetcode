// ============================================================================
// 2448. 使数组相等的最小开销 - 方法二：排序 + 中位数
//
// 【题目描述】
// 给你两个下标从 0 开始的数组 nums 和 cost ，分别包含 n 个 正 整数。
//
// 你可以执行下面操作 任意 次：
//
// - 将 nums 中 任意 元素增加或者减小 1 。
//
// 对第 i 个元素执行一次操作的开销是 cost[i] 。
//
// 请你返回使 nums 中所有元素 相等 的 最少 总开销。
//
// 示例 1：
//
// 输入：nums = [1,3,5,2], cost = [2,3,1,14]
// 输出：8
// 解释：我们可以执行以下操作使所有元素变为 2 ：
// - 增加第 0 个元素 1 次，开销为 2 。
// - 减小第 1 个元素 1 次，开销为 3 。
// - 减小第 2 个元素 3 次，开销为 1 + 1 + 1 = 3 。
// 总开销为 2 + 3 + 3 = 8 。
// 这是最小开销。
//
// 示例 2：
//
// 输入：nums = [2,2,2,2,2], cost = [4,2,8,1,3]
// 输出：0
// 解释：数组中所有元素已经全部相等，不需要执行额外的操作。
//
// 提示：
//
// - n == nums.length == cost.length
//
// - 1 <= n <= 10^5
//
// - 1 <= nums[i], cost[i] <= 10^6
//
// - 测试用例确保输出不超过 2^53-1。
//
// 【算法思路】
// 将每个元素的单位开销 cost[i] 视作 nums[i] 出现的次数，问题转化为将所有数变为同一值使总绝对距离最小，由货仓选址结论可知最优目标值必为加权中位数。
// 按 nums[i] 升序排列后，累加权重直到前缀权重超过总权重的一半，对应的 nums[i] 即为加权中位数 x；最后遍历计算所有元素变为 x 的总开销即可。
//
// 【图示推演】
// 示例：排序后 [(1,2), (2,14), (3,3), (5,1)], 总权重 = 20, 一半 mid = 10
// 累加权重: (1,2) -> s=2 <= 10; (2,14) -> s=16 > 10 => 加权中位数 x = 2
// 计算总开销: |1-2|*2 + |2-2|*14 + |3-2|*3 + |5-2|*1 = 2 + 0 + 3 + 3 = 8
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，瓶颈在于排序，找中位数与算总开销均为 O(n)。
// - 空间复杂度：O(n)，用于存储排序后的 (nums[i], cost[i]) 数对。
// ============================================================================

impl Solution {
    #[allow(dead_code)]
    pub fn min_cost(nums: Vec<i32>, cost: Vec<i32>) -> i64 {
        let mut zip_vec: Vec<_> = nums.into_iter().zip(cost.into_iter()).collect();

        // Sort the zip vector based on nums
        // 按元素值 nums 升序排序
        zip_vec.sort_by(|lhs, rhs| lhs.0.cmp(&rhs.0));

        let (nums, cost): (Vec<i32>, Vec<i32>) = zip_vec.into_iter().unzip();

        let mut sum: i64 = 0;
        for &c in &cost {
            sum += c as i64;
        }
        let middle_cost = (sum + 1) / 2;
        let mut cur_sum: i64 = 0;
        let mut i = 0;
        let n = nums.len();

        while i < n {
            // 累加权重寻找使前缀权重达到总权重一半的加权中位数
            if (cost[i] as i64) + cur_sum >= middle_cost {
                break;
            }
            cur_sum += cost[i] as i64;
            i += 1;
        }

        Self::compute_manhattan_dis(&nums, &cost, nums[i])
    }

    #[allow(dead_code)]
    fn compute_manhattan_dis(v: &Vec<i32>, c: &Vec<i32>, e: i32) -> i64 {
        let mut ret = 0;
        let n = v.len();

        for i in 0..n {
            if v[i] == e {
                continue;
            }
            // 计算所有元素调整至加权中位数 e 的总开销
            ret += ((v[i] - e).abs() as i64) * (c[i] as i64);
        }

        ret
    }
}
