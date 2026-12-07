// clang-format off
// ============================================================================
// 809. 情感丰富的文字 - 方法一：遍历计数 + 双指针
// 【题目描述】
// 有时候人们会用重复写一些字母来表示额外的感受，比如 "hello" -> "heeellooo", "hi" -> "hiii"。我们将相邻字母都相同的一串字符定义为相同字母组，例如："h", "eee", "ll", "ooo"。
//
// 对于一个给定的字符串 S ，如果另一个单词能够通过将一些字母组扩张从而使其和 S 相同，我们将这个单词定义为可扩张的（stretchy）。扩张操作定义如下：选择一个字母组（包含字母 c ），然后往其中添加相同的字母 c 使其长度达到 3 或以上。
//
// 例如，以 "hello" 为例，我们可以对字母组 "o" 扩张得到 "hellooo"，但是无法以同样的方法得到 "helloo" 因为字母组 "oo" 长度小于 3。此外，我们可以进行另一种扩张 "ll" -> "lllll" 以获得 "helllllooo"。如果 s = "helllllooo"，那么查询词 "hello" 是可扩张的，因为可以对它执行这两种扩张操作使得 query = "hello" -> "hellooo" -> "helllllooo" = s。
//
// 输入一组查询单词，输出其中可扩张的单词数量。
//
// 示例：
//
// 输入：
// s = "heeellooo"
// words = ["hello", "hi", "helo"]
// 输出：1
// 解释：
// 我们能通过扩张 "hello" 的 "e" 和 "o" 来得到 "heeellooo"。
// 我们不能通过扩张 "helo" 来得到 "heeellooo" 因为 "ll" 的长度小于 3 。
//
// 提示：
//
// - 1 <= s.length, words.length <= 100
//
// - 1 <= words[i].length <= 100
//
// - s 和所有在 words 中的单词都只由小写字母组成。
//
// 【算法思路】
// 对 words 中的每个候选单词 t，利用双指针 i、j 分别同步扫描目标串 s 和单词 t 的连续相同字符段。
// 若某段字符不同，则无法扩张；否则统计该字符在 s 中的连续长度 c1 和在 t 中的连续长度 c2。
// 扩张操作只能将字符组长度增加到至少 3，因此若 c1 < c2，或 c1 < 3 且 c1 != c2，均不合法。两指针同时到达末尾时匹配成功。
// 【图示推演】
// 示例：s = 「heeellooo」，t = 「hello」
//   段1: s=「h」(c1=1), t=「h」(c2=1) -> c1==c2, 合法
//   段2: s=「eee」(c1=3), t=「e」(c2=1) -> c1>=c2 且 c1>=3, 合法
//   段3: s=「ll」(c1=2), t=「ll」(c2=2) -> c1==c2, 合法
//   段4: s=「ooo」(c1=3), t=「o」(c2=1) -> c1>=c2 且 c1>=3, 合法 -> 匹配成功
// 【复杂度分析】
// 时间复杂度：O(n * m + sum(w_i))，其中 n 为 s 的长度，m 为 words 的长度，w_i 为第 i 个单词长度。
// 空间复杂度：O(1)，双指针扫描仅需常数级额外空间。
// ============================================================================
// clang-format on

class Solution {
    public int expressiveWords(String s, String[] words) {
        int ans = 0;
        for (String t : words) {
            if (check(s, t)) {
                ++ans;
            }
        }
        return ans;
    }

    private boolean check(String s, String t) {
        int m = s.length(), n = t.length();
        if (n > m) {
            return false;
        }
        int i = 0, j = 0;
        while (i < m && j < n) {
            // 字符不匹配时无法扩张，直接返回 false
            if (s.charAt(i) != t.charAt(j)) {
                return false;
            }
            int k = i;
            // 计算 s 中当前连续相同字符的长度 c1
            while (k < m && s.charAt(k) == s.charAt(i)) {
                ++k;
            }
            int c1 = k - i;
            i = k;
            k = j;
            // 计算 t 中当前连续相同字符的长度 c2
            while (k < n && t.charAt(k) == t.charAt(j)) {
                ++k;
            }
            int c2 = k - j;
            j = k;
            // 校验扩张合法性：不能变短，且长度小于 3 时必须原样相等
            if (c1 < c2 || (c1 < 3 && c1 != c2)) {
                return false;
            }
        }
        return i == m && j == n;
    }
}