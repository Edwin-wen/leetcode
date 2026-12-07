// clang-format off
// ============================================================================
// 3571. 最短超级串 II - 方法一：枚举最大重叠
// 【算法思路】
// 先保证 s1 是较短串（若 |s1| > |s2| 则交换参数）。若 s1 已经是 s2 的子串，直接返回 s2。
// 否则按重叠长度从大到小（即非重叠前缀长度 i 从 0 到 m-1）枚举：检查 s1 的后缀 s1[i:] 是否为 s2 的前缀，或 s1 的前缀 s1[:m-i] 是否为 s2 的后缀，首次命中即为最长重叠拼接；若无重叠则返回 s1 + s2。
// 【图示推演】
// 以 s1 = 「aba」, s2 = 「bab」 为例（m = 3, n = 3，互不包含）：
// i = 0: 检查 s1[0:]=「aba」 是否为 s2 前缀(否)，s1[:3]=「aba」 是否为 s2 后缀(否)
// i = 1: 检查 s1[1:]=「ba」 是否为 s2=「bab」 前缀(是！) -> 返回 s1[:1] + s2 = 「a」 + 「bab」 = 「abab」。
// 【复杂度分析】
// 时间复杂度：O(m · n)，外层枚举至多 m 次，每次前后缀匹配耗时 O(m)。
// 空间复杂度：O(m + n)，用于切片或拼接返回结果字符串。
// ============================================================================
// clang-format on

class Solution {
public:
    string shortestSuperstring(string s1, string s2) {
        int m = s1.size(), n = s2.size();
        // 保证 s1 为较短字符串，简化后续包含与重叠判断
        if (m > n) {
            return shortestSuperstring(s2, s1);
        }
        // 若 s1 已是 s2 的子串，直接返回 s2
        if (s2.find(s1) != string::npos) {
            return s2;
        }
        for (int i = 0; i < m; ++i) {
            // 枚举最大重叠：s1 后缀与 s2 前缀重合，拼接 s1 前缀与 s2
            if (s2.find(s1.substr(i)) == 0) {
                return s1.substr(0, i) + s2;
            }
            // 枚举最大重叠：s1 前缀与 s2 后缀重合，拼接 s2 与 s1 后缀
            if (s2.rfind(s1.substr(0, m - i)) == s2.size() - (m - i)) {
                return s2 + s1.substr(m - i);
            }
        }
        return s1 + s2;
    }
};
