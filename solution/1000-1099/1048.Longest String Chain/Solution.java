// clang-format off
// ============================================================================
// 1048. 最长字符串链 - 方法一：动态规划
//
// 【题目描述】
// 给出一个单词数组 words ，其中每个单词都由小写英文字母组成。
//
// 如果我们可以 不改变其他字符的顺序 ，在 word_A 的任何地方添加 恰好一个 字母使其变成 word_B ，那么我们认为 word_A 是 word_B 的 前身 。
//
// - 例如，"abc" 是 "abac" 的 前身 ，而 "cba" 不是 "bcad" 的 前身
//
// 词链是单词 [word_1, word_2, ..., word_k] 组成的序列，k >= 1，其中 word_1 是 word_2 的前身，word_2 是 word_3 的前身，依此类推。一个单词通常是 k == 1 的 单词链 。
//
// 从给定单词列表 words 中选择单词组成词链，返回 词链的 最长可能长度 。
//
// 示例 1：
//
// 输入：words = ["a","b","ba","bca","bda","bdca"]
// 输出：4
// 解释：最长单词链之一为 ["a","ba","bda","bdca"]
//
// 示例 2:
//
// 输入：words = ["xbc","pcxbcf","xb","cxbc","pcxbc"]
// 输出：5
// 解释：所有的单词都可以放入单词链 ["xb", "xbc", "cxbc", "pcxbc", "pcxbcf"].
//
// 示例 3:
//
// 输入：words = ["abcd","dbqca"]
// 输出：1
// 解释：字链["abcd"]是最长的字链之一。
// ["abcd"，"dbqca"]不是一个有效的单词链，因为字母的顺序被改变了。
//
// 提示：
//
// - 1 <= words.length <= 1000
//
// - 1 <= words[i].length <= 16
//
// - words[i] 仅由小写英文字母组成。
//
// 【算法思路】
// 将 words 按字符串长度升序排序，使所有可能的前身单词都排在当前单词之前。定义 f[i] 表示以 words[i] 结尾的最长词链长度，初始均为 1。
// 枚举每个 i 及其之前的所有 j < i，用双指针 check(words[j], words[i]) 判断前者是否为后者删去一个字符所得的前身，若是则更新 f[i] = max(f[i], f[j] + 1)。
//
// 【图示推演】
// 示例：words 按长度排序 -> [「a」, 「b」, 「ba」, 「bca」, 「bda」, 「bdca」]
// f[0]=1(「a」), f[1]=1(「b」)
// 「ba」 前身 「a」/「b」 -> f[2]=2
// 「bda」 前身 「ba」 -> f[4]=3 | 「bdca」 前身 「bda」 -> f[5]=4
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 * L)，其中 n 为单词数，L 为单词最大长度（<= 16）。
// - 空间复杂度：O(n)，用于存储一维 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
    public int longestStrChain(String[] words) {
        // 按单词长度升序排序，保证前身先被计算
        Arrays.sort(words, (a, b) -> a.length() - b.length());
        int n = words.length;
        int[] f = new int[n];
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            f[i] = 1;
            for (int j = 0; j < i; ++j) {
                // 若 words[j] 是 words[i] 的前身，则尝试延长词链
                if (check(words[j], words[i])) {
                    f[i] = Math.max(f[i], f[j] + 1);
                }
            }
            ans = Math.max(ans, f[i]);
        }
        return ans;
    }

    private boolean check(String a, String b) {
        if (a.length() + 1 != b.length()) {
            return false;
        }
        int i = 0;
        // 双指针判断较短串 a 是否为较长串 b 的子序列
        for (int j = 0; j < b.length(); ++j) {
            if (i < a.length() && a.charAt(i) == b.charAt(j)) {
                ++i;
            }
        }
        return i == a.length();
    }
}
