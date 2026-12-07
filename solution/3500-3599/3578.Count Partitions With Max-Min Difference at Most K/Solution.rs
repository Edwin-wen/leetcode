// ============================================================================
// 3578. 统计极差最大为 K 的分割方式数 - 方法一：动态规划 + 双指针 + 有序集合
//
// 【算法思路】
// 定义 f[r] 表示将前 r 个元素合法分割的方案数，g[r] 为 f[0..r] 的前缀和。
// 使用双指针 [l, r] 维护以 r 结尾的最长合法子段，并借助有序集合动态维护窗口内的最大值与最小值。
// 当窗口极差大于 k 时不断右移左指针 l 并移除 nums[l - 1]，此时最后一段起点可在 [l, r] 任选，故 f[r] = g[r - 1] - g[l - 2]（l >= 2 时）。
//
// 【图示推演】
// 以 nums = [9, 4, 1, 3, 7], k = 4 为例（1-based）：
// 初始: f[0]=1, g[0]=1, l=1
// r=1 (x=9): 窗口[9], l=1 -> f[1]=g[0]=1, g[1]=2
// r=2 (x=4): 9-4=5>4 缩窗至 l=2 [4] -> f[2]=g[1]-g[0]=1, g[2]=3
// r=3 (x=1): 窗口[4,1], l=2 -> f[3]=g[2]-g[0]=2, g[3]=5
// r=4 (x=3): 窗口[4,1,3], l=2 -> f[4]=g[3]-g[0]=4, g[4]=9
// r=5 (x=7): 7-1=6>4 缩窗至 l=4 [3,7] -> f[5]=g[4]-g[2]=6, g[5]=15
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================

use std::collections::BTreeMap;

impl Solution {
    pub fn count_partitions(nums: Vec<i32>, k: i32) -> i32 {
        const mod_val: i32 = 1_000_000_007;
        let n = nums.len();
        let mut f = vec![0; n + 1];
        let mut g = vec![0; n + 1];
        f[0] = 1;
        g[0] = 1;
        // 使用 BTreeMap 维护滑动窗口内元素的频次与有序键集合
        let mut sl = BTreeMap::new();
        let mut l = 1;
        for r in 1..=n {
            let x = nums[r - 1];
            *sl.entry(x).or_insert(0) += 1;
            // 当窗口极差超过 k 时，减少左端元素计数并右移左指针
            while sl.keys().last().unwrap() - sl.keys().next().unwrap() > k {
                let val = nums[l - 1];
                if let Some(cnt) = sl.get_mut(&val) {
                    *cnt -= 1;
                    if *cnt == 0 {
                        sl.remove(&val);
                    }
                }
                l += 1;
            }
            // 利用前缀和数组 g 在 O(1) 时间内计算 f[r] = sum(f[l-1..r-1])
            f[r] = (g[r - 1] - if l >= 2 { g[l - 2] } else { 0 } + mod_val) % mod_val;
            // 更新前缀和数组 g[r]
            g[r] = (g[r - 1] + f[r]) % mod_val;
        }
        f[n]
    }
}
