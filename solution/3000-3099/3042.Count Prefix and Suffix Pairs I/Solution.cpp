// clang-format off
// ============================================================================
// 3042. 统计前后缀下标对 I - 方法一：枚举
//
// 【题目描述】
// 给你一个下标从 0 开始的字符串数组 words 。
//
// 定义一个 布尔 函数 isPrefixAndSuffix ，它接受两个字符串参数 str1 和 str2 ：
//
// - 当 str1 同时是 str2 的前缀（prefix）和后缀（suffix）时，isPrefixAndSuffix(str1, str2) 返回 true，否则返回 false。
//
// 例如，isPrefixAndSuffix("aba", "ababa") 返回 true，因为 "aba" 既是 "ababa" 的前缀，也是 "ababa" 的后缀，但是 isPrefixAndSuffix("abc", "abcd") 返回 false。
//
// 以整数形式，返回满足 i < j 且 isPrefixAndSuffix(words[i], words[j]) 为 true 的下标对 (i, j) 的 数量 。
//
// 示例 1：
//
// 输入：words = ["a","aba","ababa","aa"]
// 输出：4
// 解释：在本示例中，计数的下标对包括：
// i = 0 且 j = 1 ，因为 isPrefixAndSuffix("a", "aba") 为 true 。
// i = 0 且 j = 2 ，因为 isPrefixAndSuffix("a", "ababa") 为 true 。
// i = 0 且 j = 3 ，因为 isPrefixAndSuffix("a", "aa") 为 true 。
// i = 1 且 j = 2 ，因为 isPrefixAndSuffix("aba", "ababa") 为 true 。
// 因此，答案是 4 。
//
// 示例 2：
//
// 输入：words = ["pa","papa","ma","mama"]
// 输出：2
// 解释：在本示例中，计数的下标对包括：
// i = 0 且 j = 1 ，因为 isPrefixAndSuffix("pa", "papa") 为 true 。
// i = 2 且 j = 3 ，因为 isPrefixAndSuffix("ma", "mama") 为 true 。
// 因此，答案是 2 。
//
// 示例 3：
//
// 输入：words = ["abab","ab"]
// 输出：0
// 解释：在本示例中，唯一有效的下标对是 i = 0 且 j = 1 ，但是 isPrefixAndSuffix("abab", "ab") 为 false 。
// 因此，答案是 0 。
//
// 提示：
//
// - 1 <= words.length <= 50
//
// - 1 <= words[i].length <= 10
//
// - words[i] 仅由小写英文字母组成。
//
// 【算法思路】
// 由于数组长度 n <= 50 且单个字符串长度不超过 10，直接双重循环枚举所有满足 i < j 的下标对。
// 对每对 (words[i], words[j])，判断 words[i] 是否同时为 words[j] 的前缀和后缀，
// 若是则将计数加一。
//
// 【图示推演】
// 以 words = [「a」, 「aba」, 「ababa」, 「aa」] 为例：
//   i=0 (「a」)  vs j=1,2,3 -> 均同时为前缀和后缀 (+3)
//   i=1 (「aba」) vs j=2 (「ababa」) -> 匹配 (+1)；vs j=3 (「aa」) -> 不匹配
//   i=2 (「ababa」) vs j=3 (「aa」) -> 不匹配
// 最终返回 4。
//
// 【复杂度分析】
// 时间复杂度：O(n^2 * m)，其中 n 为数组长度，m 为字符串最大长度。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int countPrefixSuffixPairs(vector<string>& words) {
        int ans = 0;
        int n = words.size();
        // 枚举所有满足 i < j 的字符串对
        for (int i = 0; i < n; ++i) {
            string s = words[i];
            for (int j = i + 1; j < n; ++j) {
                string t = words[j];
                // 检查 s 是否同时为 t 的前缀（find == 0）和后缀（rfind == len(t) - len(s)）
                if (t.find(s) == 0 && t.rfind(s) == t.length() - s.length()) {
                    // 满足前后缀条件，累加答案
                    ++ans;
                }
            }
        }
        return ans;
    }
};