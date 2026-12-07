// clang-format off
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
// clang-format on

class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
        boolean[] s = new boolean[26];
        for (char c : brokenLetters.toCharArray()) {
            // 用长度为 26 的布尔数组标记损坏字母
            s[c - 'a'] = true;
        }
        int ans = 0;
        for (String w : text.split(" ")) {
            for (char c : w.toCharArray()) {
                // 发现损坏字母则先减一抵消后续 ++ans 并跳出内层循环
                if (s[c - 'a']) {
                    --ans;
                    break;
                }
            }
            // 无损坏字母的单词使结果加一
            ++ans;
        }
        return ans;
    }
}