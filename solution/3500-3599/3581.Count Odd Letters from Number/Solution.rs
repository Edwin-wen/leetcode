// ============================================================================
// 3581. 计算数字中的奇数字母数量 - 方法一：模拟 + 位运算
//
// 【算法思路】
// 无需实际拼接字符串，只需维护一个 26 位的整数掩码 mask 记录每个小写字母出现次数的奇偶性。
// 不断取出 n 的个位数字 x，遍历其对应英文单词的每个字母 c，执行 mask ^= 1 << (c - 'a') 翻转对应比特位。
// 最终统计 mask 中二进制 1 的个数，即为出现奇数次的不同字母数量。
//
// 【图示推演】
// 以 n = 41 为例：
// x = 1 (「one」):  翻转 o, n, e -> 奇数集合 {o, n, e}
// x = 4 (「four」): 翻转 f, o, u, r -> o 抵消，奇数集合 {f, u, r, n, e}
// popcount(mask) = 5
//
// 【复杂度分析】
// 时间复杂度 O(log n)，空间复杂度 O(1)，其中 n 为输入整数。
// ============================================================================

impl Solution {
    pub fn count_odd_letters(mut n: i32) -> i32 {
        use std::collections::HashMap;

        let d: HashMap<i32, &str> = [
            (0, "zero"),
            (1, "one"),
            (2, "two"),
            (3, "three"),
            (4, "four"),
            (5, "five"),
            (6, "six"),
            (7, "seven"),
            (8, "eight"),
            (9, "nine"),
        ]
        .iter()
        .cloned()
        .collect();

        // mask 的第 k 位表示第 k 个小写字母出现次数的奇偶性
        let mut mask: u32 = 0;

        while n > 0 {
            let x = n % 10;
            n /= 10;
            if let Some(word) = d.get(&x) {
                for c in word.chars() {
                    let bit = 1 << (c as u8 - b'a');
                    // 用异或翻转当前字母对应的二进制位
                    mask ^= bit as u32;
                }
            }
        }

        // 统计二进制中 1 的个数，即出现奇数次的字母种数
        mask.count_ones() as i32
    }
}
