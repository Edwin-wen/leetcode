// ============================================================================
// 3445. 奇偶频次间的最大差值 II - 方法一：枚举字符对 + 滑动窗口 + 前缀状态压缩
//
// 【题目描述】
// 给你一个字符串 s 和一个整数 k 。请你找出 s 的子字符串 subs 中两个字符的出现频次之间的 最大 差值，freq[a] - freq[b] ，其中：
//
// - subs 的长度 至少 为 k 。
//
// - 字符 a 在 subs 中出现奇数次。
//
// - 字符 b 在 subs 中出现非 0 偶数次。
//
// 返回 最大 差值。
//
// 注意 ，subs 可以包含超过 2 个 互不相同 的字符。
//
// 子字符串 是字符串中的一个连续字符序列。
//
// 示例 1：
//
// 输入：s = "12233", k = 4
//
// 输出：-1
//
// 解释：
//
// 对于子字符串 "12233" ，'1' 的出现次数是 1 ，'3' 的出现次数是 2 。差值是 1 - 2 = -1 。
//
// 示例 2：
//
// 输入：s = "1122211", k = 3
//
// 输出：1
//
// 解释：
//
// 对于子字符串 "11222" ，'2' 的出现次数是 3 ，'1' 的出现次数是 2 。差值是 3 - 2 = 1 。
//
// 示例 3：
//
// 输入：s = "110", k = 3
//
// 输出：-1
//
// 提示：
//
// - 3 <= s.length <= 3 * 10^4
//
// - s 仅由数字 '0' 到 '4' 组成。
//
// - 输入保证至少存在一个子字符串是由一个出现奇数次的字符和一个出现偶数次的字符组成。
//
// - 1 <= k <= s.length
//
// 【算法思路】
// 字符集仅为 '0'..'4'，枚举所有 20 种不同字符对 (a, b)，目标是找长度 >= k 的子串使 a 出现奇数次、b 出现非零偶数次，并最大化 (curA - preA) - (curB - preB) = (curA - curB) - (preA - preB)。
// 用二维数组 t[2][2] 记录满足条件的合法左边界前缀中，各奇偶组合 (preA & 1, preB & 1) 对应的最小 preA - preB。
// 右指针 r 推进时，只要窗口长度 r - l >= k 且窗口内 b 至少出现 2 次（curB - preB >= 2），就右移 l 并将该前缀状态纳入 t；随后用 (curA - curB) - t[(curA & 1) ^ 1][curB & 1] 更新答案（a 奇偶不同、b 奇偶相同）。
//
// 【图示推演】
// 子串 [l+1, r] 频次差分解:
//   freq[a] = curA - preA (需为奇 -> preA 与 curA 奇偶相反)
//   freq[b] = curB - preB (需为正偶 -> preB 与 curB 奇偶相同且 curB - preB >= 2)
//   目标: max((curA - curB) - min(preA - preB))
//   通过 t[preA & 1][preB & 1] O(1) 查询合法最小前缀差。
//
// 【复杂度分析】
// 时间复杂度：O(|Σ|^2 * n)，其中 |Σ| = 5，枚举 20 对字符各线性扫描一次。
// 空间复杂度：O(1)，仅使用 2x2 状态表与常数个计数变量。
// ============================================================================

use std::cmp::{max, min};
use std::i32::{MAX, MIN};

impl Solution {
    pub fn max_difference(S: String, k: i32) -> i32 {
        let s: Vec<usize> = S
            .chars()
            .map(|c| c.to_digit(10).unwrap() as usize)
            .collect();
        let k = k as usize;
        let mut ans = MIN;

        // 枚举目标奇数频次字符 a 与目标偶数频次字符 b
        for a in 0..5 {
            for b in 0..5 {
                if a == b {
                    continue;
                }

                let mut curA = 0;
                let mut curB = 0;
                let mut preA = 0;
                let mut preB = 0;
                let mut t = [[MAX; 2]; 2];
                let mut l: isize = -1;

                for (r, &x) in s.iter().enumerate() {
                    // 当窗口长度 >= k 且 b 出现至少 2 次时，将合法前缀纳入状态表 t
                    curA += (x == a) as i32;
                    curB += (x == b) as i32;

                    while (r as isize - l) as usize >= k && curB - preB >= 2 {
                        let i = (preA & 1) as usize;
                        let j = (preB & 1) as usize;
                        t[i][j] = min(t[i][j], preA - preB);
                        l += 1;
                        if l >= 0 {
                            preA += (s[l as usize] == a) as i32;
                            preB += (s[l as usize] == b) as i32;
                        }
                    }

                    // 查询互补奇偶状态的最小前缀差并更新最大频次差
                    let i = (curA & 1 ^ 1) as usize;
                    let j = (curB & 1) as usize;
                    if t[i][j] != MAX {
                        ans = max(ans, curA - curB - t[i][j]);
                    }
                }
            }
        }

        ans
    }
}
