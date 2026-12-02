// ============================================================================
// 1477. 找两个和为目标值且不重叠的子数组 - 方法一：哈希表 + 前缀和 + 动态规划
//
// 【算法思路】
// 1. 数组元素均为正整数，前缀和严格递增，因此每个前缀和值只对应唯一位置，可用哈希表 d 记录「前缀和 -> 1-based 下标」，初始 d[0] = 0。
// 2. 定义 f[i] 表示前 i 个元素中，和为 target 的最短子数组长度，初始 f[0] = inf。
// 3. 从左到右遍历 i = 1..n，先继承 f[i] = f[i-1]，累加前缀和 s。若 s - target 存在于 d 中，记 j = d[s - target]，则区间 [j+1, i] 和为 target，长度为 i - j。
// 4. 此时用 f[j] + (i - j) 更新全局最小长度和 ans（左段必在 1..j 内，保证与 [j+1, i] 不重叠），并用 i - j 更新 f[i]。最后将 d[s] = i 存入哈希表。
//
// 【图示推演】
// 示例：arr = [3, 2, 2, 4, 3], target = 3
//   i=1, v=3, s=3 : s-3=0 在 d 中(j=0), 段 [1,1] 长 1 -> f[1]=1, ans=min(inf, inf+1)=inf
//   i=2, v=2, s=5 : 无匹配 -> f[2]=1
//   i=3, v=2, s=7 : 无匹配 -> f[3]=1
//   i=4, v=4, s=11: 无匹配 -> f[4]=1
//   i=5, v=3, s=14: s-3=11 在 d 中(j=4), 段 [5,5] 长 1 -> ans=min(inf, f[4]+1)=2
//   返回 ans = 2
//
// 【复杂度分析】
// - 时间复杂度：O(n)，单次遍历数组且哈希表查询插入均为 O(1)。
// - 空间复杂度：O(n)，用于存储前缀和哈希表 d 与 DP 数组 f。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn min_sum_of_lengths(arr: Vec<i32>, target: i32) -> i32 {
        let mut d = HashMap::new();
        d.insert(0, 0);
        let n = arr.len();
        let inf = 1 << 30;
        let mut f = vec![0; n + 1];
        f[0] = inf;
        let mut s = 0;
        let mut ans = inf;
        for i in 1..=n {
            s += arr[i - 1];
            // 继承前 i-1 个元素中的最短合法段长度
            f[i] = f[i - 1];
            // 查找前缀和 s - target 对应的位置 j
            if let Some(&j) = d.get(&(s - target)) {
                f[i] = f[i].min((i - j) as i32);
                // 用左侧最优长度 f[j] 拼接当前段长更新答案
                ans = ans.min(f[j] + (i - j) as i32);
            }
            d.insert(s, i);
        }
        if ans > n as i32 {
            -1
        } else {
            ans
        }
    }
}
