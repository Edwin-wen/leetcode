// clang-format off
// ============================================================================
// 151. 反转字符串中的单词 - 方法二：内置字符串分割
//
// 【算法思路】
// 直接调用语言内置的空白分割函数，自动过滤掉首尾及词间多余空格并得到单词序列，
// 再将单词序列反转并以单个空格连接即可。
//
// 【图示推演】
// 以 s = 「a good   example」 为例：
// 1) 按空白分割 -> [「a」, 「good」, 「example」]
// 2) 反转列表   -> [「example」, 「good」, 「a」]
// 3) 空格拼接   -> 「example good a」
//
// 【复杂度分析】
// 时间复杂度：O(n)，分割、反转与拼接均线性扫描字符串。
// 空间复杂度：O(n)，分割产生的单词数组占用线性额外空间。
// ============================================================================
// clang-format on

class Solution {
    public String reverseWords(String s) {
        // trim 去首尾空格后按空白正则拆分单词数组
        List<String> words = Arrays.asList(s.trim().split("\\s+"));
        // 反转列表并用单空格拼接成结果字符串
        Collections.reverse(words);
        return String.join(" ", words);
    }
}