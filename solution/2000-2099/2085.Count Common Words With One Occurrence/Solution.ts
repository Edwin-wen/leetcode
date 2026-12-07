// ============================================================================
// 2085. 统计出现过一次的公共字符串 - 方法一：哈希表计数
//
// 【题目描述】
// 给你两个字符串数组 words1 和 words2 ，请你返回在两个字符串数组中 都恰好出现一次 的字符串的数目。
//
// 示例 1：
//
// 输入：words1 = ["leetcode","is","amazing","as","is"], words2 = ["amazing","leetcode","is"]
// 输出：2
// 解释：
// - "leetcode" 在两个数组中都恰好出现一次，计入答案。
// - "amazing" 在两个数组中都恰好出现一次，计入答案。
// - "is" 在两个数组中都出现过，但在 words1 中出现了 2 次，不计入答案。
// - "as" 在 words1 中出现了一次，但是在 words2 中没有出现过，不计入答案。
// 所以，有 2 个字符串在两个数组中都恰好出现了一次。
//
// 示例 2：
//
// 输入：words1 = ["b","bb","bbb"], words2 = ["a","aa","aaa"]
// 输出：0
// 解释：没有字符串在两个数组中都恰好出现一次。
//
// 示例 3：
//
// 输入：words1 = ["a","ab"], words2 = ["a","a","a","ab"]
// 输出：1
// 解释：唯一在两个数组中都出现一次的字符串是 "ab" 。
//
// 提示：
//
// - 1 <= words1.length, words2.length <= 1000
//
// - 1 <= words1[i].length, words2[j].length <= 30
//
// - words1[i] 和 words2[j] 都只包含小写英文字母。
//
// 【算法思路】
// 1. 使用两个哈希表 cnt1 和 cnt2 分别统计 words1 与 words2 中每个字符串的出现次数。
// 2. 遍历 cnt1 中的每个键值对 (w, v)，若 v == 1 且 cnt2 中 w 的频次也为 1，则将答案加 1。
//
// 【图示推演】
// words1 = [「leetcode」, 「is」, 「amazing」, 「as」, 「is」]
// words2 = [「amazing」, 「leetcode」, 「is」]
// cnt1 = {「leetcode」:1, 「is」:2, 「amazing」:1, 「as」:1}
// cnt2 = {「amazing」:1, 「leetcode」:1, 「is」:1}
// 遍历 cnt1: 「leetcode」(1,1)✓, 「is」(2,1)✗, 「amazing」(1,1)✓, 「as」(1,0)✗ -> ans = 2
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n、m 分别为两数组的总字符长度（按字符串平均长度视作常数时为数组元素个数之和）。
// 空间复杂度：O(n + m)，用于存储两个哈希表。
// ============================================================================

function countWords(words1: string[], words2: string[]): number {
    const cnt1 = new Map<string, number>();
    const cnt2 = new Map<string, number>();
    for (const w of words1) {
        // 统计 words1 中各字符串出现频次
        cnt1.set(w, (cnt1.get(w) ?? 0) + 1);
    }
    for (const w of words2) {
        // 统计 words2 中各字符串出现频次
        cnt2.set(w, (cnt2.get(w) ?? 0) + 1);
    }
    let ans = 0;
    for (const [w, v] of cnt1) {
        // 若在两个 Map 中频次均为 1 则计入答案
        if (v === 1 && cnt2.get(w) === 1) {
            ++ans;
        }
    }
    return ans;
}
