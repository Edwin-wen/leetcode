// ============================================================================
// 1218. 最长定差子序列 - 方法一：动态规划 + 哈希表
// 【算法思路】
// 1. 定义哈希表 f[x] 表示遍历到当前位置时，以数值 x 结尾且公差为 difference 的最长等差子序列长度。
// 2. 从左到右扫描 arr，对于当前元素 x，其唯一合法前驱为 x - difference，状态转移方程为 f[x] = f[x - difference] + 1，最终取所有 f[x] 的最大值。
// 【图示推演】
// arr = [1, 5, 7, 8, 5, 3, 4, 2, 1], difference = -2
// x=7 -> f[7]=f[9]+1=1; x=5 -> f[5]=f[7]+1=2
// x=3 -> f[3]=f[5]+1=3; x=1 -> f[1]=f[3]+1=4
// 全局最大值 ans = 4 (子序列 [7, 5, 3, 1])
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(n)。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn longest_subsequence(arr: Vec<i32>, difference: i32) -> i32 {
        let mut f = HashMap::new();
        let mut ans = 0;
        for &x in &arr {
            // 查询前驱 x - difference 对应的最长长度并加 1
            let count = f.get(&(x - difference)).unwrap_or(&0) + 1;
            f.insert(x, count);
            // 更新全局最长定差子序列长度
            ans = ans.max(count);
        }
        ans
    }
}
