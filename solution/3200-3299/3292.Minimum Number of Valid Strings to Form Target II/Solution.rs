// ============================================================================
// 3292. 形成目标字符串需要的最少字符串数 II - 方法一：字符串哈希 + 二分查找 + 贪心
// 【题目描述】
// 给你一个字符串数组 words 和一个字符串 target。
//
// 如果字符串 x 是 words 中 任意 字符串的 前缀，则认为 x 是一个 有效 字符串。
//
// 现计划通过 连接 有效字符串形成 target ，请你计算并返回需要连接的 最少 字符串数量。如果无法通过这种方式形成 target，则返回 -1。
//
// 示例 1：
//
// 输入： words = ["abc","aaaaa","bcdef"], target = "aabcdabc"
//
// 输出： 3
//
// 解释：
//
// target 字符串可以通过连接以下有效字符串形成：
//
// - words[1] 的长度为 2 的前缀，即 "aa"。
//
// - words[2] 的长度为 3 的前缀，即 "bcd"。
//
// - words[0] 的长度为 3 的前缀，即 "abc"。
//
// 示例 2：
//
// 输入： words = ["abababab","ab"], target = "ababaababa"
//
// 输出： 2
//
// 解释：
//
// target 字符串可以通过连接以下有效字符串形成：
//
// - words[0] 的长度为 5 的前缀，即 "ababa"。
//
// - words[0] 的长度为 5 的前缀，即 "ababa"。
//
// 示例 3：
//
// 输入： words = ["abcdef"], target = "xyz"
//
// 输出： -1
//
// 提示：
//
// - 1 <= words.length <= 100
//
// - 1 <= words[i].length <= 5 * 10^4
//
// - 输入确保 sum(words[i].length) <= 10^5.
//
// - words[i] 只包含小写英文字母。
//
// - 1 <= target.length <= 5 * 10^4
//
// - target 只包含小写英文字母。
//
// 【算法思路】
// 数据规模扩大至 5*10^4，O(n^2) 的字典树 DP 会超时。预处理 target 的前缀滚动哈希，并将 words 所有前缀的哈希值按长度分组存入哈希集合数组 s[len]。
// 对每个起点 i，能匹配的最长有效前缀长度 dist 具有单调性，可通过二分查找 O(log m) 求出；随后问题转化为「跳跃游戏 II」：维护当前段边界 last 与最远可达位置 mx，到达 last 时贪心步数加一并推进边界。
// 【图示推演】
// target = 「aabcdabc」, n = 8
// 二分求各位置最长匹配 dist: i=0 -> dist=2 (可达 2), i=2 -> dist=3 (可达 5), i=5 -> dist=3 (可达 8)
// 跳跃过程: last=0, mx=0 -> i=0: mx=2, i==last -> last=2, ans=1
//           i=2: mx=5, i==last -> last=5, ans=2 -> i=5: mx=8, i==last -> last=8, ans=3
// 【复杂度分析】
// 时间复杂度：O(L + n log m)，其中 L 为 words 总长度，n = len(target)，m 为 words 中最长单词长度。
// 空间复杂度：O(L + n)，用于存储前缀哈希集合与 target 的哈希数组。
// ============================================================================

use std::cmp::max;
use std::collections::HashSet;

struct Hashing {
    p: Vec<i64>,
    h: Vec<i64>,
    base: i64,
    modv: i64,
}

impl Hashing {
    fn new(word: &str, base: i64, modv: i64) -> Self {
        let n = word.len();
        let mut p = vec![0; n + 1];
        let mut h = vec![0; n + 1];
        let bytes = word.as_bytes();
        p[0] = 1;
        for i in 1..=n {
            p[i] = p[i - 1] * base % modv;
            h[i] = (h[i - 1] * base + bytes[i - 1] as i64) % modv;
        }
        Self { p, h, base, modv }
    }

    // O(1) 计算 1-indexed 区间 [l, r] 的子串哈希值（处理负数取模）
    fn query(&self, l: usize, r: usize) -> i64 {
        let mut res = self.h[r] - self.h[l - 1] * self.p[r - l + 1] % self.modv;
        if res < 0 {
            res += self.modv;
        }
        res % self.modv
    }
}

impl Solution {
    pub fn min_valid_strings(words: Vec<String>, target: String) -> i32 {
        let base = 13331;
        let modv = 998_244_353;
        let hashing = Hashing::new(&target, base, modv);
        let m = words.iter().map(|w| w.len()).max().unwrap_or(0);
        let mut s: Vec<HashSet<i64>> = vec![HashSet::new(); m + 1];

        // 按前缀长度分组插入 words 所有前缀的哈希值
        for w in &words {
            let mut h = 0i64;
            for (j, &b) in w.as_bytes().iter().enumerate() {
                h = (h * base + b as i64) % modv;
                s[j + 1].insert(h);
            }
        }

        let n = target.len();
        let bytes = target.as_bytes();
        let mut ans = 0;
        let mut last = 0;
        let mut mx = 0;

        // 二分查找从位置 i 出发的最长有效前缀长度
        let f = |i: usize, n: usize, m: usize, s: &Vec<HashSet<i64>>, hashing: &Hashing| -> usize {
            let mut l = 0;
            let mut r = std::cmp::min(n - i, m);
            while l < r {
                let mid = (l + r + 1) >> 1;
                let sub = hashing.query(i + 1, i + mid);
                if s[mid].contains(&sub) {
                    l = mid;
                } else {
                    r = mid - 1;
                }
            }
            l
        };

        for i in 0..n {
            let dist = f(i, n, m, &s, &hashing);
            mx = max(mx, i + dist);
            // 贪心跳跃：到达当前边界 last 时开启新段，若 mx == i 则无法继续返回 -1
            if i == last {
                if i == mx {
                    return -1;
                }
                last = mx;
                ans += 1;
            }
        }

        ans
    }
}
