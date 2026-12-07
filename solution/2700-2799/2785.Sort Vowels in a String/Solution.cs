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

public class Solution {
    public string SortVowels(string s) {
        List<char> vs = new List<char>();
        char[] cs = s.ToCharArray();
        foreach (char c in cs) {
            // 提取原串中的所有元音字母
            if (IsVowel(c)) {
                vs.Add(c);
            }
        }
        // 按 ASCII 值对所有元音字母升序排序
        vs.Sort();
        for (int i = 0, j = 0; i < cs.Length; ++i) {
            if (IsVowel(cs[i])) {
                // 将排序后的元音字母依次回填到原串的元音位置
                cs[i] = vs[j++];
            }
        }
        return new string(cs);
    }

    public bool IsVowel(char c) {
        c = char.ToLower(c);
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}
