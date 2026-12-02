// clang-format off
// ============================================================================
// 734. 句子相似性 - 方法一：哈希集合查对
//
// 【算法思路】
// 两个句子相似的前提是词数相等，若长度不同直接返回 false。
// 由于相似关系不具备传递性，只需将 similarPairs 中每对单词 (x, y) 存入哈希集合，支持 O(1) 查询一对词是否直接相似。
// 随后同步遍历 sentence1[i] 与 sentence2[i]：若两词不相等，且正反两个方向组成的单词对均不在集合中，返回 false。
//
// 【图示推演】
// sentence1 = [「great」, 「acting」, 「skills」]
// sentence2 = [「fine」,  「drama」,  「talent」]
// 集合 s 存入: {「great#fine」, 「drama#acting」, 「skills#talent」} (及反向)
// i=0: 「great」 != 「fine」, 命中集合 -> 继续
// i=1: 「acting」 != 「drama」, 命中集合 -> 继续
// i=2: 「skills」 != 「talent」, 命中集合 -> 返回 true
//
// 【复杂度分析】
// 时间复杂度 O(L)，空间复杂度 O(L)，其中 L 为两个句子与相似单词对中所有字符串的总长度。
// ============================================================================
// clang-format on

class Solution {
    public boolean areSentencesSimilar(
        String[] sentence1, String[] sentence2, List<List<String>> similarPairs) {
        // 句子长度不等直接返回 false
        if (sentence1.length != sentence2.length) {
            return false;
        }
        Set<List<String>> s = new HashSet<>();
        // 将所有相似单词对放入 HashSet 以便快速匹配
        for (var p : similarPairs) {
            s.add(p);
        }
        for (int i = 0; i < sentence1.length; i++) {
            // 逐词比对，若不同且正反序均不在集合中则返回 false
            if (!sentence1[i].equals(sentence2[i])
                && !s.contains(List.of(sentence1[i], sentence2[i]))
                && !s.contains(List.of(sentence2[i], sentence1[i]))) {
                return false;
            }
        }
        return true;
    }
}
