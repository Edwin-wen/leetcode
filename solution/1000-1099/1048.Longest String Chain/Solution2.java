// clang-format off
// ============================================================================
// 1048. 最长字符串链 - 方法二：动态规划 + 哈希表
//
// 【题目描述】
// 给出一个单词数组 words ，其中每个单词都由小写英文字母组成。
//
// 如果我们可以 不改变其他字符的顺序 ，在 word_A 的任何地方添加 恰好一个 字母使其变成 word_B ，那么我们认为 word_A 是 word_B 的 前身 。
//
// - 例如，"abc" 是 "abac" 的 前身 ，而 "cba" 不是 "bcad" 的 前身
//
// 词链是单词 [word_1, word_2, ..., word_k] 组成的序列，k >= 1，其中 word_1 是 word_2 的前身，word_2 是 word_3 的前身，依此类推。一个单词通常是 k == 1 的 单词链 。
//
// 从给定单词列表 words 中选择单词组成词链，返回 词链的 最长可能长度 。
//
// 示例 1：
//
// 输入：words = ["a","b","ba","bca","bda","bdca"]
// 输出：4
// 解释：最长单词链之一为 ["a","ba","bda","bdca"]
//
// 示例 2:
//
// 输入：words = ["xbc","pcxbcf","xb","cxbc","pcxbc"]
// 输出：5
// 解释：所有的单词都可以放入单词链 ["xb", "xbc", "cxbc", "pcxbc", "pcxbcf"].
//
// 示例 3:
//
// 输入：words = ["abcd","dbqca"]
// 输出：1
// 解释：字链["abcd"]是最长的字链之一。
// ["abcd"，"dbqca"]不是一个有效的单词链，因为字母的顺序被改变了。
//
// 提示：
//
// - 1 <= words.length <= 1000
//
// - 1 <= words[i].length <= 16
//
// - words[i] 仅由小写英文字母组成。
//
// 【算法思路】
// 将 words 按长度升序排序后，用哈希表 f[w] 记录以单词 w 结尾的最长词链长度。
// 对当前单词 w，直接枚举删除第 i 位字符得到所有可能的前身 pred（至多 L 个），若 pred 存在于哈希表中，则用 f[pred] + 1 更新 f[w]，避免了 O(n) 扫描所有更短单词。
//
// 【图示推演】
// 示例：排序后处理 「bdca」
// 枚举删 1 位：pred ∈ {「dca」, 「bca」, 「bda」, 「bdc」}
// 查哈希表：f[「bda」]=3, f[「bca」]=3 -> f[「bdca」] = 3 + 1 = 4
// 全局最大值 ans 更新为 4
//
// 【复杂度分析】
// - 时间复杂度：O(n * (log n + L^2))，排序 O(n log n)，每个单词枚举 L 个前身并切片哈希耗时 O(L^2)。
// - 空间复杂度：O(n * L)，哈希表存储最多 n 个长度为 O(L) 的单词。
// ============================================================================
// clang-format on

class Solution {
    public int longestStrChain(String[] words) {
        // 按单词长度升序排序，保证所有前身已存入哈希表
        Arrays.sort(words, (a, b) -> a.length() - b.length());
        Map<String, Integer> f = new HashMap<>();
        int ans = 0;
        for (String w : words) {
            int x = 1;
            for (int i = 0; i < w.length(); ++i) {
                // 删除第 i 个字符构造候选前身 pred
                String pred = w.substring(0, i) + w.substring(i + 1);
                // 通过哈希表查询前身对应的最长词链并尝试延长
                x = Math.max(x, f.getOrDefault(pred, 0) + 1);
            }
            f.put(w, x);
            ans = Math.max(ans, x);
        }
        return ans;
    }
}
