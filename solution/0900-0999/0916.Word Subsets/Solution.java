// clang-format off
// ============================================================================
// 916. 单词子集 - 方法一：计数
//
// 【题目描述】
// 给你两个字符串数组 words1 和 words2。
//
// 现在，如果 b 中的每个字母都出现在 a 中，包括重复出现的字母，那么称字符串 b 是字符串 a 的 子集 。
//
// - 例如，"wrr" 是 "warrior" 的子集，但不是 "world" 的子集。
//
// 如果对 words2 中的每一个单词 b，b 都是 a 的子集，那么我们称 words1 中的单词 a 是 通用单词 。
//
// 以数组形式返回 words1 中所有的 通用 单词。你可以按 任意顺序 返回答案。
//
// 示例 1：
//
// 输入：words1 = ["amazon","apple","facebook","google","leetcode"], words2 = ["e","o"]
//
// 输出：["facebook","google","leetcode"]
//
// 示例 2：
//
// 输入：words1 = ["amazon","apple","facebook","google","leetcode"], words2 = ["lc","eo"]
//
// 输出：["leetcode"]
//
// 示例 3：
//
// 输入：words1 = ["acaac","cccbb","aacbb","caacc","bcbbb"], words2 = ["c","cc","b"]
//
// 输出：["cccbb"]
//
// 提示：
//
// - 1 <= words1.length, words2.length <= 10^4
//
// - 1 <= words1[i].length, words2[i].length <= 10
//
// - words1[i] 和 words2[i] 仅由小写英文字母组成
//
// - words1 中的所有字符串 互不相同
//
// 【算法思路】
// 1. 单词 a 是通用单词，当且仅当对 words2 中所有单词 b，a 中每个字母的出现次数都不小于 b 中该字母的出现次数。
// 2. 将 words2 的所有约束合并为一个长度为 26 的数组 cnt：cnt[c] 记录字母 c 在 words2 单个单词中出现次数的最大值。
// 3. 遍历 words1 中每个单词 a，统计其字母频次 t，若对所有 26 个字母均有 t[i] >= cnt[i]，则将 a 加入结果。
//
// 【图示推演】
// 以 words1 = [「amazon」,「apple」,「leetcode」], words2 = [「lc」,「eo」] 为例：
//   合并 words2 需求：cnt = {l:1, c:1, e:1, o:1}
//   检查 「amazon」: 缺 l,c,e -> 不满足
//   检查 「leetcode」: {l:1, e:3, t:1, c:1, o:1, d:1} >= cnt -> 满足，加入答案。
//
// 【复杂度分析】
// - 时间复杂度：O(L1 + L2 + 26 * (m + n))，其中 L1、L2 分别为 words1、words2 的总字符数。
// - 空间复杂度：O(1)，仅使用固定大小 26 的计数数组（不计返回值）。
// ============================================================================
// clang-format on

class Solution {
    public List<String> wordSubsets(String[] words1, String[] words2) {
        int[] cnt = new int[26];
        for (var b : words2) {
            int[] t = new int[26];
            for (int i = 0; i < b.length(); ++i) {
                t[b.charAt(i) - 'a']++;
            }
            for (int i = 0; i < 26; ++i) {
                // 合并 words2 中每个字母的最大需求次数
                cnt[i] = Math.max(cnt[i], t[i]);
            }
        }
        List<String> ans = new ArrayList<>();
        for (var a : words1) {
            int[] t = new int[26];
            for (int i = 0; i < a.length(); ++i) {
                // 统计当前单词 a 的各字母出现次数
                t[a.charAt(i) - 'a']++;
            }
            boolean ok = true;
            for (int i = 0; i < 26; ++i) {
                // 若某字母数量不足总需求，则 a 不是通用单词
                if (cnt[i] > t[i]) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                ans.add(a);
            }
        }
        return ans;
    }
}