// clang-format off
// ============================================================================
// 2000. 反转单词前缀 - 方法一：模拟
// 【算法思路】
// 从左到右查找字符 ch 在 word 中第一次出现的下标 i；若未找到则直接返回原字符串。
// 若找到下标 i，则将区间 [0, i] 内的前缀字符反转，并保持下标 i+1 及之后的后缀不变。
// 【图示推演】
// 以 word = 「abcdefd」, ch = 「d」 为例：
//   查找首次出现位置：i = 3 (word[3] = 「d」)
//   反转前缀 [0..3]：「abcd」 ==> 「dcba」
//   拼接后缀 [4..6]：「dcba」 + 「efd」 ==> 「dcbaefd」
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 word 的长度。
// 空间复杂度：O(n)（C++ 原地反转为 O(1)，其余不可变字符串语言为 O(n)）。
// ============================================================================
// clang-format on

class Solution {
    public String reversePrefix(String word, char ch) {
        // 查找字符 ch 首次出现的下标 j
        int j = word.indexOf(ch);
        if (j == -1) {
            return word;
        }
        char[] cs = word.toCharArray();
        // 双指针相向交换，反转前缀字符数组 [0, j]
        for (int i = 0; i < j; ++i, --j) {
            char t = cs[i];
            cs[i] = cs[j];
            cs[j] = t;
        }
        return String.valueOf(cs);
    }
}