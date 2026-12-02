// clang-format off
// ============================================================================
// 1065. 字符串的索引对 - 方法一：哈希集合 + 暴力枚举子串
//
// 【算法思路】
// 将单词列表 words 存入哈希集合以便 O(1) 平均时间判断子串是否存在。
// 按起点 i 从小到大、终点 j 从 i 到 n - 1 的双层顺序枚举 text 的全部子串 text[i..j]，若在集合中则记录 [i, j]，枚举顺序天然保证了结果按先 i 后 j 升序排列。
//
// 【图示推演】
// text = 「ababa」, words = {「aba」, 「ab」}
// i=0: j=1 「ab」命中 -> [0,1]; j=2 「aba」命中 -> [0,2]
// i=1: 无命中
// i=2: j=3 「ab」命中 -> [2,3]; j=4 「aba」命中 -> [2,4]
// 返回 [[0,1], [0,2], [2,3], [2,4]]
//
// 【复杂度分析】
// 时间复杂度：O(W * L + n^3)，其中 W 为单词数、L 为单词平均长度、n 为 text 长度；空间复杂度：O(W * L)。
// ============================================================================
// clang-format on

class Solution {
    public int[][] indexPairs(String text, String[] words) {
        // 使用 HashSet 存储全部待匹配单词
        Set<String> s = new HashSet<>(Arrays.asList(words));
        int n = text.length();
        List<int[]> ans = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            for (int j = i; j < n; ++j) {
                // 枚举子串区间 [i, j] 并判断是否属于给定词典
                if (s.contains(text.substring(i, j + 1))) {
                    ans.add(new int[] {i, j});
                }
            }
        }
        return ans.toArray(new int[ans.size()][2]);
    }
}
