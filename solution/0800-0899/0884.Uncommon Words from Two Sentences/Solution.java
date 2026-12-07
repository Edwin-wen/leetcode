// clang-format off
// ============================================================================
// 884. 两句话中的不常见单词 - 方法一：哈希表计数
//
// 【题目描述】
// 句子 是一串由空格分隔的单词。每个 单词 仅由小写字母组成。
//
// 如果某个单词在其中一个句子中恰好出现一次，在另一个句子中却 没有出现 ，那么这个单词就是 不常见的 。
//
// 给你两个 句子 s1 和 s2 ，返回所有 不常用单词 的列表。返回列表中单词可以按 任意顺序 组织。
//
// 示例 1：
//
// 输入：s1 = "this apple is sweet", s2 = "this apple is sour"
// 输出：["sweet","sour"]
//
// 示例 2：
//
// 输入：s1 = "apple apple", s2 = "banana"
// 输出：["banana"]
//
// 提示：
//
// - 1 <= s1.length, s2.length <= 200
//
// - s1 和 s2 由小写英文字母和空格组成
//
// - s1 和 s2 都不含前导或尾随空格
//
// - s1 和 s2 中的所有单词间均由单个空格分隔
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