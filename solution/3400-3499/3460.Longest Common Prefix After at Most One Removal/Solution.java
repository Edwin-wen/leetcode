// clang-format off
// ============================================================================
// 3460. 最多删除一次后的最长公共前缀 - 方法一：双指针
//
// 【算法思路】
// 用双指针 i、j 分别指向 s 和 t 的当前字符，用布尔标记 rem 记录是否已使用过一次删除机会。
// 若 s[i] == t[j]，两指针同时右移；若首次失配（rem == false），贪心地删除 s[i]（仅右移 i 并置 rem = true）；若再次失配则立即结束循环，此时 j 即为最长公共前缀长度。
//
// 【图示推演】
// 示例: s = 「madxa」, t = 「madam」
//   i=0,1,2 与 j=0,1,2 均匹配 「mad」 -> j=3
//   i=3('x') != j=3('a') -> 消耗删除机会 rem=true, 仅 i->4
//   i=4('a') == j=3('a') -> 匹配, i->5, j->4
// 循环结束，返回 j = 4。
//
// 【复杂度分析】
// 时间复杂度：O(min(n, m))，双指针最多各推进一次。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int longestCommonPrefix(String s, String t) {
        int n = s.length(), m = t.length();
        int i = 0, j = 0;
        boolean rem = false;
        while (i < n && j < m) {
            if (s.charAt(i) != t.charAt(j)) {
                // 首次失配时消耗唯一一次删除机会跳过 s[i]，再次失配则终止
                if (rem) {
                    break;
                }
                rem = true;
            } else {
                // 字符匹配成功，t 的指针 j 前进一位
                ++j;
            }
            // 无论匹配还是删除 s[i]，指针 i 均右移一位
            ++i;
        }
        return j;
    }
}
