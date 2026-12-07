// clang-format off
// ============================================================================
// 2047. 句子中的有效单词数 - 方法一：模拟
// 【题目描述】
// 句子仅由小写字母（'a' 到 'z'）、数字（'0' 到 '9'）、连字符（'-'）、标点符号（'!'、'.' 和 ','）以及空格（' '）组成。每个句子可以根据空格分解成 一个或者多个 token ，这些 token 之间由一个或者多个空格 ' ' 分隔。
//
// 如果一个 token 同时满足下述条件，则认为这个 token 是一个有效单词：
//
// - 仅由小写字母、连字符和/或标点（不含数字）组成。
//
// - 至多一个 连字符 '-' 。如果存在，连字符两侧应当都存在小写字母（"a-b" 是一个有效单词，但 "-ab" 和 "ab-" 不是有效单词）。
//
// - 至多一个 标点符号。如果存在，标点符号应当位于 token 的 末尾 。
//
// 这里给出几个有效单词的例子："a-b."、"afad"、"ba-c"、"a!" 和 "!" 。
//
// 给你一个字符串 sentence ，请你找出并返回 sentence 中 有效单词的数目 。
//
// 示例 1：
//
// 输入：sentence = "cat and dog"
// 输出：3
// 解释：句子中的有效单词是 "cat"、"and" 和 "dog"
//
// 示例 2：
//
// 输入：sentence = "!this 1-s b8d!"
// 输出：0
// 解释：句子中没有有效单词
// "!this" 不是有效单词，因为它以一个标点开头
// "1-s" 和 "b8d" 也不是有效单词，因为它们都包含数字
//
// 示例 3：
//
// 输入：sentence = "alice and bob are playing stone-game10"
// 输出：5
// 解释：句子中的有效单词是 "alice"、"and"、"bob"、"are" 和 "playing"
// "stone-game10" 不是有效单词，因为它含有数字
//
// 提示：
//
// - 1 <= sentence.length <= 1000
//
// - sentence 由小写英文字母、数字（0-9）、以及字符（' '、'-'、'!'、'.' 和 ','）组成
//
// - 句子中至少有 1 个 token
//
// 【算法思路】
// 按空白字符将句子拆分为若干 token，逐个校验是否满足有效单词的三条规则：不含数字、标点符号只能出现在末尾、连字符至多出现一次且两侧均为小写字母。
// 遍历单个 token 时维护布尔变量 st 记录连字符是否已出现，一旦违反任一约束立即返回无效（0），全部字符通过则返回有效（1）并累加总数。
// 【图示推演】
// 示例：sentence = 「!this 1-s b8d! a-b.」
//   「!this」：下标 0 为标点且非末尾 -> 无效
//   「1-s」  ：包含数字 '1' -> 无效
//   「b8d!」 ：包含数字 '8' -> 无效
//   「a-b.」 ：'-' 仅 1 次且两侧为字母，'.' 在末尾 -> 有效 (+1)
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为句子长度，每个字符最多访问常数次。
// 空间复杂度：O(n)，切分 token 所需空间。
// ============================================================================
// clang-format on

class Solution {
    public int countValidWords(String sentence) {
        int ans = 0;
        for (String s : sentence.split(" ")) {
            ans += check(s.toCharArray());
        }
        return ans;
    }

    private int check(char[] s) {
        if (s.length == 0) {
            return 0;
        }
        boolean st = false;
        for (int i = 0; i < s.length; ++i) {
            // 出现数字直接返回无效
            if (Character.isDigit(s[i])) {
                return 0;
            }
            // 标点符号若不在末尾则无效
            if ((s[i] == '!' || s[i] == '.' || s[i] == ',') && i < s.length - 1) {
                return 0;
            }
            if (s[i] == '-') {
                // 连字符至多出现一次且两侧必须都是字母
                if (st || i == 0 || i == s.length - 1) {
                    return 0;
                }
                if (!Character.isAlphabetic(s[i - 1]) || !Character.isAlphabetic(s[i + 1])) {
                    return 0;
                }
                st = true;
            }
        }
        return 1;
    }
}
