// ============================================================================
// 2800. 包含三个字符串的最短字符串 - 方法一：枚举
//
// 【算法思路】
// 三个字符串共有 3! = 6 种排列顺序。枚举每种排列 (s[i], s[j], s[k])，依次调用合并函数 f(f(s[i], s[j]), s[k]) 得到候选超串。
// 合并函数 f(s, t)：若其中一个串已包含另一个串，直接返回较长者；否则从大到小枚举重叠长度，找到 s 的后缀与 t 的前缀最长重合部分后拼接。
// 在所有 6 个候选串中，优先取长度最短者，长度相同时取字典序最小者。
//
// 【图示推演】
// a = 「abc」, b = 「bca」, c = 「aaa」
// 排列 (c, a, b):
//   f(「aaa」, 「abc」): 后缀「a」与前缀「a」重合 -> 「aaabc」
//   f(「aaabc」, 「bca」): 后缀「bc」与前缀「bc」重合 -> 「aaabca」 (长度 6)
// 其他排列最短长度均为 6 但字典序更大，故最优解为 「aaabca」
//
// 【复杂度分析】
// 时间复杂度 O(n^2)，空间复杂度 O(n)，其中 n 为三个字符串的最大长度。
// ============================================================================

impl Solution {
    fn f(s1: String, s2: String) -> String {
        if s1.contains(&s2) {
            return s1;
        }
        if s2.contains(&s1) {
            return s2;
        }
        // 枚举 s1 的后缀起始位置，寻找与 s2 前缀的最长重合
        for i in 0..s1.len() {
            let s = &s1[i..];
            if s2.starts_with(s) {
                let n = s.len();
                return s1 + &s2[n..];
            }
        }
        s1 + s2.as_str()
    }

    pub fn minimum_string(a: String, b: String, c: String) -> String {
        let s = [&a, &b, &c];
        let perm = [
            [0, 1, 2],
            [0, 2, 1],
            [1, 0, 2],
            [1, 2, 0],
            [2, 0, 1],
            [2, 1, 0],
        ];
        let mut ans = String::new();
        for [i, j, k] in perm.iter() {
            // 按当前排列顺序依次合并三个字符串
            let r = Self::f(Self::f(s[*i].clone(), s[*j].clone()), s[*k].clone());
            // 优先保留长度更短、长度相同时字典序更小的答案
            if ans == "" || r.len() < ans.len() || (r.len() == ans.len() && r < ans) {
                ans = r;
            }
        }
        ans
    }
}
