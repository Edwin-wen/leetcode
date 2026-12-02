// clang-format off
// ============================================================================
// 737. 句子相似性 II - 方法一：并查集
//
// 【算法思路】
// 由于这里的词间相似关系具有传递性，所有直接或间接相似的单词会构成图上的若干连通分量。
// 先检查两句单词数是否相等，不等直接返回 false。
// 遍历 similarPairs，为出现过的每个单词分配连续编号并写入哈希表 words，同时在并查集中合并每对相似单词。
// 再逐位比对 sentence1[i] 与 sentence2[i]：若完全相同则跳过；否则两词都必须在 words 中出现过且在并查集中属于同一连通分量（find 根相同）。
//
// 【图示推演】
// similarPairs = [[「great」,「good」], [「fine」,「good」], [「drama」,「acting」], [「skills」,「talent」]]
// 并查集连通分量:
//   {「great」, 「good」, 「fine」}  (根相同)
//   {「drama」, 「acting」}         (根相同)
//   {「skills」, 「talent」}        (根相同)
// 逐词比对 sentence1=「great acting skills」 与 sentence2=「fine drama talent」 -> 均同源 -> true
//
// 【复杂度分析】
// 时间复杂度 O(n * alpha(n) + m)，空间复杂度 O(n)，其中 n 为相似单词对数量，m 为句子单词数。
// ============================================================================
// clang-format on

class Solution {
    private int[] p;

    public boolean areSentencesSimilarTwo(
        String[] sentence1, String[] sentence2, List<List<String>> similarPairs) {
        // 两句词数不同直接返回 false
        if (sentence1.length != sentence2.length) {
            return false;
        }
        int n = similarPairs.size();
        p = new int[n << 1];
        for (int i = 0; i < p.length; ++i) {
            p[i] = i;
        }
        Map<String, Integer> words = new HashMap<>();
        int idx = 0;
        for (List<String> e : similarPairs) {
            String a = e.get(0), b = e.get(1);
            if (!words.containsKey(a)) {
                words.put(a, idx++);
            }
            if (!words.containsKey(b)) {
                words.put(b, idx++);
            }
            // 对相似单词对分配整数 ID 并执行并查集合并
            p[find(words.get(a))] = find(words.get(b));
        }
        for (int i = 0; i < sentence1.length; ++i) {
            if (Objects.equals(sentence1[i], sentence2[i])) {
                continue;
            }
            // 若两词不同，需同时存在映射且在并查集中处于同一集合
            if (!words.containsKey(sentence1[i]) || !words.containsKey(sentence2[i])
                || find(words.get(sentence1[i])) != find(words.get(sentence2[i]))) {
                return false;
            }
        }
        return true;
    }

    private int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }
}