// clang-format off
// ============================================================================
// 389. 找不同 - 方法二：ASCII 码求和做差
//
// 【算法思路】
// 由于 t 仅比 s 多出一个字符且其余字符完全相同，
// 将 t 中所有字符的 ASCII 码之和减去 s 中所有字符的 ASCII 码之和，
// 所有共有字符的码值相互抵消，剩下的差值恰好就是被添加字符的 ASCII 码。
//
// 【图示推演】
// 示例 s = 「ab」, t = 「acb」：
//   sum(s) = 97 + 98 = 195
//   sum(t) = 97 + 99 + 98 = 294
//   chr(294 - 195) = chr(99) = 'c'。
//
// 【复杂度分析】
// 时间复杂度：O(n)，遍历两字符串各一次；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public char findTheDifference(String s, String t) {
        int ss = 0;
        for (int i = 0; i < t.length(); ++i) {
            // 累加字符串 t 的字符码点总和
            ss += t.charAt(i);
        }
        for (int i = 0; i < s.length(); ++i) {
            // 减去字符串 s 的字符码点总和，差值强转为 char 即答案
            ss -= s.charAt(i);
        }
        return (char) ss;
    }
}