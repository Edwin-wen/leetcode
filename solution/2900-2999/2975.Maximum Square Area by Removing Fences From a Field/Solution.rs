// ============================================================================
// 2975. 移除栅栏得到的正方形田地的最大面积 - 方法一：枚举
//
// 【算法思路】
// 保留任意两条水平栅栏（含边界 1 和 m）与任意两条垂直栅栏（含边界 1 和 n），若两水平栅栏间距等于两垂直栅栏间距 h，则可围成边长为 h 的正方形。
// 由于栅栏数量 <= 600，分别将水平栅栏与垂直栅栏补上边界并排序，双重循环枚举所有两两间距，存入集合 hs 与 vs。
// 求两集合交集中的最大边长 ans：若存在公共边长则返回 ans^2 mod (10^9 + 7)，否则返回 -1。
//
// 【图示推演】
// 以 m = 4, n = 3, hFences = [2, 3], vFences = [2] 为例：
//   水平坐标：[1, 2, 3, 4] -> 两两间距集合 hs = {1, 2, 3}
//   垂直坐标：[1, 2, 3]    -> 两两间距集合 vs = {1, 2}
//   交集 hs ∩ vs = {1, 2} -> 最大边长 ans = 2 -> 最大面积 = 2 * 2 = 4
//
// 【复杂度分析】
// 时间复杂度：O(h^2 + v^2)，h、v 分别为水平与垂直栅栏数量，枚举所有间距并求交集。
// 空间复杂度：O(h^2 + v^2)，哈希集合存储所有可能间距。
// ============================================================================

use std::collections::HashSet;

impl Solution {
    pub fn maximize_square_area(m: i32, n: i32, h_fences: Vec<i32>, v_fences: Vec<i32>) -> i32 {
        fn calc(mut nums: Vec<i32>, k: i32) -> HashSet<i32> {
            // 补上外围边界 1 和 k 并排序
            nums.push(k);
            nums.push(1);
            nums.sort_unstable();
            let mut s = HashSet::new();
            let len = nums.len();
            for i in 0..len {
                for j in 0..i {
                    // 枚举所有两两栅栏间距存入哈希集合
                    s.insert(nums[i] - nums[j]);
                }
            }
            s
        }

        let hs = calc(h_fences, m);
        let vs = calc(v_fences, n);

        let mut ans = 0i64;
        for &h in hs.iter() {
            // 在水平与垂直间距交集中寻找最大边长
            if vs.contains(&h) {
                ans = ans.max(h as i64);
            }
        }

        if ans > 0 {
            let modv = 1_000_000_007i64;
            ((ans * ans) % modv) as i32
        } else {
            -1
        }
    }
}
