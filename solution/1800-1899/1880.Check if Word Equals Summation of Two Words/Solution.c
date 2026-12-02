// clang-format off
// ============================================================================
// 1880. 检查某单词是否等于两单词之和 - 方法一：字符串转数字
//
// 【算法思路】
// 将每个字母 c 映射为数字 c - 'a'，按十进制权值从左到右累加 ans = ans * 10 + (c - 'a') 即可得到单词对应的整数值。
// 分别求出三个单词的数值，判断 f(firstWord) + f(secondWord) == f(targetWord) 即可。
//
// 【图示推演】
// 示例: firstWord=「acb」, secondWord=「cba」, targetWord=「cdb」
// 「acb」 -> 0*100 + 2*10 + 1 = 21
// 「cba」 -> 2*100 + 1*10 + 0 = 210
// 「cdb」 -> 2*100 + 3*10 + 1 = 231, 21 + 210 == 231 -> true
//
// 【复杂度分析】
// 时间复杂度：O(L)，空间复杂度：O(1)，其中 L 为三个字符串的总长度。
// ============================================================================
// clang-format on

int f(const char* s) {
    int ans = 0;
    while (*s) {
        // 按十进制进位累加当前字母对应的数字值
        ans = ans * 10 + (*s - 'a');
        s++;
    }
    return ans;
}

bool isSumEqual(char* firstWord, char* secondWord, char* targetWord) {
    // 比较前两个单词数值之和是否等于目标单词数值
    return f(firstWord) + f(secondWord) == f(targetWord);
}
