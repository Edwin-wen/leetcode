// clang-format off
// ============================================================================
// 1754. 构造字典序最大的合并字符串 - 方法一：贪心 + 双指针
//
// 【算法思路】
// 每次只能取两个字符串之一的首字符，为使最终合并结果字典序最大，不能只比较当前首字符。
// 当首字符相同时，需要比较剩余后缀 word1[i:] 与 word2[j:] 的字典序，贪心选取字典序更大的那一侧首字符。
// 当其中一个字符串耗尽后，将另一侧剩余后缀直接拼接到结果末尾即可。
//
// 【图示推演】
// 以 word1 = 「cabaa」, word2 = 「bcaaa」 为例：
//   i=0 「cabaa」 > j=0 「bcaaa」 -> 取 'c', merge=「c」
//   i=1 「abaa」  < j=0 「bcaaa」 -> 取 'b', merge=「cb」
//   i=1 「abaa」  < j=1 「caaa」  -> 取 'c', merge=「cbc」
//   i=1 「abaa」  > j=2 「aaa」   -> 取 'a', merge=「cbca」
//   后续依次取 'b','a','a','a','a','a' -> 最终 「cbcabaaaaa」
//
// 【复杂度分析】
// 时间复杂度：O((m + n)^2)，每次比较后缀最坏耗时 O(m + n)。
// 空间复杂度：O(m + n)，用于存储结果及比较时的子串切片（原地比较时为 O(1) 额外空间）。
//
// 【语言实现说明】
// 原地逐字符比较后缀，避免额外分配子串内存。
// ============================================================================
// clang-format on

char* largestMerge(char* word1, char* word2) {
    int m = strlen(word1);
    int n = strlen(word2);
    int i = 0;
    int j = 0;
    char* ans = malloc((m + n + 1) * sizeof(char));
    while (i < m && j < n) {
        // 从当前位置起寻找首个不同字符的偏移量 k
        int k = 0;
        while (word1[i + k] && word2[j + k] && word1[i + k] == word2[j + k]) {
            k++;
        }
        // 比较两个剩余后缀首个不同字符的字典序，取较大一侧的首字符
        if (word1[i + k] > word2[j + k]) {
            ans[i + j] = word1[i];
            i++;
        } else {
            ans[i + j] = word2[j];
            j++;
        };
    }
    // 拼接 word1 尚未耗尽的剩余后缀
    while (word1[i]) {
        ans[i + j] = word1[i];
        i++;
    }
    // 拼接 word2 尚未耗尽的剩余后缀
    while (word2[j]) {
        ans[i + j] = word2[j];
        j++;
    }
    ans[m + n] = '\0';
    return ans;
}