// ============================================================================
// 2452. 距离字典两次编辑以内的单词 - 方法一：暴力枚举
//
// 【算法思路】
// queries 与 dictionary 长度及单词长度均不超过 100，可以直接双重循环枚举：对 queries 中的每个单词 s，依次与 dictionary 中的每个单词 t 逐位比对。
// 统计 s 与 t 在相同位置上字符不同的个数（汉明距离）cnt；若存在某个 t 使得 cnt < 3（即不超过 2 次编辑），则将 s 加入答案并立即 break 跳出内层循环。
//
// 【图示推演】
// 示例：queries = [「word」, 「ants」], dictionary = [「wood」, 「joke」]
// s = 「word」 vs 「wood」: 第 2 位 'r'!='o' -> diff = 1 < 3 -> 收录 「word」 并跳出
// s = 「ants」 vs 「wood」: diff = 4; vs 「joke」: diff = 4 -> 均 >= 3 -> 舍弃
// 返回 [「word」]
//
// 【复杂度分析】
// - 时间复杂度：O(m * n * L)，其中 m、n 分别为 queries 与 dictionary 长度，L 为单词长度。
// - 空间复杂度：O(1)（不计返回值数组占用空间）。
// ============================================================================

public class Solution {
    public IList<string> TwoEditWords(string[] queries, string[] dictionary) {
        var ans = new List<string>();
        foreach (var s in queries) {
            foreach (var t in dictionary) {
                int cnt = 0;
                for (int i = 0; i < s.Length; i++) {
                    // 逐位比较统计两单词的差异字符数
                    if (s[i] != t[i]) {
                        cnt++;
                    }
                }
                // 差异数小于 3 即满足两次编辑以内，加入结果并跳出内层循环
                if (cnt < 3) {
                    ans.Add(s);
                    // 找到首个匹配字典词后立即停止继续比对
                    break;
                }
            }
        }
        return ans;
    }
}