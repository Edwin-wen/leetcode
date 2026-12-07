// clang-format off
// ============================================================================
// 2828. 判别首字母缩略词 - 方法一：模拟
//
// 【算法思路】
// 按顺序遍历字符串数组 words，取出每个单词的首字符拼接成新字符串 t。
// 最后判断拼接结果 t 是否与目标字符串 s 完全相等。
//
// 【图示推演】
// 以 words = [「alice」, 「bob」, 「charlie」], s = 「abc」 为例：
//   w = 「alice」   -> 取首字母 'a'，t = 「a」
//   w = 「bob」     -> 取首字母 'b'，t = 「ab」
//   w = 「charlie」 -> 取首字母 'c'，t = 「abc」
//   比较 t == s -> 「abc」 == 「abc」 => true
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为 words 的长度。
// 空间复杂度：O(n)，需要额外空间存储拼接后的字符串 t。
// ============================================================================
// clang-format on

class Solution {
    public boolean isAcronym(List<String> words, String s) {
        StringBuilder t = new StringBuilder();
        for (var w : words) {
            // 使用 StringBuilder 拼接每个单词的首字符
            t.append(w.charAt(0));
        }
        // 比较拼接结果与目标字符串 s
        return t.toString().equals(s);
    }
}