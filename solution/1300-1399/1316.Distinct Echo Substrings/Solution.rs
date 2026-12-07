// ============================================================================
// 1316. 不同的循环子字符串 - 方法一：字符串哈希
// 【题目描述】
// 给你一个字符串 text ，请你返回满足下述条件的 不同 非空子字符串的数目：
//
// - 可以写成某个字符串与其自身相连接的形式（即，可以写为 a + a，其中 a 是某个字符串）。
//
// 例如，abcabc 就是 abc 和它自身连接形成的。
//
// 示例 1：
//
// 输入：text = "abcabcabc"
// 输出：3
// 解释：3 个子字符串分别为 "abcabc"，"bcabca" 和 "cabcab" 。
//
// 示例 2：
//
// 输入：text = "leetcodeleetcode"
// 输出：2
// 解释：2 个子字符串为 "ee" 和 "leetcodeleetcode" 。
//
// 提示：
//
// - 1 <= text.length <= 2000
//
// - text 只包含小写英文字母。
//
// 【算法思路】
// 将字符串看作 base = 131 进制数，预处理前缀哈希数组 h 与基数幂数组 p，从而在 O(1) 时间内计算任意子串 text[l..r] 的哈希值。
// 枚举所有长度为偶数的子串 [i, j]，将其平分为左右两半 [i, k] 与 [k+1, j]，若两半哈希值相等则说明构成形如 a + a 的循环子串，将哈希值存入集合去重，最终集合大小即为答案。
// 【图示推演】
// 示例：text = 「abcabcabc」
// 子串 [0..5] = 「abcabc」，中点 k = 2：
//   左半 [0..2] = 「abc」 -> hash(1, 3)
//   右半 [3..5] = 「abc」 -> hash(4, 6)
//   两半哈希相等 -> 加入集合 vis；遍历所有偶数区间后 |vis| = 3
// 【复杂度分析】
// 时间复杂度：O(n^2)，预处理 O(n)，枚举所有偶数长度子串并 O(1) 比较哈希共 O(n^2)。
// 空间复杂度：O(n^2)，最坏情况下哈希集合 vis 最多存储 O(n^2) 个不同循环子串的哈希值。
// ============================================================================

use std::collections::HashSet;

const BASE: u64 = 131;

impl Solution {
    #[allow(dead_code)]
    pub fn distinct_echo_substrings(text: String) -> i32 {
        let n = text.len();
        let mut vis: HashSet<u64> = HashSet::new();
        let mut base_vec: Vec<u64> = vec![1; n + 1];
        let mut hash_vec: Vec<u64> = vec![0; n + 1];

        // Initialize the base vector & hash vector
        for i in 0..n {
            let cur_char = ((text.chars().nth(i).unwrap() as u8) - ('a' as u8) + 1) as u64;
            // Update base vector
            base_vec[i + 1] = base_vec[i] * BASE;
            // Update hash vector
            // 预处理前缀哈希数组与基数幂数组
            hash_vec[i + 1] = hash_vec[i] * BASE + cur_char;
        }

        // Traverse the text to find the result pair, using rolling hash
        for i in 0..n - 1 {
            for j in i + 1..n {
                // Prevent overflow
                let k = i + (j - i) / 2;
                // O(1) 分别计算左右两半子串的哈希值
                let left = Self::get_hash(i + 1, k + 1, &base_vec, &hash_vec);
                let right = Self::get_hash(k + 2, j + 1, &base_vec, &hash_vec);
                // 两半哈希相等时将哈希值加入集合去重
                if left == right {
                    vis.insert(left);
                }
            }
        }

        vis.len() as i32
    }

    #[allow(dead_code)]
    fn get_hash(start: usize, end: usize, base_vec: &Vec<u64>, hash_vec: &Vec<u64>) -> u64 {
        // 利用前缀哈希差计算区间 [start, end] 的哈希值
        hash_vec[end] - hash_vec[start - 1] * base_vec[end - start + 1]
    }
}
