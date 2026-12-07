// clang-format off
// ============================================================================
// 2185. 统计包含给定前缀的字符串 - 方法一：一次遍历
// 【题目描述】
// 给你一个字符串数组 words 和一个字符串 pref 。
//
// 返回 words 中以 pref 作为 前缀 的字符串的数目。
//
// 字符串 s 的 前缀 就是 s 的任一前导连续字符串。
//
// 示例 1：
//
// 输入：words = ["pay","attention","practice","attend"], pref = "at"
// 输出：2
// 解释：以 "at" 作为前缀的字符串有两个，分别是："attention" 和 "attend" 。
//
// 示例 2：
//
// 输入：words = ["leetcode","win","loops","success"], pref = "code"
// 输出：0
// 解释：不存在以 "code" 作为前缀的字符串。
//
// 提示：
//
// - 1 <= words.length <= 100
//
// - 1 <= words[i].length, pref.length <= 100
//
// - words[i] 和 pref 由小写英文字母组成
//
// 【算法思路】
// 直接遍历字符串数组 words 中的每个单词 w，判断 w 是否以 pref 作为前缀。
// 若满足前缀匹配条件则将计数器 ans 加 1，遍历结束后返回 ans。
// 【图示推演】
// 以 words = [「pay」, 「attention」, 「practice」, 「attend」], pref = 「at」 为例：
// w = 「pay」       -> 不以 「at」 开头 -> ans = 0
// w = 「attention」 -> 以 「at」 开头   -> ans = 1
// w = 「practice」  -> 不以 「at」 开头 -> ans = 1
// w = 「attend」    -> 以 「at」 开头   -> ans = 2
// 【复杂度分析】
// 时间复杂度：O(n * m)，其中 n 为 words 长度，m 为 pref 长度。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

int prefixCount(char** words, int wordsSize, char* pref) {
    int ans = 0;
    // 预先计算前缀 pref 的长度 n
    int n = strlen(pref);
    for (int i = 0; i < wordsSize; i++) {
        // 使用 strncmp 比较单词前 n 个字符是否与 pref 相同
        if (strncmp(words[i], pref, n) == 0) {
            ans++;
        }
    }
    return ans;
}