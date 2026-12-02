// clang-format off
// ============================================================================
// 1100. 长度为 K 的无重复字符子串 - 方法一：滑动窗口 + 哈希表
//
// 【算法思路】
// 维护一个长度为 k 的定长滑动窗口，并用哈希表 cnt 记录窗口内各字符的出现频次。若字符串长度小于 k 则直接返回 0。
// 窗口右移时，将新进入的右侧字符 s[i] 计数加 1，将离开的左侧字符 s[i - k] 计数减 1（归零则从哈希表中删除）；当且仅当哈希表中不同键的数量恰等于 k 时，说明窗口内无重复字符，答案加 1。
//
// 【图示推演】
// s = 「havefunonleetcode」, k = 5
//   [havef]: cnt={h:1,a:1,v:1,e:1,f:1}, size=5 == 5 -> ans=1
//   [avefu]: 'h'出 'u'进, size=5 == 5 -> ans=2
//   [vefun]: 'a'出 'n'进, size=5 == 5 -> ans=3
//   ... 遇到含重复字母的子串如 [funon] 时 size=4 < 5，不计入
// 最终满足条件的子串共 6 个
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(min(k, |Σ|))，其中 n 为字符串长度，|Σ| = 26 为字符集大小。
// ============================================================================
// clang-format on

class Solution {
    public int numKLenSubstrNoRepeats(String s, int k) {
        int n = s.length();
        // 长度不足 k 时直接返回 0
        if (n < k) {
            return 0;
        }
        Map<Character, Integer> cnt = new HashMap<>(k);
        // 初始化前 k 个字符构成的首个窗口
        for (int i = 0; i < k; ++i) {
            cnt.merge(s.charAt(i), 1, Integer::sum);
        }
        int ans = cnt.size() == k ? 1 : 0;
        // 每次右移一格，入窗加 1、出窗减 1（归零移除），依据哈希表键数判定无重复
        for (int i = k; i < n; ++i) {
            cnt.merge(s.charAt(i), 1, Integer::sum);
            if (cnt.merge(s.charAt(i - k), -1, Integer::sum) == 0) {
                cnt.remove(s.charAt(i - k));
            }
            ans += cnt.size() == k ? 1 : 0;
        }
        return ans;
    }
}