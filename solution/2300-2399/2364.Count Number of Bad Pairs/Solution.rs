// ============================================================================
// 2364. 统计坏数对的数目 - 方法一：式子转换 + 哈希表
//
// 【算法思路】
// 坏数对条件 j - i != nums[j] - nums[i] 移项后等价于 i - nums[i] != j - nums[j]。
// 从左到右遍历数组并用哈希表 cnt 统计此前各差值 x = i - nums[i] 的出现次数：对于当前下标 i，前面共有 i 个元素，其中有 cnt[x] 个与当前构成好数对，故新增坏数对为 i - cnt[x]，累加后再将 cnt[x] 加一。
//
// 【图示推演】
// 示例：nums = [4, 1, 3, 3]，计算 x = i - nums[i]：
//   i=0: x=-4 -> ans += 0 - 0 = 0, cnt={-4:1}
//   i=1: x=0  -> ans += 1 - 0 = 1, cnt={-4:1, 0:1}
//   i=2: x=-1 -> ans += 2 - 0 = 3, cnt={-4:1, 0:1, -1:1}
//   i=3: x=0  -> ans += 3 - 1 = 5, cnt={-4:1, 0:2, -1:1} -> 返回 5
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次线性扫描数组。
// 空间复杂度：O(n)，哈希表最多存储 n 个不同差值。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn count_bad_pairs(nums: Vec<i32>) -> i64 {
        let mut cnt: HashMap<i32, i64> = HashMap::new();
        let mut ans: i64 = 0;
        for (i, &num) in nums.iter().enumerate() {
            // 将坏数对条件转化为比较特征值 i - nums[i]
            let x = i as i32 - num;
            let count = *cnt.get(&x).unwrap_or(&0);
            // 累加前面与当前特征值不同的元素个数
            ans += i as i64 - count;
            *cnt.entry(x).or_insert(0) += 1;
        }
        ans
    }
}
