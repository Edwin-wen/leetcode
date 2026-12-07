// ============================================================================
// 1935. 可以输入的最大单词数 - 方法一：布尔数组标记 + 分词检查
//
// 【题目描述】
// 键盘出现了一些故障，有些字母键无法正常工作。而键盘上所有其他键都能够正常工作。
//
// 给你一个由若干单词组成的字符串 text ，单词间由单个空格组成（不含前导和尾随空格）；另有一个字符串 brokenLetters ，由所有已损坏的不同字母键组成，返回你可以使用此键盘完全输入的 text 中单词的数目。
//
// 示例 1：
//
// 输入：text = "hello world", brokenLetters = "ad"
// 输出：1
// 解释：无法输入 "world" ，因为字母键 'd' 已损坏。
//
// 示例 2：
//
// 输入：text = "leet code", brokenLetters = "lt"
// 输出：1
// 解释：无法输入 "leet" ，因为字母键 'l' 和 't' 已损坏。
//
// 示例 3：
//
// 输入：text = "leet code", brokenLetters = "e"
// 输出：0
// 解释：无法输入任何单词，因为字母键 'e' 已损坏。
//
// 提示：
//
// - 1 <= text.length <= 10^4
//
// - 0 <= brokenLetters.length <= 26
//
// - text 由若干用单个空格分隔的单词组成，且不含任何前导和尾随空格
//
// - 每个单词仅由小写英文字母组成
//
// - brokenLetters 由 互不相同 的小写英文字母组成
//
// 【算法思路】
// 先用长度为 26 的布尔数组（或哈希集合）s 标记所有已损坏的小写字母键。
// 按空格将 text 拆分为若干单词，逐个检查单词中的每个字符：若不含任何损坏字母，则该单词可完整输入，答案加一。
//
// 【图示推演】
// 以 text = 「hello world」, brokenLetters = 「ad」 为例：
//   损坏集合 s = {'a', 'd'}
//   单词 「hello」：无字符在 s 中 → 可输入 (+1)
//   单词 「world」：含损坏字符 'd' → 不可输入 (+0)  =>  返回 1。
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为 text 长度，m 为 brokenLetters 长度。
// 空间复杂度：O(|Σ|)，|Σ| = 26，用于标记损坏字母（分词若产生临时数组则额外占 O(n)）。
// ============================================================================

impl Solution {
    pub fn can_be_typed_words(text: String, broken_letters: String) -> i32 {
        let mut s = vec![false; 26];
        for c in broken_letters.chars() {
            // 标记所有损坏的小写字母键
            s[(c as usize) - ('a' as usize)] = true;
        }
        let mut ans = 0;
        let words = text.split_whitespace();
        for w in words {
            for c in w.chars() {
                // 遇到损坏字母则先减一抵消后续加一并提前结束检查
                if s[(c as usize) - ('a' as usize)] {
                    ans -= 1;
                    break;
                }
            }
            // 累加可完整输入的单词数
            ans += 1;
        }
        ans
    }
}
