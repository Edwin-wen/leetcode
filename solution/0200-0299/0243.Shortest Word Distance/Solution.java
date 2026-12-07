// clang-format off
// ============================================================================
// 243. 最短单词距离 - 方法一：单次遍历双指针
//
// 【题目描述】
// 给定一个字符串数组 wordDict 和两个已经存在于该数组中的不同的字符串 word1 和 word2 。返回列表中这两个单词之间的最短距离。
//
// 示例 1:
//
// 输入: wordsDict = ["practice", "makes", "perfect", "coding", "makes"], word1 = "coding", word2 = "practice"
// 输出: 3
//
// 示例 2:
//
// 输入: wordsDict = ["practice", "makes", "perfect", "coding", "makes"], word1 = "makes", word2 = "coding"
// 输出: 1
//
// 提示:
//
// - 1 <= wordsDict.length <= 3 * 10^4
//
// - 1 <= wordsDict[i].length <= 10
//
// - wordsDict[i] 由小写英文字母组成
//
// - word1 和 word2 在 wordsDict 中
//
// - word1 != word2
//
// 【算法思路】
// 由于 word1 != word2，任意位置的一对 word1 与 word2 的最近配对一定出现在「最近一次出现的 word1」与「最近一次出现的 word2」之间。
// 使用两个指针 i 和 j 分别记录遍历过程中最近一次遇到 word1 和 word2 的下标（初始为 -1）；每当其中之一更新且两个下标均有效时，用 |i - j| 更新最小距离。
//
// 【图示推演】
// 以 wordsDict = [「practice」, 「makes」, 「perfect」, 「coding」, 「makes」], word1=「makes」, word2=「coding」 为例：
//   k=0 (practice): i=-1, j=-1
//   k=1 (makes):    i=1,  j=-1
//   k=2 (perfect):  i=1,  j=-1
//   k=3 (coding):   i=1,  j=3  => ans = min(inf, |1-3|) = 2
//   k=4 (makes):    i=4,  j=3  => ans = min(2,   |4-3|) = 1
// 最终返回 1
//
// 【复杂度分析】
// 时间复杂度：O(n * L)，其中 n 为数组长度，L 为单词平均长度（字符串比较开销）。
// 空间复杂度：O(1)，仅使用常数个指针与答案变量。
// ============================================================================
// clang-format on

class Solution {
    public int shortestDistance(String[] wordsDict, String word1, String word2) {
        int ans = 0x3f3f3f3f;
        for (int k = 0, i = -1, j = -1; k < wordsDict.length; ++k) {
            // 记录最近一次出现 word1 的索引 i
            if (wordsDict[k].equals(word1)) {
                i = k;
            }
            // 记录最近一次出现 word2 的索引 j
            if (wordsDict[k].equals(word2)) {
                j = k;
            }
            // 若两个单词均已出现，更新最短距离 ans
            if (i != -1 && j != -1) {
                ans = Math.min(ans, Math.abs(i - j));
            }
        }
        return ans;
    }
}