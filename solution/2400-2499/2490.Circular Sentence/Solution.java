// clang-format off
// ============================================================================
// 2490. 回环句 - 方法一：按空格分割模拟
// 【算法思路】
// 将句子按单个空格分割为单词数组 ss，长度为 n。
// 遍历每个单词 ss[i]，检查其末尾字符是否等于下一个单词 ss[(i + 1) % n] 的首字符（取模自然处理末词与首词的衔接）。
// 若全部匹配则返回 true，否则一旦不匹配立即返回 false。
// 【图示推演】
// 示例: 「leetcode exercises sound delightful」
// 单词列表: [「leetcode」, 「exercises」, 「sound」, 「delightful」]
// e == e, s == s, d == d, l == l -> 全部匹配，返回 true。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为句子长度，分割与遍历均为线性时间。
// 空间复杂度：O(n)，存储分割后的单词数组占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    public boolean isCircularSentence(String sentence) {
        // 按空格切分得到所有单词
        var ss = sentence.split(" ");
        int n = ss.length;
        for (int i = 0; i < n; ++i) {
            // 检查每个单词末尾字符与下一单词首字符是否一致
            if (ss[i].charAt(ss[i].length() - 1) != ss[(i + 1) % n].charAt(0)) {
                return false;
            }
        }
        return true;
    }
}