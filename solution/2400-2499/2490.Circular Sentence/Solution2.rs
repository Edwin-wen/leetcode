// ============================================================================
// 2490. 回环句 - 方法二：原地遍历（O(1) 空间优化）
// 【题目描述】
// 句子 是由单个空格分隔的一组单词，且不含前导或尾随空格。
//
// - 例如，"Hello World"、"HELLO"、"hello world hello world" 都是符合要求的句子。
//
// 单词 仅 由大写和小写英文字母组成。且大写和小写字母会视作不同字符。
//
// 如果句子满足下述全部条件，则认为它是一个 回环句 ：
//
// - 句子中每个单词的最后一个字符等于下一个单词的第一个字符。
//
// - 最后一个单词的最后一个字符和第一个单词的第一个字符相等。
//
// 例如，"leetcode exercises sound delightful"、"eetcode"、"leetcode eats soul" 都是回环句。然而，"Leetcode is cool"、"happy Leetcode"、"Leetcode" 和 "I like Leetcode" 都 不 是回环句。
//
// 给你一个字符串 sentence ，请你判断它是不是一个回环句。如果是，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：sentence = "leetcode exercises sound delightful"
// 输出：true
// 解释：句子中的单词是 ["leetcode", "exercises", "sound", "delightful"] 。
// - leetcode 的最后一个字符和 exercises 的第一个字符相等。
// - exercises 的最后一个字符和 sound 的第一个字符相等。
// - sound 的最后一个字符和 delightful 的第一个字符相等。
// - delightful 的最后一个字符和 leetcode 的第一个字符相等。
// 这个句子是回环句。
//
// 示例 2：
//
// 输入：sentence = "eetcode"
// 输出：true
// 解释：句子中的单词是 ["eetcode"] 。
// - eetcode 的最后一个字符和 eetcode 的第一个字符相等。
// 这个句子是回环句。
//
// 示例 3：
//
// 输入：sentence = "Leetcode is cool"
// 输出：false
// 解释：句子中的单词是 ["Leetcode", "is", "cool"] 。
// - Leetcode 的最后一个字符和 is 的第一个字符 不 相等。
// 这个句子 不 是回环句。
//
// 提示：
//
// - 1 <= sentence.length <= 500
//
// - sentence 仅由大小写英文字母和空格组成
//
// - sentence 中的单词由单个空格进行分隔
//
// - 不含任何前导或尾随空格
//
// 【算法思路】
// 题目保证句子不含前导和尾随空格，且单词间仅由单个空格分隔。
// 先检查整个字符串的首字符 s[0] 与末字符 s[n-1] 是否相等；再遍历字符串，每遇到空格 s[i] == ' '，检查其前一个字符 s[i-1] 与后一个字符 s[i+1] 是否相等。
// 无需分割产生额外数组，额外空间优化至 O(1)。
// 【图示推演】
// 示例: 「leetcode exercises sound delightful」
// 首尾检查: s[0]='l' == s[n-1]='l'
// 空格处检查: 'e'=='e', 's'=='s', 'd'=='d' -> 全部相等，返回 true。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为句子长度，单次线性遍历。
// 空间复杂度：O(1)，无需额外存储分割后的单词。
// ============================================================================

impl Solution {
    pub fn is_circular_sentence(sentence: String) -> bool {
        let n = sentence.len();
        let chars: Vec<char> = sentence.chars().collect();

        // 先验证首词首字符与末词尾字符是否相等
        if chars[0] != chars[n - 1] {
            return false;
        }

        for i in 1..n - 1 {
            // 检查每个空格前后字符是否一致
            if chars[i] == ' ' && chars[i - 1] != chars[i + 1] {
                return false;
            }
        }

        // 全部衔接处满足条件，返回 true
        true
    }
}
