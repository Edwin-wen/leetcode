// clang-format off
// ============================================================================
// 745. 前缀和后缀搜索 - 方法一：预处理全前╱后缀对哈希表
//
// 【题目描述】
// 设计一个包含一些单词的特殊词典，并能够通过前缀和后缀来检索单词。
//
// 实现 WordFilter 类：
//
// - WordFilter(string[] words) 使用词典中的单词 words 初始化对象。
//
// - f(string pref, string suff) 返回词典中具有前缀 pref 和后缀 suff 的单词的下标。如果存在不止一个满足要求的下标，返回其中 最大的下标 。如果不存在这样的单词，返回 -1 。
//
// 示例：
//
// 输入
// ["WordFilter", "f"]
// [[["apple"]], ["a", "e"]]
// 输出
// [null, 0]
// 解释
// WordFilter wordFilter = new WordFilter(["apple"]);
// wordFilter.f("a", "e"); // 返回 0 ，因为下标为 0 的单词：前缀 prefix = "a" 且 后缀 suffix = "e" 。
//
// 提示：
//
// - 1 <= words.length <= 10^4
//
// - 1 <= words[i].length <= 7
//
// - 1 <= pref.length, suff.length <= 7
//
// - words[i]、pref 和 suff 仅由小写英文字母组成
//
// - 最多对函数 f 执行 10^4 次调用
//
// 【算法思路】
// 每个单词长度不超过 7，其所有「前缀 + 后缀」组合至多有 8 * 8 = 64 种。
// 初始化时按 words 下标 k 从小到大枚举每个单词 w 的所有前缀 a = w[0..i) 与后缀 b = w[j..n)，以 (a, b) 或拼接串 「a.b」 为键存入哈希表。
// 后出现的较大下标 k 会自然覆盖较小下标，因此调用 f(pref, suff) 时只需 O(1) 查表，缺失返回 -1。
//
// 【图示推演】
// words = [「apple」] (k = 0)
// 枚举前缀 「」, 「a」, 「ap」, ..., 「apple」 与后缀 「」, 「e」, 「le」, ..., 「apple」
// 写入 d[「a.e」] = 0, d[「ap.le」] = 0, ..., 若后续下标 k=2 也有 「a.e」 则覆盖为 2
// 查询 f(「a」, 「e」) -> 直接查 d[「a.e」] -> 返回最大下标
//
// 【复杂度分析】
// 时间复杂度：初始化 O(N * L^2)，单次查询 O(L)；空间复杂度 O(N * L^2)，其中 N 为单词数，L <= 7 为最大词长。
// ============================================================================
// clang-format on

class WordFilter {
    private Map<String, Integer> d = new HashMap<>();

    public WordFilter(String[] words) {
        for (int k = 0; k < words.length; ++k) {
            String w = words[k];
            int n = w.length();
            // 遍历所有长度的前缀子串 a
            for (int i = 0; i <= n; ++i) {
                String a = w.substring(0, i);
                // 遍历所有起点的后缀子串 b，并以 「.」 拼接作为唯一键
                for (int j = 0; j <= n; ++j) {
                    String b = w.substring(j);
                    // 后续出现相同前后缀组合的较大下标 k 直接覆盖更新
                    d.put(a + "." + b, k);
                }
            }
        }
    }

    public int f(String pref, String suff) {
        // 查表返回最大下标，未命中时返回默认值 -1
        return d.getOrDefault(pref + "." + suff, -1);
    }
}

/**
 * Your WordFilter object will be instantiated and called as such:
 * WordFilter obj = new WordFilter(words);
 * int param_1 = obj.f(pref,suff);
 */