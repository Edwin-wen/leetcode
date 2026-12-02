// ============================================================================
// 1590. 使数组和能被 P 整除 - 方法一：前缀和 + 哈希表
//
// 【算法思路】
// 1. 计算整个数组元素和模 p 的余数 k：若 k == 0，已能被 p 整除，直接返回 0。
// 2. 若 k != 0，需移除一段最短子数组使其和模 p 也等于 k。维护当前前缀和模 p 的余数 cur，并用哈希表 last 记录各余数最近一次出现的下标（初始 last[0] = -1）。
// 3. 对于当前下标 i，需要找到此前余数为 target = (cur - k + p) % p 的最近位置 j，则子数组 [j+1..i] 满足条件，更新 ans = min(ans, i - j)；若最终 ans == n（需删空整个数组）则返回 -1。
//
// 【图示推演】
// nums = [3, 1, 4, 2], p = 6 -> 总和 10 % 6 = 4 (k = 4)
// last = {0: -1}
// i=0(3): cur=3, target=(3-4+6)%6=5(无) -> last[3]=0
// i=1(1): cur=4, target=0(命中 j=-1)    -> ans=min(4, 2)=2, last[4]=1
// i=2(4): cur=2, target=4(命中 j=1)     -> ans=min(2, 1)=1, last[2]=2 -> 最终返回 1
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为数组 nums 的长度，单次线性扫描。
// - 空间复杂度：O(min(n, p))，哈希表最多存储不同余数的最近下标。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn min_subarray(nums: Vec<i32>, p: i32) -> i32 {
        let mut k = 0;
        for &x in &nums {
            // 计算数组总和模 p 的余数 k，即待删除子数组和需满足的目标余数
            k = (k + x) % p;
        }
        if k == 0 {
            return 0;
        }

        let mut last = HashMap::new();
        last.insert(0, -1);
        let n = nums.len();
        let mut ans = n as i32;
        let mut cur = 0;

        for i in 0..n {
            cur = (cur + nums[i]) % p;
            // 寻找此前余数为 target 的最近位置，使区间和模 p 恰为 k
            let target = (cur - k + p) % p;
            if let Some(&prev_idx) = last.get(&target) {
                ans = ans.min(i as i32 - prev_idx);
            }
            last.insert(cur, i as i32);
        }

        // 不允许移除整个数组，若 ans == n 则无解返回 -1
        if ans == n as i32 {
            -1
        } else {
            ans
        }
    }
}
