// clang-format off
// ============================================================================
// 557. 反转字符串中的单词 III - 方法一：按空格分割逐词反转
//
// 【算法思路】
// 题目要求保持句子中单词的顺序和空格不变，仅将每个单词内部的字符顺序反转。
// 由于输入字符串不含首尾空格且单词间仅由单个空格分隔，先按空格将字符串切分为单词序列；
// 随后对每个单词独立执行字符串反转操作，最后再以单个空格作为分隔符拼接回完整字符串即可。
//
// 【图示推演】
// 示例：s = 「Let's take LeetCode contest」
// 按空格分割：[「Let's」, 「take」, 「LeetCode」, 「contest」]
// 逐词反转：[「s'teL」, 「ekat」, 「edoCteeL」, 「tsetnoc」]
// 空格拼接：「s'teL ekat edoCteeL tsetnoc」
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个字符在分割、反转与拼接中至多被线性处理常数次，n 为字符串长度。
// - 空间复杂度：O(n)，用于存放切分后的单词列表或拼接结果字符串。
// ============================================================================
// clang-format on

class Solution {
    public String reverseWords(String s) {
        // 按空格拆分为单词数组并逐个使用 StringBuilder 反转
        String[] words = s.split(" ");
        for (int i = 0; i < words.length; ++i) {
            words[i] = new StringBuilder(words[i]).reverse().toString();
        }
        // 以空格为分隔符拼接所有已反转的单词
        return String.join(" ", words);
    }
}
