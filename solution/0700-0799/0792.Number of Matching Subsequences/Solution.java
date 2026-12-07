// clang-format off
// ============================================================================
// 792. 匹配子序列的单词数 - 方法一：分桶
// 【题目描述】
// 给定字符串 s 和字符串数组 words, 返回 words[i] 中是s的子序列的单词个数 。
//
// 字符串的 子序列 是从原始字符串中生成的新字符串，可以从中删去一些字符(可以是none)，而不改变其余字符的相对顺序。
//
// - 例如， “ace” 是 “abcde” 的子序列。
//
// 示例 1:
//
// 输入: s = "abcde", words = ["a","bb","acd","ace"]
// 输出: 3
// 解释: 有三个是 s 的子序列的单词: "a", "acd", "ace"。
//
// Example 2:
//
// 输入: s = "dsahjpjauf", words = ["ahjpjau","ja","ahbwzgqnuk","tnmlanowax"]
// 输出: 2
//
// 提示:
//
// - 1 <= s.length <= 5 * 10^4
//
// - 1 <= words.length <= 5000
//
// - 1 <= words[i].length <= 50
//
// - words[i]和 s 都只由小写字母组成。
//
// 【算法思路】
// 将所有待匹配单词按当前「下一个需要匹配的字符」分到 26 个桶（队列）中，初始按各单词首字母入桶。
// 从左到右扫描主串 s 的每个字符 c，仅处理桶 d[c] 中当前的全部单词：若单词只剩 1 个字符，说明已完全匹配，答案加 1；否则去掉首字符，将剩余后缀放入新首字符对应的桶中。
// 这样只需扫描主串 s 一次，且每个单词的每个字符仅被处理一次。
// 【图示推演】
// 以 s = 「abcde」, words = [「a」, 「bb」, 「acd」, 「ace」] 为例：
//   初始分桶: a:[「a」, 「acd」, 「ace」], b:[「bb」]
//   扫到 'a': 「a」完成(ans=1)，「acd」->「cd」入 c 桶，「ace」->「ce」入 c 桶
//   扫到 'b': 「bb」->「b」入 b 桶
//   扫到 'c': 「cd」->「d」入 d 桶，「ce」->「e」入 e 桶
//   扫到 'd','e': 「d」「e」先后完成，最终 ans = 3。
// 【复杂度分析】
// 时间复杂度：O(n + sum(|w_i|^2))（由于每次切片构造后缀字符串），若不计切片拷贝为 O(n + sum(|w_i|))。
// 空间复杂度：O(sum(|w_i|))，用于存储分桶中的单词后缀。
// ============================================================================
// clang-format on

class Solution {
    public int numMatchingSubseq(String s, String[] words) {
        Deque<String>[] d = new Deque[26];
        Arrays.setAll(d, k -> new ArrayDeque<>());
        for (String w : words) {
            // 初始时按首字母将每个单词加入对应的队列桶
            d[w.charAt(0) - 'a'].add(w);
        }
        int ans = 0;
        for (char c : s.toCharArray()) {
            var q = d[c - 'a'];
            // 记录当前桶大小 k，仅弹出本轮待匹配的单词
            for (int k = q.size(); k > 0; --k) {
                String t = q.pollFirst();
                if (t.length() == 1) {
                    ++ans;
                } else {
                    // 截取剩余后缀并放入下一个待匹配字母的桶
                    d[t.charAt(1) - 'a'].offer(t.substring(1));
                }
            }
        }
        return ans;
    }
}