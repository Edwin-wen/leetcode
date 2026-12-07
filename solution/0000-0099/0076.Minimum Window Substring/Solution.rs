// ============================================================================
// 76. 最小覆盖子串 - 方法一：计数 + 双指针
//
// 【题目描述】
// 给定两个字符串 s 和 t，长度分别是 m 和 n，返回 s 中的 最短窗口 子串，使得该子串包含 t 中的每一个字符（包括重复字符）。如果没有这样的子串，返回空字符串 ""。
//
// 测试用例保证答案唯一。
//
// 示例 1：
//
// 输入：s = "ADOBECODEBANC", t = "ABC"
// 输出："BANC"
// 解释：最小覆盖子串 "BANC" 包含来自字符串 t 的 'A'、'B' 和 'C'。
//
// 示例 2：
//
// 输入：s = "a", t = "a"
// 输出："a"
// 解释：整个字符串 s 是最小覆盖子串。
//
// 示例 3:
//
// 输入: s = "a", t = "aa"
// 输出: ""
// 解释: t 中两个字符 'a' 均应包含在 s 的子串中，
// 因此没有符合条件的子字符串，返回空字符串。
//
// 提示：
//
// - m == s.length
//
// - n == t.length
//
// - 1 <= m, n <= 10^5
//
// - s 和 t 由英文字母组成
//
// 进阶：你能设计一个在 O(m + n) 时间内解决此问题的算法吗？
//
// 【算法思路】
// 用 need 统计目标串 t 各字符所需频次，用 window 统计当前滑动窗口内各字符频次，cnt 记录窗口中已满足 t 配额的字符总个数。
// 右指针 r 不断右移扩张窗口：每当 window[c] <= need[c] 时，说明该字符对覆盖 t 做了有效贡献，cnt 加 1。
// 一旦 cnt == t.length()，窗口已完全覆盖 t，尝试更新最短窗口 [k, k + mi)，并不断右移左指针 l 收缩至不再覆盖为止。
//
// 【图示推演】
// 以 s = 「ADOBECODEBANC」, t = 「ABC」 (n=3) 为例：
// 1. r 移到 5 ('C')：窗口 「ADOBEC」，cnt=3 -> 记录长度 6 (「ADOBEC」)
// 2. 收缩 l：移出 'A' 后 cnt=2，l 停在 1 ('D')
// 3. r 继续右移至 10 ('A')：窗口 「DOBECODEBA」，cnt=3；收缩 l 至 5 ('C') -> 窗口 「CODEBA」 长 6
// 4. r 移至 12 ('C')：收缩 l 至 9 ('B') -> 窗口 「BANC」 长 4 -> 最小覆盖子串为 「BANC」
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，左右指针各单调遍历字符串 s 一次；空间复杂度：O(|Σ|)，|Σ| 为字符集大小。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn min_window(s: String, t: String) -> String {
        let mut need: HashMap<char, usize> = HashMap::new();
        let mut window: HashMap<char, usize> = HashMap::new();
        // 用哈希表统计目标串 t 的各字符需求次数
        for c in t.chars() {
            *need.entry(c).or_insert(0) += 1;
        }
        let m = s.len();
        let n = t.len();
        let mut k = -1;
        let mut mi = m + 1;
        let mut cnt = 0;

        let s_bytes = s.as_bytes();
        let mut l = 0;
        for r in 0..m {
            let c = s_bytes[r] as char;
            *window.entry(c).or_insert(0) += 1;
            // 右移 r 纳入字符，未溢出配额则计数 cnt 加 1
            if window[&c] <= *need.get(&c).unwrap_or(&0) {
                cnt += 1;
            }
            // 窗口满足覆盖时更新最短起始位置 k 与长度 mi，并收缩左端
            while cnt == n {
                if r - l + 1 < mi {
                    mi = r - l + 1;
                    k = l as i32;
                }

                let c = s_bytes[l] as char;
                // 移除左端字符前检查是否为必要字符，若是则扣减 cnt
                if window[&c] <= *need.get(&c).unwrap_or(&0) {
                    cnt -= 1;
                }
                *window.entry(c).or_insert(0) -= 1;
                l += 1;
            }
        }
        if k < 0 {
            return String::new();
        }
        s[k as usize..(k as usize + mi)].to_string()
    }
}
