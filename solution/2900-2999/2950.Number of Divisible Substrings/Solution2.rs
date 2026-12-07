// ============================================================================
// 2950. 可整除子串的数量 - 方法二：哈希表 + 前缀和 + 枚举
//
// 【算法思路】
// 若子串元素和能被长度整除，则其平均值必为整数；又因每个字符映射值在 [1, 9] 内，平均值 i 只能取 1~9。
// 固定平均值 i 后，子串平均值为 i 等价于将每个元素减去 i 后子串和为 0。
// 因此枚举平均值 i，对减去 i 后的序列维护前缀和 s 与哈希表 cnt，累加历史相同前缀和的出现次数即可。
//
// 【图示推演】
// 以 word = 「bdh」 为例，映射值序列为 [1, 2, 3]：
//   枚举平均值 i=1: 差值 [0, 1, 2] -> 前缀和 [0, 0, 1, 3] -> 匹配 1 次 (「b」)
//   枚举平均值 i=2: 差值 [-1, 0, 1] -> 前缀和 [0, -1, -1, 0] -> 匹配 2 次 (「d」, 「bdh」)
//   枚举平均值 i=3: 差值 [-2, -1, 0] -> 前缀和 [0, -2, -3, -3] -> 匹配 1 次 (「h」)
//   其余 i=4..9 无匹配 -> 总计 4 个可整除子串
//
// 【复杂度分析】
// 时间复杂度：O(9n) = O(n)，枚举 9 种可能的平均值，每次线性扫描字符串。
// 空间复杂度：O(n)，哈希表最多存储 n + 1 个前缀和。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn count_divisible_substrings(word: String) -> i32 {
        let d = vec!["ab", "cde", "fgh", "ijk", "lmn", "opq", "rst", "uvw", "xyz"];
        let mut mp: Vec<usize> = vec![0; 26];
        for (i, s) in d.iter().enumerate() {
            for c in s.chars() {
                mp[(c as usize) - ('a' as usize)] = i + 1;
            }
        }
        let mut ans = 0;
        for i in 1..10 {
            // 枚举子串所有可能的整数平均值 i (1~9)
            let mut cnt: HashMap<i32, i32> = HashMap::new();
            cnt.insert(0, 1);
            let mut s = 0;
            for c in word.chars() {
                s += mp[(c as usize) - ('a' as usize)] as i32 - i as i32;
                // 将当前字符映射值减去 i，转化为统计和为 0 的子数组
                ans += cnt.get(&s).cloned().unwrap_or(0);
                // 累加相同前缀和的历史出现次数并更新哈希表
                *cnt.entry(s).or_insert(0) += 1;
            }
        }
        ans
    }
}
