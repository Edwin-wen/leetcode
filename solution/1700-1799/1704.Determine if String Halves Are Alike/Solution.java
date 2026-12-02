// clang-format off
// ============================================================================
// 1704. 判断字符串的两半是否相似 - 方法一：计数
// 【算法思路】
// 将大小写共 10 个元音字母存入集合 vowels，记半长 n = s.length / 2。
// 同步遍历前半段下标 i 与后半段下标 i + n：前半段遇到元音则 cnt 加 1，后半段遇到元音则 cnt 减 1；最终 cnt == 0 当且仅当两半元音数相等。
// 【图示推演】
// 以 s = 「book」 为例，n = 2：
// i = 0: s[0]='b'(+0), s[2]='o'(-1) -> cnt = -1
// i = 1: s[1]='o'(+1), s[3]='k'(-0) -> cnt = 0
// cnt == 0 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(1)（元音集合大小固定为 10）。
// ============================================================================
// clang-format on

class Solution {
    public boolean halvesAreAlike(String s) {
        Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U');
        int n = s.length() >> 1;
        int cnt = 0;
        for (int i = 0; i < n; ++i) {
            // 前半段出现元音计数加 1
            cnt += vowels.contains(s.charAt(i)) ? 1 : 0;
            // 后半段出现元音计数减 1
            cnt -= vowels.contains(s.charAt(i + n)) ? 1 : 0;
        }
        return cnt == 0;
    }
}