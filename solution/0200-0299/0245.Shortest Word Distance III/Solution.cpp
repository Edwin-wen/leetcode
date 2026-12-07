// clang-format off
// ============================================================================
// 245. 最短单词距离 III - 方法一：分情况讨论 + 单次遍历
//
// 【题目描述】
// 给定一个字符串数组 wordsDict 和两个字符串 word1 和 word2 ，返回这两个单词在列表中出现的最短距离。
//
// 注意：word1 和 word2 是有可能相同的，并且它们将分别表示为列表中 两个独立的单词 。
//
// 示例 1：
//
// 输入：wordsDict = ["practice", "makes", "perfect", "coding", "makes"], word1 = "makes", word2 = "coding"
// 输出：1
//
// 示例 2：
//
// 输入：wordsDict = ["practice", "makes", "perfect", "coding", "makes"], word1 = "makes", word2 = "makes"
// 输出：3
//
// 提示：
//
// - 1 <= wordsDict.length <= 10^5
//
// - 1 <= wordsDict[i].length <= 10
//
// - wordsDict[i] 由小写英文字母组成
//
// - word1 和 word2 都在 wordsDict 中
//
// 【算法思路】
// 本题允许 word1 == word2，因此按两词是否相等分为两种情况处理：
// 1. 当 word1 == word2 时，最短距离即同一个单词相邻两次出现下标的最小差值，只需维护上一次出现的下标 j，每次再遇到该词时计算 i - j 更新答案并刷新 j。
// 2. 当 word1 != word2 时，与 243 题完全相同，维护两个词各自最近出现的下标 i 和 j，两者均有效时更新 |i - j|。
//
// 【图示推演】
// 以 wordsDict = [「practice」, 「makes」, 「perfect」, 「coding」, 「makes」], word1=word2=「makes」 为例：
//   i=0 (practice): 无匹配
//   i=1 (makes):    j=-1 -> 更新 j=1
//   i=2 (perfect):  无匹配
//   i=3 (coding):   无匹配
//   i=4 (makes):    j=1 != -1 -> ans = min(5, 4-1) = 3, 更新 j=4
// 最终返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n * L)，仅需一次线性遍历，其中 n 为数组长度，L 为单词平均长度。
// 空间复杂度：O(1)，仅使用常数个指针变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int shortestWordDistance(vector<string>& wordsDict, string word1, string word2) {
        int n = wordsDict.size();
        int ans = n;
        // 两词相同时，计算同一单词相邻两次出现的最小下标差
        if (word1 == word2) {
            for (int i = 0, j = -1; i < n; ++i) {
                if (wordsDict[i] == word1) {
                    // 若此前已出现过该词，则用当前位置与上次位置之差更新 ans
                    if (j != -1) {
                        ans = min(ans, i - j);
                    }
                    j = i;
                }
            }
        } else {
            for (int k = 0, i = -1, j = -1; k < n; ++k) {
                // 两词不同时，分别记录各自最近位置并取绝对差最小值
                if (wordsDict[k] == word1) {
                    i = k;
                }
                if (wordsDict[k] == word2) {
                    j = k;
                }
                if (i != -1 && j != -1) {
                    ans = min(ans, abs(i - j));
                }
            }
        }
        return ans;
    }
};