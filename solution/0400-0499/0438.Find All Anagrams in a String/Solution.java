// clang-format off
// ============================================================================
// 438. 找到字符串中所有字母异位词 - 方法一：定长滑动窗口
//
// 【算法思路】
// 字母异位词的本质是两个等长字符串中每个字符的出现次数完全相同。
// 先用频次数组 cnt1 统计模式串 p（长度 n）的字母分布，再在主串 s（长度 m）上维护一个固定长度为 n 的滑动窗口计数 cnt2。
// 预处理前 n - 1 个字符后，右端每加入一个字符就比对 cnt1 与 cnt2 是否相等，相等则记录窗口左端下标 i - n + 1，随后移出窗口最左端字符。
//
// 【图示推演】
// 以 s = 「cbaebabacd」, p = 「abc」 (n = 3) 为例：
//   初始前 n-1 个字符: 「cb」 -> cnt2 = {b:1, c:1}
//   i=2 加入「a」 -> 窗口「cba」 -> cnt2 == cnt1 -> 记录起点 0 -> 移出「c」
//   i=3 加入「e」 -> 窗口「bae」 -> cnt2 != cnt1 -> 移出「b」
//   ... i=8 加入「c」 -> 窗口「bac」 -> cnt2 == cnt1 -> 记录起点 6
//
// 【复杂度分析】
// 时间复杂度：O(m * |Σ|)，m 为 s 的长度，|Σ| = 26 为每步比较计数数组的耗时。
// 空间复杂度：O(|Σ|)，两个长度为 26 的频次数组。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int m = s.length(), n = p.length();
        List<Integer> ans = new ArrayList<>();
        if (m < n) {
            return ans;
        }
        int[] cnt1 = new int[26];
        for (int i = 0; i < n; ++i) {
            ++cnt1[p.charAt(i) - 'a'];
        }
        int[] cnt2 = new int[26];
        // 预填前 n - 1 个字符进窗口
        for (int i = 0; i < n - 1; ++i) {
            ++cnt2[s.charAt(i) - 'a'];
        }
        for (int i = n - 1; i < m; ++i) {
            ++cnt2[s.charAt(i) - 'a'];
            // 比对当前窗口频次与目标频次数组是否一致
            if (Arrays.equals(cnt1, cnt2)) {
                ans.add(i - n + 1);
            }
            // 将窗口左边界字符移出计数
            --cnt2[s.charAt(i - n + 1) - 'a'];
        }
        return ans;
    }
}