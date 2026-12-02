// clang-format off
// ============================================================================
// 1451. 重新排列句子中的单词 - 方法一：稳定排序
// 【算法思路】
// 将句子按空格拆分为单词列表，先把原句首单词首字母转为小写。
// 按单词长度升序进行稳定排序（保持等长单词的原相对顺序），再将新句首单词首字母大写并用空格拼接返回。
// 【图示推演】
// text = 「Leetcode is cool」
// 拆分并小写首词 -> [「leetcode」, 「is」, 「cool」]
// 按长度稳定排序 -> [「is」(2), 「cool」(4), 「leetcode」(8)]
// 首词首字母大写并拼接 -> 「Is cool leetcode」
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为句子长度。
// ============================================================================
// clang-format on

class Solution {
    public String arrangeWords(String text) {
        String[] words = text.split(" ");
        words[0] = words[0].toLowerCase();
        // Arrays.sort 对对象数组是稳定的，按单词长度升序排序
        Arrays.sort(words, Comparator.comparingInt(String::length));
        // 将新句首单词的首字母转为大写
        words[0] = words[0].substring(0, 1).toUpperCase() + words[0].substring(1);
        return String.join(" ", words);
    }
}