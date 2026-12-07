// clang-format off
// ============================================================================
// 2785. 将字符串中的元音字母排序 - 方法一：排序
// 【算法思路】
// 1. 遍历字符串 s，将所有大小写元音字母（a, e, i, o, u）提取到列表 vs 中。
// 2. 将 vs 按 ASCII 值升序排序。
// 3. 再次遍历 s，辅音字母保持原位不动，遇到元音字母时依次用 vs 中的排序结果替换。
// 【图示推演】
// 例: s = 「lEetcOde」
// 提取元音: vs = ['E', 'e', 'O', 'e'] -> 按 ASCII 排序: ['E', 'O', 'e', 'e']
// 按原位置回填元音: l [E] [O] t c [e] d [e] -> 「lEOtcede」
// 【复杂度分析】
// 时间复杂度：O(n log n)；空间复杂度：O(n)，其中 n 为字符串长度。
// ============================================================================
// clang-format on

class Solution {
    public String sortVowels(String s) {
        List<Character> vs = new ArrayList<>();
        char[] cs = s.toCharArray();
        for (char c : cs) {
            // 统一转小写判断元音，并将原字符收集到 vs
            char d = Character.toLowerCase(c);
            if (d == 'a' || d == 'e' || d == 'i' || d == 'o' || d == 'u') {
                vs.add(c);
            }
        }
        // 按 ASCII 值对所有元音字母升序排序
        Collections.sort(vs);
        for (int i = 0, j = 0; i < cs.length; ++i) {
            char d = Character.toLowerCase(cs[i]);
            if (d == 'a' || d == 'e' || d == 'i' || d == 'o' || d == 'u') {
                // 将排序后的元音字母依次回填到原串的元音位置
                cs[i] = vs.get(j++);
            }
        }
        return String.valueOf(cs);
    }
}