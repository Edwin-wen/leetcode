// ============================================================================
// 3480. 删除一个冲突对后最大子数组数目 - 方法一：枚举 + 维护最小与次小值
// 【题目描述】
// 给你一个整数 n，表示一个包含从 1 到 n 按顺序排列的整数数组 nums。此外，给你一个二维数组 conflictingPairs，其中 conflictingPairs[i] = [a, b] 表示 a 和 b 形成一个冲突对。
//
// 从 conflictingPairs 中删除 恰好 一个元素。然后，计算数组 nums 中的非空子数组数量，这些子数组都不能同时包含任何剩余冲突对 [a, b] 中的 a 和 b。
//
// 返回删除 恰好 一个冲突对后可能得到的 最大 子数组数量。
//
// 子数组 是数组中一个连续的 非空 元素序列。
//
// 示例 1
//
// 输入： n = 4, conflictingPairs = [[2,3],[1,4]]
//
// 输出： 9
//
// 解释：
//
// - 从 conflictingPairs 中删除 [2, 3]。现在，conflictingPairs = [[1, 4]]。
//
// - 在 nums 中，存在 9 个子数组，其中 [1, 4] 不会一起出现。它们分别是 [1]，[2]，[3]，[4]，[1, 2]，[2, 3]，[3, 4]，[1, 2, 3] 和 [2, 3, 4]。
//
// - 删除 conflictingPairs 中一个元素后，能够得到的最大子数组数量是 9。
//
// 示例 2
//
// 输入： n = 5, conflictingPairs = [[1,2],[2,5],[3,5]]
//
// 输出： 12
//
// 解释：
//
// - 从 conflictingPairs 中删除 [1, 2]。现在，conflictingPairs = [[2, 5], [3, 5]]。
//
// - 在 nums 中，存在 12 个子数组，其中 [2, 5] 和 [3, 5] 不会同时出现。
//
// - 删除 conflictingPairs 中一个元素后，能够得到的最大子数组数量是 12。
//
// 提示：
//
// - 2 <= n <= 10^5
//
// - 1 <= conflictingPairs.length <= 2 * n
//
// - conflictingPairs[i].length == 2
//
// - 1 <= conflictingPairs[i][j] <= n
//
// - conflictingPairs[i][0] != conflictingPairs[i][1]
//
// 【算法思路】
// 将每个冲突对整理为 a < b 并按左端点分组存入 g[a]。倒序枚举子数组左端点 a（从 n 到 1），维护所有满足 x >= a 的冲突右端点的最小值 b1 和次小值 b2（初始均为 n + 1）。
// 不删除任何冲突对时，以 a 为左端点的合法子数组右端点不能触及 b1，因此贡献为 b1 - a，累加到基础答案 ans。
// 若删除恰好导致当前最小值 b1 的那个冲突对，则左端点 a 的右端点上界可放宽至次小值 b2，额外增加 b2 - b1 个合法子数组；将这些增量按 b1 累加到 cnt[b1]，最终答案为 ans + max(cnt)。
// 【图示推演】
// 以 n = 4, conflictingPairs = [[2,3], [1,4]] 为例（g[1]=[4], g[2]=[3]）：
//   初始：b1 = 5, b2 = 5, ans = 0, cnt = [0..0]
//   a=4: g[4]=[]  -> b1=5, b2=5 -> ans += 5-4=1, cnt[5]+=0
//   a=3: g[3]=[]  -> b1=5, b2=5 -> ans += 5-3=2 (ans=3)
//   a=2: g[2]=[3] -> b1=3, b2=5 -> ans += 3-2=1 (ans=4), cnt[3] += 5-3=2
//   a=1: g[1]=[4] -> b1=3, b2=4 -> ans += 3-1=2 (ans=6), cnt[3] += 4-3=1 (cnt[3]=3)
//   最大增量 add = cnt[3] = 3（删 [2,3]） -> 总答案 = 6 + 3 = 9。
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 m 为冲突对数量，倒序扫描每个位置与每条冲突对各一次。
// 空间复杂度：O(n + m)，用于存储按左端点分组的冲突列表 g 与增量数组 cnt。
// ============================================================================

impl Solution {
    pub fn max_subarrays(n: i32, conflicting_pairs: Vec<Vec<i32>>) -> i64 {
        let mut g: Vec<Vec<i32>> = vec![vec![]; (n + 1) as usize];
        for pair in conflicting_pairs {
            let mut a = pair[0];
            let mut b = pair[1];
            if a > b {
                std::mem::swap(&mut a, &mut b);
            }
            // 规范化冲突对为 a < b，按左端点分组
            g[a as usize].push(b);
        }

        let mut cnt: Vec<i64> = vec![0; (n + 2) as usize];
        let mut ans = 0i64;
        let mut add = 0i64;
        let mut b1 = n + 1;
        let mut b2 = n + 1;

        for a in (1..=n).rev() {
            for &b in &g[a as usize] {
                // 更新当前后缀中的最小右端点 b1 与次小右端点 b2
                if b < b1 {
                    b2 = b1;
                    b1 = b;
                } else if b < b2 {
                    b2 = b;
                }
            }
            ans += (b1 - a) as i64;
            // 统计删除 b1 对应冲突对后右端点放宽到 b2 的增量并更新最大增量
            cnt[b1 as usize] += (b2 - b1) as i64;
            add = std::cmp::max(add, cnt[b1 as usize]);
        }

        ans += add;
        ans
    }
}
