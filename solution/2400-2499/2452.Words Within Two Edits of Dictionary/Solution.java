// clang-format off
// ============================================================================
// 2452. 距离字典两次编辑以内的单词 - 方法一：暴力枚举
//
// 【题目描述】
// 给你两个字符串数组 queries 和 dictionary 。数组中所有单词都只包含小写英文字母，且长度都相同。
//
// 一次 编辑 中，你可以从 queries 中选择一个单词，将任意一个字母修改成任何其他字母。从 queries 中找到所有满足以下条件的字符串：不超过 两次编辑内，字符串与 dictionary 中某个字符串相同。
//
// 请你返回 queries 中的单词列表，这些单词距离 dictionary 中的单词 编辑次数 不超过 两次 。单词返回的顺序需要与 queries 中原本顺序相同。
//
// 示例 1：
//
// 输入：queries = ["word","note","ants","wood"], dictionary = ["wood","joke","moat"]
// 输出：["word","note","wood"]
// 解释：
// - 将 "word" 中的 'r' 换成 'o' ，得到 dictionary 中的单词 "wood" 。
// - 将 "note" 中的 'n' 换成 'j' 且将 't' 换成 'k' ，得到 "joke" 。
// - "ants" 需要超过 2 次编辑才能得到 dictionary 中的单词。
// - "wood" 不需要修改（0 次编辑），就得到 dictionary 中相同的单词。
// 所以我们返回 ["word","note","wood"] 。
//
// 示例 2：
//
// 输入：queries = ["yes"], dictionary = ["not"]
// 输出：[]
// 解释：
// "yes" 需要超过 2 次编辑才能得到 "not" 。
// 所以我们返回空数组。
//
// 提示：
//
// - 1 <= queries.length, dictionary.length <= 100
//
// - n == queries[i].length == dictionary[j].length
//
// - 1 <= n <= 100
//
// - 所有 queries[i] 和 dictionary[j] 都只包含小写英文字母。
//
// 【算法思路】
// queries 与 dictionary 长度及单词长度均不超过 100，可以直接双重循环枚举：对 queries 中的每个单词 s，依次与 dictionary 中的每个单词 t 逐位比对。
// 统计 s 与 t 在相同位置上字符不同的个数（汉明距离）cnt；若存在某个 t 使得 cnt < 3（即不超过 2 次编辑），则将 s 加入答案并立即 break 跳出内层循环。
//
// 【图示推演】
// 示例：queries = [「word」, 「ants」], dictionary = [「wood」, 「joke」]
// s = 「word」 vs 「wood」: 第 2 位 'r'!='o' -> diff = 1 < 3 -> 收录 「word」 并跳出
// s = 「ants」 vs 「wood」: diff = 4; vs 「joke」: diff = 4 -> 均 >= 3 -> 舍弃
// 返回 [「word」]
//
// 【复杂度分析】
// - 时间复杂度：O(m * n * L)，其中 m、n 分别为 queries 与 dictionary 长度，L 为单词长度。
// - 空间复杂度：O(1)（不计返回值数组占用空间）。
// ============================================================================
// clang-format on

class Solution {
    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        List<String> ans = new ArrayList<>();
        int n = queries[0].length();
        for (var s : queries) {
            for (var t : dictionary) {
                int cnt = 0;
                for (int i = 0; i < n; ++i) {
                    // 逐位统计 s 与 t 的不同字符数 cnt
                    if (s.charAt(i) != t.charAt(i)) {
                        ++cnt;
                    }
                }
                // 若 cnt < 3 则符合条件，加入答案并跳出内层循环
                if (cnt < 3) {
                    ans.add(s);
                    // 提前终止避免重复添加
                    break;
                }
            }
        }
        return ans;
    }
}