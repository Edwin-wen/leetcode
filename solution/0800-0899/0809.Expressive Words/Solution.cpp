// clang-format off
// ============================================================================
// 809. 情感丰富的文字 - 方法一：遍历计数 + 双指针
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
public:
    int expressiveWords(string s, vector<string>& words) {
        auto check = [](string& s, string& t) -> int {
            int m = s.size(), n = t.size();
            if (n > m) return 0;
            int i = 0, j = 0;
            while (i < m && j < n) {
                // 当前连续段的字符必须一致，否则无法通过扩张得到
                if (s[i] != t[j]) return 0;
                int k = i;
                // 统计目标串 s 中当前字符的连续出现长度 c1
                while (k < m && s[k] == s[i]) ++k;
                int c1 = k - i;
                i = k, k = j;
                // 统计查询单词 t 中当前字符的连续出现长度 c2
                while (k < n && t[k] == t[j]) ++k;
                int c2 = k - j;
                j = k;
                // 若 s 中段更短，或 s 中段不足 3 且与 t 长度不等，则不能合法扩张
                if (c1 < c2 || (c1 < 3 && c1 != c2)) return 0;
            }
            return i == m && j == n;
        };

        int ans = 0;
        for (string& t : words) ans += check(s, t);
        return ans;
    }
};