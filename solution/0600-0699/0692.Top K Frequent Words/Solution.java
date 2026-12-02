// clang-format off
// ============================================================================
// 692. 前K个高频单词 - 方法一：哈希表 + 排序
//
// 【算法思路】
// 先遍历单词列表 words，使用哈希表 cnt 统计每个不重复单词的出现次数。
// 然后提取所有不同的单词，按照双关键字自定义排序规则排列：
// 1) 第一关键字为出现频率，频率高的排在前面（降序）；
// 2) 第二关键字为单词本身，频率相同时按字典序升序排列。
// 排序完成后截取前 k 个单词即可。
//
// 【图示推演】
// 示例：words = [「i」, 「love」, 「leetcode」, 「i」, 「love」, 「coding」], k = 2
// 频次统计：cnt = {「i」: 2, 「love」: 2, 「leetcode」: 1, 「coding」: 1}
// 排序规则 (-cnt[w], w)：
//   「i」(-2, 「i」) < 「love」(-2, 「love」) < 「coding」(-1, 「coding」) < 「leetcode」(-1, 「leetcode」)
// 截取前 k = 2 项 -> 返回 [「i」, 「love」]
//
// 【复杂度分析】
// - 时间复杂度：O(n * l * log n)，其中 n 为单词数量，l 为单词平均长度（字符串比较耗时 O(l)）。
// - 空间复杂度：O(n * l)，哈希表与排序列表存储所有去重后的单词。
//
// 【语言实现说明】
// Java 实现先统计词频后直接对原数组 words 排序，再线性遍历跳过相邻重复单词以收集前 k 个结果。
// ============================================================================
// clang-format on

class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> cnt = new HashMap<>();
        // 统计每个单词在数组中的出现次数
        for (String w : words) {
            cnt.merge(w, 1, Integer::sum);
        }
        // 直接按「频次降序、同频次字典序升序」对 words 排序
        Arrays.sort(words, (a, b) -> {
            int c1 = cnt.get(a), c2 = cnt.get(b);
            return c1 == c2 ? a.compareTo(b) : c2 - c1;
        });
        List<String> ans = new ArrayList<>();
        for (int i = 0; i < words.length && ans.size() < k; ++i) {
            // 相邻去重并收集前 k 个不重复的高频单词
            if (i == 0 || !words[i].equals(words[i - 1])) {
                ans.add(words[i]);
            }
        }
        return ans;
    }
}
