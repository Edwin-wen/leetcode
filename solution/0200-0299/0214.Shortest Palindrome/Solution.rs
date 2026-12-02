// ============================================================================
// 214. 最短回文串 - 方法一：双端滚动字符串哈希
//
// 【算法思路】
// 只能在字符串 s 前端添加字符使其变为回文串，为了使总长度最短，等价于找出 s 本身的最长回文前缀 s[0..idx-1]，再把剩余后缀 s[idx..n-1] 反转拼到 s 最前面。
// 正序扫描 s[0..i]，同步维护两个 base 进制滚动哈希：prefix 按从左到右把 s[i] 追加在低位，suffix 按从右到左把 s[i] 乘以 base^i 加在高位。
// 当 prefix == suffix 时说明 s[0..i] 正读反读哈希一致（极大概率为回文前缀），更新最长回文前缀长度 idx = i + 1。
//
// 【图示推演】
// 例：s = 「aacecaaa」
//   正反同步扫描前缀：
//     i=0 (「a」):       正序「a」 == 反序「a」 -> idx = 1
//     i=1 (「aa」):      正序「aa」 == 反序「aa」 -> idx = 2
//     i=2..5:          正反哈希不等，保持 idx = 2
//     i=6 (「aacecaa」): 正序 == 反序 -> idx = 7 (最长回文前缀长度 7)
//   剩余后缀 s[7..] = 「a」，反转后拼到前面得 「a」 + 「aacecaaa」 = 「aaacecaaa」
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次线性遍历计算滚动哈希并构造答案。
// 空间复杂度：O(1) 辅助空间（不含返回字符串）。
//
// 【语言实现说明】
// Rust 版本利用 u64 自然计算（注意此处按偏移映射后做无取模或进制哈希），逻辑与滚动双端哈希一致。
// ============================================================================

impl Solution {
    pub fn shortest_palindrome(s: String) -> String {
        let base = 131;
        let (mut idx, mut prefix, mut suffix, mut mul) = (0, 0, 0, 1);
        for (i, c) in s.chars().enumerate() {
            let t = (c as u64) - ('0' as u64) + 1;
            // 计算前缀正向哈希，新字符放在低位
            prefix = prefix * base + t;
            // 计算前缀反向哈希，新字符乘以 mul 放在高位
            suffix = suffix + t * mul;
            mul *= base;
            // 正反哈希相等时更新最长回文前缀边界
            if prefix == suffix {
                idx = i + 1;
            }
        }
        if idx == s.len() {
            s
        } else {
            // 反转 idx 之后的剩余后缀并拼到 s 前端
            let x: String = (&s[idx..]).chars().rev().collect();
            String::from(x + &s)
        }
    }
}
