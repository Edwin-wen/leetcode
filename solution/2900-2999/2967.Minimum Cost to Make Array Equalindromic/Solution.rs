// ============================================================================
// 2967. 使数组成为等数数组的最小代价 - 方法一：预处理 + 排序 + 二分查找
//
// 【算法思路】
// 将所有数变为同一个数 x 的总代价 sum(|nums[i] - x|) 在 x 取数组排序后的中位数时最小，且函数关于中位数单峰（凸函数）。
// 因此最优的目标回文数必在距离中位数最近的几个回文数之中。预先枚举半边 [1, 10^5] 构造所有奇偶长度回文数并排序存入数组 ps。
// 对 nums 排序取中位数 mid，在 ps 中二分定位 mid 附近位置 i，枚举 i - 1、i、i + 1 三个候选回文数计算代价取最小值。
//
// 【图示推演】
// 以 nums = [10, 12, 13, 14, 15] 为例：
//   排序后中位数 mid = nums[2] = 13
//   在回文表 ps 中二分查找 13 -> 邻近回文数为 11 和 22
//   代价 f(11) = |10-11|+|12-11|+|13-11|+|14-11|+|15-11| = 1+1+2+3+4 = 11
//   代价 f(22) = 12+10+9+8+7 = 46 -> 取较小值 11
//
// 【复杂度分析】
// 时间复杂度：O(n log n + log M)，排序 nums 需 O(n log n)，二分查找 O(log M)，计算邻近 3 个回文数代价 O(n)（预处理回文表均摊 O(1)）。
// 空间复杂度：O(M)，M = 2 * 10^5 为预处理回文数组 ps 的大小。
// ============================================================================

impl Solution {
    pub fn minimum_cost(nums: Vec<i32>) -> i64 {
        use std::cmp::min;
        use std::sync::Once;

        static INIT: Once = Once::new();
        static mut PS: Vec<i64> = Vec::new();

        INIT.call_once(|| {
            let mut ps_local = Vec::with_capacity(2 * 100_000);
            for i in 1..=100_000 {
                let s = i.to_string();

                let mut t1 = s.clone();
                t1 = t1.chars().rev().collect();
                // 构造偶数长度与奇数长度回文数并一次性初始化全局有序表
                ps_local.push(format!("{}{}", s, t1).parse::<i64>().unwrap());

                let mut t2 = s[0..s.len() - 1].to_string();
                t2 = t2.chars().rev().collect();
                ps_local.push(format!("{}{}", s, t2).parse::<i64>().unwrap());
            }
            ps_local.sort();
            unsafe {
                PS = ps_local;
            }
        });

        let mut nums = nums;
        nums.sort();

        let mid = nums[nums.len() / 2] as i64;

        let i = unsafe {
            // 在有序回文表中二分定位中位数的位置
            match PS.binary_search(&mid) {
                Ok(i) => i,
                Err(i) => i,
            }
        };

        let f = |x: i64| -> i64 { nums.iter().map(|&v| (v as i64 - x).abs()).sum() };

        let mut ans = i64::MAX;

        // 枚举中位数邻近的候选回文数并取最小操作代价
        for j in i.saturating_sub(1)..=(i + 1).min(2 * 100_000 - 1) {
            let x = unsafe { PS[j] };
            ans = min(ans, f(x));
        }

        ans
    }
}
