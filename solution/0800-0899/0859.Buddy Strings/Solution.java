// clang-format off
// ============================================================================
// 859. 亲密字符串 - 方法一：字符统计与差异计数
// 【算法思路】
// 两字符串长度必须相同且各字母出现频次完全一致，否则无论怎样交换 s 中的字符都无法变成 goal。
// 在频次相等的前提下统计对应下标字符不同的位置个数 diff：
// 1）若 diff == 2，交换这两处字符即可使两串完全相等；2）若 diff == 0，只有当字符串中存在至少一个出现次数大于 1 的字母时，才可交换两个相同字符保持串不变。
//
// 【图示推演】
// 示例 A: s = 「ab」, goal = 「ba」 ─> 频次相同, diff = 2 ─> 交换 0,1 得 「ba」 ─> true
// 示例 B: s = 「ab」, goal = 「ab」 ─> 频次相同, diff = 0, 最大频次=1 ─> 无法交换 ─> false
// 示例 C: s = 「aa」, goal = 「aa」 ─> 频次相同, diff = 0, 「a」 频次=2>1 ─> true
//
// 【复杂度分析】
// 时间复杂度：O(n + C)，n 为字符串长度，C = 26 为字符集大小。
// 空间复杂度：O(C)，用于记录两个字符串的字母频次数组。
// ============================================================================
// clang-format on

class Solution {
    public boolean buddyStrings(String s, String goal) {
        int m = s.length(), n = goal.length();
        if (m != n) {
            return false;
        }
        int diff = 0;
        int[] cnt1 = new int[26];
        int[] cnt2 = new int[26];
        for (int i = 0; i < n; ++i) {
            int a = s.charAt(i), b = goal.charAt(i);
            // 一次遍历记录频数数组 cnt1、cnt2 与不同位置数 diff
            ++cnt1[a - 'a'];
            ++cnt2[b - 'a'];
            if (a != b) {
                ++diff;
            }
        }
        boolean f = false;
        // 判断频次分布是否相同并标记是否存在重复字母 f
        for (int i = 0; i < 26; ++i) {
            if (cnt1[i] != cnt2[i]) {
                return false;
            }
            if (cnt1[i] > 1) {
                f = true;
            }
        }
        // diff==2 可直接互换对齐；diff==0 则要求存在重复字符
        return diff == 2 || (diff == 0 && f);
    }
}