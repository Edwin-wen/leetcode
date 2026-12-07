// clang-format off
// ============================================================================
// 1754. 构造字典序最大的合并字符串 - 方法一：贪心 + 双指针
//
// 【题目描述】
// 给你两个字符串 word1 和 word2 。你需要按下述方式构造一个新字符串 merge ：如果 word1 或 word2 非空，选择 下面选项之一 继续操作：
//
// - 如果 word1 非空，将 word1 中的第一个字符附加到 merge 的末尾，并将其从 word1 中移除。
//
// - 例如，word1 = "abc" 且 merge = "dv" ，在执行此选项操作之后，word1 = "bc" ，同时 merge = "dva" 。
//
// - 如果 word2 非空，将 word2 中的第一个字符附加到 merge 的末尾，并将其从 word2 中移除。
//
// - 例如，word2 = "abc" 且 merge = "" ，在执行此选项操作之后，word2 = "bc" ，同时 merge = "a" 。
//
// 返回你可以构造的字典序 最大 的合并字符串 merge 。
//
// 长度相同的两个字符串 a 和 b 比较字典序大小，如果在 a 和 b 出现不同的第一个位置，a 中字符在字母表中的出现顺序位于 b 中相应字符之后，就认为字符串 a 按字典序比字符串 b 更大。例如，"abcd" 按字典序比 "abcc" 更大，因为两个字符串出现不同的第一个位置是第四个字符，而 d 在字母表中的出现顺序位于 c 之后。
//
// 示例 1：
//
// 输入：word1 = "cabaa", word2 = "bcaaa"
// 输出："cbcabaaaaa"
// 解释：构造字典序最大的合并字符串，可行的一种方法如下所示：
// - 从 word1 中取第一个字符：merge = "c"，word1 = "abaa"，word2 = "bcaaa"
// - 从 word2 中取第一个字符：merge = "cb"，word1 = "abaa"，word2 = "caaa"
// - 从 word2 中取第一个字符：merge = "cbc"，word1 = "abaa"，word2 = "aaa"
// - 从 word1 中取第一个字符：merge = "cbca"，word1 = "baa"，word2 = "aaa"
// - 从 word1 中取第一个字符：merge = "cbcab"，word1 = "aa"，word2 = "aaa"
// - 将 word1 和 word2 中剩下的 5 个 a 附加到 merge 的末尾。
//
// 示例 2：
//
// 输入：word1 = "abcabc", word2 = "abdcaba"
// 输出："abdcabcabcaba"
//
// 提示：
//
// - 1
//
// - word1 和 word2 仅由小写英文组成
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