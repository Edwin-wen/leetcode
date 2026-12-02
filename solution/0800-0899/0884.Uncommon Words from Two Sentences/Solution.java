// clang-format off
// ============================================================================
// 884. 两句话中的不常见单词 - 方法一：哈希表计数
//
// 【算法思路】
// 「在其中一个句子中恰好出现一次，且在另一个句子中未出现」等价于「将两个句子的所有单词合并后，总出现次数恰好为 1」。
// 使用哈希表统计 s1 和 s2 按空格拆分后所有单词的出现频次，最后收集所有频次等于 1 的单词即可。
//
// 【图示推演】
// 示例：s1 = 「this apple is sweet」, s2 = 「this apple is sour」
// 合并计数：{this: 2, apple: 2, is: 2, sweet: 1, sour: 1}
// 筛选频次为 1 的单词 -> [「sweet」, 「sour」]
//
// 【复杂度分析】
// - 时间复杂度：O(m + n)，其中 m、n 分别为 s1 和 s2 的长度，拆分与哈希统计均为线性时间。
// - 空间复杂度：O(m + n)，哈希表存储所有出现过的单词。
// ============================================================================
// clang-format on

class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        Map<String, Integer> cnt = new HashMap<>();
        // 拆分 s1 并累加各单词频次
        for (String s : s1.split(" ")) {
            cnt.merge(s, 1, Integer::sum);
        }
        // 继续将 s2 的单词频次合并到同一哈希表中
        for (String s : s2.split(" ")) {
            cnt.merge(s, 1, Integer::sum);
        }
        List<String> ans = new ArrayList<>();
        for (var e : cnt.entrySet()) {
            // 收集总频次为 1 的不常见单词
            if (e.getValue() == 1) {
                ans.add(e.getKey());
            }
        }
        return ans.toArray(new String[0]);
    }
}