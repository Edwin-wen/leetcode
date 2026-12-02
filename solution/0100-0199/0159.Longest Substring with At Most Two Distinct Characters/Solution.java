// clang-format off
// ============================================================================
// 159. 至多包含两个不同字符的最长子串 - 方法一：哈希表 + 滑动窗口
//
// 【算法思路】
// 维护一个左右边界分别为 j 和 i 的滑动窗口，并用哈希表 cnt 记录窗口内各字符的出现频次。
// 1. 右指针 i 不断向右扩展，将 s[i] 纳入窗口并累加其计数；
// 2. 当哈希表键值种类数超过 2 时，说明窗口非法，持续右移左指针 j 并扣减 s[j] 计数，若计数归零则从哈希表中移除该键；
// 3. 此时窗口 [j, i] 必至多包含 2 种字符，更新最大窗口长度 ans = max(ans, i - j + 1)。
//
// 【图示推演】
// 以 s = 「eceba」 为例：
// i=0 ('e'): cnt={e:1}, len=1
// i=1 ('c'): cnt={e:1, c:1}, len=2
// i=2 ('e'): cnt={e:2, c:1}, len=3 (ans=3)
// i=3 ('b'): cnt={e:2, c:1, b:1} 种类=3 -> 移左指针 j=0('e'), j=1('c') -> cnt={e:1, b:1}, j=2, len=2
// i=4 ('a'): 收缩至 cnt={b:1, a:1}, j=3, len=2 => 最终返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n)，左右指针各自单调向右遍历字符串最多 n 次。
// 空间复杂度：O(1)，哈希表最多同时包含 3 个不同字符键。
// ============================================================================
// clang-format on

class Solution {
    public int lengthOfLongestSubstringTwoDistinct(String s) {
        Map<Character, Integer> cnt = new HashMap<>();
        int n = s.length();
        int ans = 0;
        for (int i = 0, j = 0; i < n; ++i) {
            // 右边界字符入窗并增加计数
            char c = s.charAt(i);
            cnt.put(c, cnt.getOrDefault(c, 0) + 1);
            // 若种类超限则不断移动左边界直到种类数 <= 2
            while (cnt.size() > 2) {
                char t = s.charAt(j++);
                cnt.put(t, cnt.get(t) - 1);
                // 计数清零时移除对应键以正确维护 Map 大小
                if (cnt.get(t) == 0) {
                    cnt.remove(t);
                }
            }
            // 记录合法窗口的最大宽度
            ans = Math.max(ans, i - j + 1);
        }
        return ans;
    }
}