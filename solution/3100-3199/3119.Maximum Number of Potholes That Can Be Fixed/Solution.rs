// ============================================================================
// 3119. 最大数量的可修复坑洼 - 方法一：计数 + 贪心
// 【算法思路】
// 修复连续 k 个坑洼的代价为 k + 1，单位预算可修复的坑洼数为 k / (k + 1)，随 k 增大而严格递增，因此应优先修复更长的连续坑洼段。
// 在 road 末尾追加哨兵 '.' 后一次遍历统计各长度 k 的连续坑洼段数 cnt[k]。
// 从最大长度 k = n - 1 向下贪心：当前预算最多可完整修复 t = min(budget / (k + 1), cnt[k]) 段，累加 t * k 到答案并扣除预算；剩余未修的 cnt[k] - t 段可降级视为长度 k - 1 的段（舍弃 1 个坑）并入 cnt[k - 1]，供后续较小预算继续利用。
// 【图示推演】
// 示例：road = 「..xxxxx」, budget = 4
// 统计连续坑洼：cnt[5] = 1（其余为 0）
// k = 5: t = min(4╱6, 1) = 0 -> 降级 cnt[4] += 1
// k = 4: t = min(4╱5, 1) = 0 -> 降级 cnt[3] += 1
// k = 3: t = min(4╱4, 1) = 1 -> ans += 3, budget = 0，结束返回 3。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 road 的长度，统计与贪心各扫描一次。
// 空间复杂度：O(n)，用于存储各长度连续坑洼段数的计数数组 cnt。
// ============================================================================

impl Solution {
    pub fn max_potholes(road: String, budget: i32) -> i32 {
        let mut cs: Vec<char> = road.chars().collect();
        // 末尾追加哨兵 '.'，确保最后一段连续坑洼能被统计
        cs.push('.');
        let n = cs.len();
        let mut cnt: Vec<i32> = vec![0; n];
        let mut k = 0;

        for c in cs.iter() {
            if *c == 'x' {
                k += 1;
            } else if k > 0 {
                cnt[k] += 1;
                k = 0;
            }
        }

        let mut ans = 0;
        let mut budget = budget;

        for k in (1..n).rev() {
            if budget == 0 {
                break;
            }
            // 优先完整修复长度最大的连续坑洼段
            let t = std::cmp::min(budget / ((k as i32) + 1), cnt[k]);
            ans += t * (k as i32);
            budget -= t * ((k as i32) + 1);
            // 未能完整修复的段降级并入长度 k - 1，便于剩余预算部分修复
            cnt[k - 1] += cnt[k] - t;
        }

        ans
    }
}
