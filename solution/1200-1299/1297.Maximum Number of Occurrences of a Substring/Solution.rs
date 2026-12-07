// ============================================================================
// 1297. 子串的最大出现次数 - 方法一：哈希表 + 枚举
// 【题目描述】
// 给你一个字符串 s ，请你返回满足以下条件且出现次数最大的 任意 子串的出现次数：
//
// - 子串中不同字母的数目必须小于等于 maxLetters 。
//
// - 子串的长度必须大于等于 minSize 且小于等于 maxSize 。
//
// 示例 1：
//
// 输入：s = "aababcaab", maxLetters = 2, minSize = 3, maxSize = 4
// 输出：2
// 解释：子串 "aab" 在原字符串中出现了 2 次。
// 它满足所有的要求：2 个不同的字母，长度为 3 （在 minSize 和 maxSize 范围内）。
//
// 示例 2：
//
// 输入：s = "aaaa", maxLetters = 1, minSize = 3, maxSize = 3
// 输出：2
// 解释：子串 "aaa" 在原字符串中出现了 2 次，且它们有重叠部分。
//
// 示例 3：
//
// 输入：s = "aabcabcab", maxLetters = 2, minSize = 2, maxSize = 3
// 输出：3
//
// 示例 4：
//
// 输入：s = "abcde", maxLetters = 2, minSize = 3, maxSize = 3
// 输出：0
//
// 提示：
//
// - 1 <= s.length <= 10^5
//
// - 1 <= maxLetters <= 26
//
// - 1 <= minSize <= maxSize <= min(26, s.length)
//
// - s 只包含小写英文字母。
//
// 【算法思路】
// 若一个更长的合法子串出现了 t 次，则其长度为 minSize 的前缀子串必然也至少出现 t 次，且不同字母数不超过原串。
// 因此无需枚举 maxSize，只需枚举所有长度为 minSize 的子串，用集合判断不同字母数是否 <= maxLetters，并用哈希表统计合法子串出现次数的最大值。
// 【图示推演】
// 示例: s = 「aababcaab」, maxLetters = 2, minSize = 3
// i=0: t=「aab」 -> 字母集{a,b}(2<=2) -> cnt[「aab」]=1, ans=1
// i=1: t=「aba」 -> 字母集{a,b}(2<=2) -> cnt[「aba」]=1, ans=1
// i=2: t=「bab」 -> 字母集{a,b}(2<=2) -> cnt[「bab」]=1, ans=1
// i=3: t=「abc」 -> 字母集{a,b,c}(3>2) -> 跳过
// i=6: t=「aab」 -> 字母集{a,b}(2<=2) -> cnt[「aab」]=2, ans=2
// 最终返回 ans = 2
// 【复杂度分析】
// 时间复杂度：O(n * minSize)，共枚举约 n 个长度为 minSize 的子串。
// 空间复杂度：O(n * minSize)，哈希表存储合法子串。
// ============================================================================

use std::collections::{HashMap, HashSet};

impl Solution {
    pub fn max_freq(s: String, max_letters: i32, min_size: i32, _max_size: i32) -> i32 {
        let n = s.len();
        let m = min_size as usize;
        let max_letters = max_letters as usize;
        let bytes = s.as_bytes();
        let mut cnt: HashMap<&[u8], i32> = HashMap::new();
        let mut ans = 0;

        // 枚举所有长度为 minSize 的字节切片窗口
        for i in 0..=n - m {
            let t = &bytes[i..i + m];

            let mut set = HashSet::new();
            for &c in t {
                set.insert(c);
                if set.len() > max_letters {
                    // 不同字母数超过上限时提前剪枝退出
                    break;
                }
            }
            if set.len() <= max_letters {
                let v = cnt.entry(t).or_insert(0);
                // 合法子串计数加一并更新最大出现次数
                *v += 1;
                ans = ans.max(*v);
            }
        }

        ans
    }
}
