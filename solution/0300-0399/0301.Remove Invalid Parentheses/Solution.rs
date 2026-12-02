// ============================================================================
// 301. 删除无效的括号 - 方法一：最少删除配额预处理 + DFS 剪枝
//
// 【算法思路】
// 为了只保留「删除最少括号」后的合法字符串，先线性扫描一遍字符串 s，统计出最少必须删除的左括号数量 l 和右括号数量 r（遇到 '(' 则 l++；遇到 ')' 若 l > 0 则配对抵消 l--，否则无法配对 r++）。
// 随后使用 dfs(i, l, r, lcnt, rcnt, t) 枚举每个位置删或不删：l、r 为剩余待删除额度，lcnt、rcnt 为已保留前缀中的左右括号数。
// 剪枝条件：若剩余字符数 (n - i) 小于仍需删除的总数 (l + r)，或已出现右括号多于左括号 (lcnt < rcnt)，直接剪枝返回。利用哈希集合 ans 对合法结果去重。
//
// 【图示推演】
// 示例：s = 「()())()」
// 预处理配额：扫描后得 l = 0（无多余左括号）, r = 1（需删 1 个右括号）
// DFS 枚举删除哪一个 ')'：
//   删下标 2 的 ')' -> 得 「(())()」（合法，收录）
//   删下标 3 或 4 的 ')' -> 均得 「()()()」（去重后收录一次）
// 最终返回 [「(())()」, 「()()()」]
//
// 【复杂度分析】
// - 时间复杂度：O(n * 2^n)，长度为 n 的字符串至多有 2^n 种删除子序列，每次收集合法串复制耗时 O(n)。
// - 空间复杂度：O(n)（不计结果集），递归深度及临时构造串长度为 O(n)。
//
// 【语言实现说明】
// Rust 版本使用可变字节缓冲 t: &mut Vec<u8> 配合 push╱pop 原地回溯，仅在到达终点且合法时才克隆构造 String。
// ============================================================================

use std::collections::HashSet;

impl Solution {
    pub fn remove_invalid_parentheses(s: String) -> Vec<String> {
        let s = s.into_bytes();
        let mut l = 0;
        let mut r = 0;
        for &c in &s {
            if c == b'(' {
                l += 1;
            // 预处理确定必须删除的左、右括号最少数量 l 和 r
            } else if c == b')' {
                if l > 0 {
                    l -= 1;
                } else {
                    r += 1;
                }
            }
        }
        let mut ans = HashSet::new();

        fn dfs(
            s: &[u8],
            i: usize,
            l: usize,
            r: usize,
            lcnt: usize,
            rcnt: usize,
            t: &mut Vec<u8>,
            ans: &mut HashSet<String>,
        ) {
            let n = s.len();
            if i == n {
                if l == 0 && r == 0 {
                    ans.insert(String::from_utf8(t.clone()).unwrap());
                }
                return;
            }
            // 剪枝：剩余长度小于待删总数或已出现 lcnt < rcnt
            if n - i < l + r || lcnt < rcnt {
                return;
            }
            let c = s[i];
            // 若仍有相应删除配额，分支尝试删除当前左括号或右括号
            if c == b'(' && l > 0 {
                dfs(s, i + 1, l - 1, r, lcnt, rcnt, t, ans);
            }
            if c == b')' && r > 0 {
                dfs(s, i + 1, l, r - 1, lcnt, rcnt, t, ans);
            }
            let x = if c == b'(' { 1 } else { 0 };
            let y = if c == b')' { 1 } else { 0 };
            // 压入当前字符递归搜索，回溯时弹出恢复缓冲 t
            t.push(c);
            dfs(s, i + 1, l, r, lcnt + x, rcnt + y, t, ans);
            t.pop();
        }

        dfs(&s, 0, l, r, 0, 0, &mut Vec::new(), &mut ans);
        ans.into_iter().collect()
    }
}
