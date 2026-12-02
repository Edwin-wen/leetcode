// ============================================================================
// 2333. 最小差值平方和 - 方法一：贪心 + 桶计数
// 【算法思路】
// 对 nums1 或 nums2 的任意一次 ±1 操作均可使对应位置的绝对差值 d[i] = |nums1[i] - nums2[i]| 减 1，故可将总操作预算合并为 k = k1 + k2。
// 若所有绝对差值之和 s <= k，可直接全部归零返回 0。否则用计数数组 cnt 统计每个差值出现的次数（值域 <= 10^5）。
// 因平方函数严格凸，优先削减最大差值收益最高：从最大差值 mx 向下扫描，每次最多将 take = min(cnt[v], k) 个 v 降为 v - 1，预算耗尽即停，最后累加 v^2 * cnt[v]。
// 【图示推演】
// nums1 = [1,4,10,12], nums2 = [5,8,6,9], k = 1+1 = 2
// 差值 = [4, 4, 4, 3] -> cnt[4]=3, cnt[3]=1, mx=4
// v=4: take = min(3, 2) = 2 -> cnt[4]=1, cnt[3]=3, k=0 停止
// 平方和 = 1 * 4^2 + 3 * 3^2 = 16 + 27 = 43
// 【复杂度分析】
// 时间复杂度：O(n + M)，n 为数组长度，M = max|nums1[i] - nums2[i]| <= 10^5。
// 空间复杂度：O(M)，桶计数数组占用 O(M) 空间。
// ============================================================================

impl Solution {
    pub fn min_sum_square_diff(nums1: Vec<i32>, nums2: Vec<i32>, k1: i32, k2: i32) -> i64 {
        let mut k = i64::from(k1) + i64::from(k2);
        let mut s = 0i64;
        let mut cnt = [0i32; 100_001];
        let mut mx = 0usize;
        for (a, b) in nums1.iter().zip(&nums2) {
            let v = (a - b).unsigned_abs() as usize;
            cnt[v] += 1;
            s += v as i64;
            mx = mx.max(v);
        }
        // 总差值和不超过预算 k 时可直接全部归零
        if s <= k {
            return 0;
        }
        for v in (1..=mx).rev() {
            if k == 0 {
                break;
            }
            if cnt[v] == 0 {
                continue;
            }
            // 贪心削减最大差值层，尽量将 v 降为 v-1
            let take = i64::from(cnt[v]).min(k) as i32;
            k -= i64::from(take);
            cnt[v] -= take;
            cnt[v - 1] += take;
        }
        cnt[..=mx]
            .iter()
            .enumerate()
            .map(|(v, &c)| {
                let v = v as i64;
                // 以 i64 计算并累加最终差值平方和
                v * v * i64::from(c)
            })
            .sum()
    }
}
