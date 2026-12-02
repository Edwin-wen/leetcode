// ============================================================================
// 2528. 最大化城市的最小电量 - 方法一：二分答案 + 差分数组 + 贪心
// 【算法思路】
// 先用差分数组 d 和前缀和 s 预处理出每座城市的初始电量 s[i]（城市 i 的供电站覆盖区间 [max(0, i-r), min(n-1, i+r)]）。
// 最小电量具有单调性，因此二分目标最小电量 x。验证 check(x, k) 时从左到右扫描城市，用差分数组维护新建供电站的增量 t：若当前城市电量 s[i] + t < x，则缺口 dist = x - (s[i] + t)；若剩余预算 k < dist 则不可行，否则贪心地将这 dist 座新电站全部建在能覆盖 i 的最右位置 j = min(i + r, n - 1)，从而最大化惠及后续城市，并用差分数组记录其覆盖区间增量。
// 【图示推演】
// 以 stations = [1, 2, 4, 5, 0], r = 1, k = 2 为例：
//   初始电量 s = [3, 7, 11, 9, 5]
//   检验 x = 5：i=0 时 s[0]=3 < 5，缺口 dist=2，建在 j=min(0+1,4)=1（覆盖 [0,2]）
//   更新后电量 [5, 9, 13, 9, 5]，均 >= 5 且消耗 k=2 -> x=5 可行；x=6 需补建 3 座 > k -> 返回 5。
// 【复杂度分析】
// 时间复杂度：O(n log M)，M 为电量的二分上界；空间复杂度：O(n)。
// ============================================================================

impl Solution {
    pub fn max_power(stations: Vec<i32>, r: i32, k: i32) -> i64 {
        let n = stations.len();
        let mut d = vec![0i64; n + 2];
        for i in 0..n {
            let left = i.saturating_sub(r as usize);
            let right = (i + r as usize).min(n - 1);
            // 用差分数组统计每座城市供电站的初始覆盖区间
            d[left] += stations[i] as i64;
            d[right + 1] -= stations[i] as i64;
        }

        let mut s = vec![0i64; n + 1];
        s[0] = d[0];
        for i in 1..=n {
            s[i] = s[i - 1] + d[i];
        }

        let check = |x: i64, mut k: i64| -> bool {
            let mut d = vec![0i64; n + 2];
            let mut t = 0i64;
            for i in 0..n {
                t += d[i];
                // 计算当前城市 i 距离目标电量 x 的缺口 dist
                let dist = x - (s[i] + t);
                if dist > 0 {
                    if k < dist {
                        return false;
                    }
                    k -= dist;
                    // 贪心将新建电站建在能覆盖 i 的最右位置 j
                    let j = (i + r as usize).min(n - 1);
                    let left = j.saturating_sub(r as usize);
                    let right = (j + r as usize).min(n - 1);
                    d[left] += dist;
                    d[right + 1] -= dist;
                    t += dist;
                }
            }
            true
        };

        let (mut left, mut right) = (0i64, 1_000_000_000_000i64);
        while left < right {
            // 二分上界（向上取整）寻找最大的可行最小电量
            let mid = (left + right + 1) >> 1;
            if check(mid, k as i64) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        left
    }
}
