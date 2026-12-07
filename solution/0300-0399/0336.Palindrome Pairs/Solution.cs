// ============================================================================
// 336. 回文对 - 方法一：哈希表（切分前后缀）
//
// 【题目描述】
// 给定一个由唯一字符串构成的 0 索引 数组 words 。
//
// 回文对 是一对整数 (i, j) ，满足以下条件：
//
// - 0 <= i, j < words.length，
//
// - i != j ，并且
//
// - words[i] + words[j]（两个字符串的连接）是一个回文串。
//
// 返回一个数组，它包含 words 中所有满足 回文对 条件的字符串。
//
// 你必须设计一个时间复杂度为 O(sum of words[i].length) 的算法。
//
// 示例 1：
//
// 输入：words = ["abcd","dcba","lls","s","sssll"]
// 输出：[[0,1],[1,0],[3,2],[2,4]]
// 解释：可拼接成的回文串为 ["dcbaabcd","abcddcba","slls","llssssll"]
//
// 示例 2：
//
// 输入：words = ["bat","tab","cat"]
// 输出：[[0,1],[1,0]]
// 解释：可拼接成的回文串为 ["battab","tabbat"]
//
// 示例 3：
//
// 输入：words = ["a",""]
// 输出：[[0,1],[1,0]]
//
// 提示：
//
// - 1 <= words.length <= 5000
//
// - 0 <= words[i].length <= 300
//
// - words[i] 由小写英文字母组成
//
// 【算法思路】
// 两个单词 w1 + w2 拼接成回文串，必然存在一个单词较长、切分为前缀 a 和后缀 b 两部分，其中一侧自身已是回文，另一侧恰好与另一个单词互为逆序。
// 用哈希表记录所有单词（或逆序单词）的下标。枚举每个单词 w 的所有切分位置 j（0 <= j <= len(w)），拆成 a = w[:j] 和 b = w[j:]：
// 1）若 b 本身是回文且 a 的逆串在哈希表中（且非自身），则 w + reverse(a) 构成回文对 (i, k)；
// 2）若 j > 0 且 a 本身是回文且 b 的逆串在哈希表中（且非自身），则 reverse(b) + w 构成回文对 (k, i)。限定 j > 0 可避免空串与整串逆序在 j=0 和 j=len(w) 时被重复统计。
//
// 【图示推演】
// 以 words = [「abcd」, 「dcba」, 「lls」, 「s」, 「sssll」] 为例：
//   w = 「lls」(i=2), 切分 j=2: a=「ll」(回文), b=「s」 -> 查 rev(b)=「s」(k=3) -> 得 [3, 2] (「slls」)
//   w = 「lls」(i=2), 切分 j=0: a=「」, b=「lls」(非回文); 若 w=「aba」, j=0 时 b=「aba」 仅计 [i, k]
//   w = 「sssll」(i=4), 切分 j=3: a=「sss」(回文), b=「ll」 -> 查 rev(b)=「ll」(无); j=2 查「lls」得 [2, 4]
//
// 【复杂度分析】
// 时间复杂度：O(n * L^2)，其中 n 为单词总数，L 为单词最大长度，每个单词枚举 O(L) 个切点且回文判定与哈希查询耗时 O(L)。
// 空间复杂度：O(n * L)，哈希表需存储所有单词。
//
// 【语言实现说明】
// 哈希表预先将每个单词的逆序串映射到原下标，查询时直接用原正序前缀╱后缀查表，避免在双层循环内反复反转子串。
// ============================================================================

public class Solution {
    public IList<IList<int>> PalindromePairs(string[] words) {
        var results = new List<IList<int>>();
        // 建立「逆序单词 -> 原数组下标」的哈希映射
        var reverseDict = words.Select((w, i) => new {Word = w, Index = i}).ToDictionary(w => new string(w.Word.Reverse().ToArray()), w => w.Index);

        for (var i = 0; i < words.Length; ++i) {
            var word = words[i];
            for (var j = 0; j <= word.Length; ++j) {
                // 若前缀为回文（j > 0 防空串重复），检查后缀是否匹配某单词逆串
                if (j > 0 && IsPalindrome(word, 0, j - 1)) {
                    var suffix = word.Substring(j);
                    int pairIndex;
                    if (reverseDict.TryGetValue(suffix, out pairIndex) && i != pairIndex) {
                        results.Add(new [] { pairIndex, i});
                    }
                }
                // 若后缀为回文，检查前缀是否匹配某单词逆串
                if (IsPalindrome(word, j, word.Length - 1)) {
                    var prefix = word.Substring(0, j);
                    int pairIndex;
                    if (reverseDict.TryGetValue(prefix, out pairIndex) && i != pairIndex) {
                        results.Add(new [] { i, pairIndex});
                    }
                }
            }
        }

        return results;
    }

    // 双指针判断子串 word[startIndex..endIndex] 是否为回文
    private bool IsPalindrome(string word, int startIndex, int endIndex) {
        var i = startIndex;
        var j = endIndex;
        while (i < j) {
            if (word[i] != word[j]) return false;
            ++i;
            --j;
        }
        return true;
    }
}
