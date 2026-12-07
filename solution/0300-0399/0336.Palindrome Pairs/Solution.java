// clang-format off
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
// ============================================================================
// clang-format on

class Solution {
    public List<List<Integer>> palindromePairs(String[] words) {
        Map<String, Integer> d = new HashMap<>();
        // 将所有单词及其索引存入哈希表
        for (int i = 0; i < words.length; ++i) {
            d.put(words[i], i);
        }
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < words.length; ++i) {
            String w = words[i];
            int m = w.length();
            for (int j = 0; j <= m; ++j) {
                String a = w.substring(0, j);
                String b = w.substring(j);
                String ra = new StringBuilder(a).reverse().toString();
                String rb = new StringBuilder(b).reverse().toString();
                // 后缀 b 是回文且前缀逆串 ra 存在（非自身），构成 [i, d.get(ra)]
                if (d.containsKey(ra) && d.get(ra) != i && b.equals(rb)) {
                    ans.add(Arrays.asList(i, d.get(ra)));
                }
                // 前缀 a 非空且为回文，若后缀逆串 rb 存在则构成 [d.get(rb), i]
                if (j > 0 && d.containsKey(rb) && d.get(rb) != i && a.equals(ra)) {
                    ans.add(Arrays.asList(d.get(rb), i));
                }
            }
        }
        return ans;
    }
}
