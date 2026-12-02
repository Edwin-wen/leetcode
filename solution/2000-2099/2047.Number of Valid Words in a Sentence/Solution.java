// clang-format off
// ============================================================================
// 2047. 句子中的有效单词数 - 方法一：模拟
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
