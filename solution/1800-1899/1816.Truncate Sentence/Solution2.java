// clang-format off
// ============================================================================
// 1816. 截断句子 - 方法二：一次遍历计数
//
// 【题目描述】
// 句子 是一个单词列表，列表中的单词之间用单个空格隔开，且不存在前导或尾随空格。每个单词仅由大小写英文字母组成（不含标点符号）。
//
// - 例如，"Hello World"、"HELLO" 和 "hello world hello world" 都是句子。
//
// 给你一个句子 s 和一个整数 k ，请你将 s 截断 ，使截断后的句子仅含 前 k 个单词。返回 截断 s 后得到的句子。
//
// 示例 1：
//
// 输入：s = "Hello how are you Contestant", k = 4
// 输出："Hello how are you"
// 解释：
// s 中的单词为 ["Hello", "how" "are", "you", "Contestant"]
// 前 4 个单词为 ["Hello", "how", "are", "you"]
// 因此，应当返回 "Hello how are you"
//
// 示例 2：
//
// 输入：s = "What is the solution to this problem", k = 4
// 输出："What is the solution"
// 解释：
// s 中的单词为 ["What", "is" "the", "solution", "to", "this", "problem"]
// 前 4 个单词为 ["What", "is", "the", "solution"]
// 因此，应当返回 "What is the solution"
//
// 示例 3：
//
// 输入：s = "chopper is not a tanuki", k = 5
// 输出："chopper is not a tanuki"
//
// 提示：
//
// - 1 <= s.length <= 500
//
// - k 的取值范围是 [1, s 中单词的数目]
//
// - s 仅由大小写英文字母和空格组成
//
// - s 中的单词之间由单个空格隔开
//
// - 不存在前导或尾随空格
//
// 【算法思路】
// 从左到右扫描字符串 s，每遇到一个空格就将剩余单词数 k 减 1；
// 当 k 恰好减至 0 时，当前下标 i 即为第 k 个单词后的空格位置，直接返回前缀 s[0..i)。
// 若遍历结束仍未归零，说明整句恰好含 k 个单词，直接返回原字符串 s。
//
// 【图示推演】
// 示例: s = 「What is the solution to」, k = 4
//   第 1~3 个空格: k 依次减为 3, 2, 1
//   第 4 个空格(下标 20): k 减为 0 -> 返回 s[0..20) = 「What is the solution」。
//
// 【复杂度分析】
// 时间复杂度：O(n)，最多遍历字符串一次。
// 空间复杂度：O(1)，不计返回值仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
    public String truncateSentence(String s, int k) {
        for (int i = 0; i < s.length(); ++i) {
            // 遇到第 k 个空格时，前缀 s[0..i) 即为前 k 个单词
            if (s.charAt(i) == ' ' && (--k) == 0) {
                return s.substring(0, i);
            }
        }
        // 整句恰好为 k 个单词时直接返回原串
        return s;
    }
}