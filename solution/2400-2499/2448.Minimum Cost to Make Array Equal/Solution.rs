// ============================================================================
// 2448. 使数组相等的最小开销 - 方法二：排序 + 中位数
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
