// ============================================================================
// 3583. 统计特殊三元组 - 方法一：枚举中间数字 + 哈希表
//
// 【题目描述】
// 给你一个整数数组 nums。
//
// 特殊三元组 定义为满足以下条件的下标三元组 (i, j, k)：
//
// - 0 <= i < j < k < n，其中 n = nums.length
//
// - nums[i] == nums[j] * 2
//
// - nums[k] == nums[j] * 2
//
// 返回数组中 特殊三元组 的总数。
//
// 由于答案可能非常大，请返回结果对 10^9 + 7 取余数后的值。
//
// 示例 1：
//
// 输入： nums = [6,3,6]
//
// 输出： 1
//
// 解释：
//
// 唯一的特殊三元组是 (i, j, k) = (0, 1, 2)，其中：
//
// - nums[0] = 6, nums[1] = 3, nums[2] = 6
//
// - nums[0] = nums[1] * 2 = 3 * 2 = 6
//
// - nums[2] = nums[1] * 2 = 3 * 2 = 6
//
// 示例 2：
//
// 输入： nums = [0,1,0,0]
//
// 输出： 1
//
// 解释：
//
// 唯一的特殊三元组是 (i, j, k) = (0, 2, 3)，其中：
//
// - nums[0] = 0, nums[2] = 0, nums[3] = 0
//
// - nums[0] = nums[2] * 2 = 0 * 2 = 0
//
// - nums[3] = nums[2] * 2 = 0 * 2 = 0
//
// 示例 3：
//
// 输入： nums = [8,4,2,8,4]
//
// 输出： 2
//
// 解释：
//
// 共有两个特殊三元组：
//
// - (i, j, k) = (0, 1, 3)
//
// - nums[0] = 8, nums[1] = 4, nums[3] = 8
//
// - nums[0] = nums[1] * 2 = 4 * 2 = 8
//
// - nums[3] = nums[1] * 2 = 4 * 2 = 8
//
// - (i, j, k) = (1, 2, 4)
//
// - nums[1] = 4, nums[2] = 2, nums[4] = 4
//
// - nums[1] = nums[2] * 2 = 2 * 2 = 4
//
// - nums[4] = nums[2] * 2 = 2 * 2 = 4
//
// 提示：
//
// - 3 <= n == nums.length <= 10^5
//
// - 0 <= nums[i] <= 10^5
//
// 【算法思路】
// 特殊三元组满足 i < j < k 且 nums[i] == nums[k] == nums[j] * 2，枚举中间元素 x = nums[j] 可将复杂度降至线性。
// 使用两个哈希表 left 和 right 分别维护当前位置左侧与右侧各数字的出现频次，初始将所有元素计入 right。
// 从左到右遍历每个 x：先将 right[x] 减 1，累加 left[2x] * right[2x]（取模 10^9 + 7），再将 left[x] 加 1。
//
// 【图示推演】
// 以 nums = [8, 4, 2, 8, 4] 为例：
// 初始 right = {8:2, 4:2, 2:1}, left = {}
// x=8: right[8]->1, left[16]*right[16]=0, left[8]->1
// x=4: right[4]->1, left[8]*right[8]=1*1=1, left[4]->1 (ans=1)
// x=2: right[2]->0, left[4]*right[4]=1*1=1, left[2]->1 (ans=2)
// 后续 x=8, 4 均无匹配，最终 ans = 2
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn special_triplets(nums: Vec<i32>) -> i32 {
        // left 与 right 分别统计当前元素左侧与右侧各数值的出现次数
        let mut left: HashMap<i32, i64> = HashMap::new();
        let mut right: HashMap<i32, i64> = HashMap::new();

        for &x in &nums {
            *right.entry(x).or_insert(0) += 1;
        }

        let modulo: i64 = 1_000_000_007;
        let mut ans: i64 = 0;

        for &x in &nums {
            if let Some(v) = right.get_mut(&x) {
                // 当前元素作为中间值，先从右侧频次表中移除
                *v -= 1;
            }

            let t = x * 2;

            let l = *left.get(&t).unwrap_or(&0);
            let r = *right.get(&t).unwrap_or(&0);

            // 累加左右两侧值为 2*x 的组合数并取模
            ans = (ans + (l * r) % modulo) % modulo;

            // 将当前元素计入左侧频次表
            *left.entry(x).or_insert(0) += 1;
        }

        ans as i32
    }
}
