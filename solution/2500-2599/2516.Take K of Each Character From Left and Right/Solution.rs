// ============================================================================
// 2516. 每种字符至少取 K 个 - 方法一：逆向思维 + 滑动窗口
// 【算法思路】
// 从字符串左右两端各取一段，等价于在中间保留一段连续子串（滑动窗口），使得窗口外剩余的 a、b、c 每种字符数量都至少为 k。
// 先统计全串各字符频次 cnt，若任意字符总数小于 k 则直接返回 -1。
// 随后用双指针 j、i 维护中间保留窗口：右指针 i 每向右扩展一个字符 c，就令窗口外剩余计数 cnt[c] 减 1；若 cnt[c] < k，则不断右移左指针 j 并将 s[j] 放回窗口外（cnt[s[j]] 加 1）直到合法。记录最大合法窗口长度 mx，最终最少取走字符数为 n - mx。
// 【图示推演】
// 以 s = 「aabaaaacaabc」, k = 2 为例（n = 12，总计 a:8, b:2, c:2）：
//   目标：找最长中间窗口，使窗口外 a>=2, b>=2, c>=2（即窗口内最多含 a:6, b:0, c:0）。
//   最长合法窗口为 s[3..6] = 「aaaa」（长度 mx = 4），窗口外剩 a:4, b:2, c:2。
//   最少取走分钟数 = 12 - 4 = 8。
// 【复杂度分析】
// 时间复杂度：O(n)，左右指针各最多移动 n 次；空间复杂度：O(1)。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn take_characters(s: String, k: i32) -> i32 {
        let mut cnt: HashMap<char, i32> = HashMap::new();
        for c in s.chars() {
            *cnt.entry(c).or_insert(0) += 1;
        }

        // 若任意字符总数不足 k，无法满足条件直接返回 -1
        if "abc".chars().any(|c| cnt.get(&c).unwrap_or(&0) < &k) {
            return -1;
        }

        let mut mx = 0i32;
        let mut j = 0;
        let mut cs = s.chars().collect::<Vec<char>>();
        for i in 0..cs.len() {
            let c = cs[i];
            // 将 cs[i] 纳入中间窗口，窗口外剩余计数减 1
            *cnt.get_mut(&c).unwrap() -= 1;
            // 若窗口外该字符不足 k 个，右移左边界 j 将字符退回窗口外
            while cnt.get(&c).unwrap() < &k {
                *cnt.get_mut(&cs[j]).unwrap() += 1;
                j += 1;
            }
            mx = mx.max(i as i32 - j as i32 + 1);
        }
        cs.len() as i32 - mx
    }
}
