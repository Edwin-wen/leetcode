// clang-format off
// ============================================================================
// 1684. 统计一致字符串的数目 - 方法一：哈希表或数组
//
// 【算法思路】
// 使用长度为 26 的布尔数组（或哈希集合）记录 allowed 中出现的所有小写字母。
// 遍历 words 中的每个单词，逐字符检查是否都在允许集合中；若全部满足则一致字符串计数加一。
//
// 【图示推演】
// 以 allowed = 「ab」, words = [「ad」, 「aaab」, 「baa」] 为例：
//   允许集合 s = {'a', 'b'}
//   「ad」 含 'd'∉s -> 不一致；「aaab」 全在 s -> +1；「baa」 全在 s -> +1
//   最终返回一致字符串数目 2
//
// 【复杂度分析】
// 时间复杂度：O(m)，其中 m 为 allowed 与 words 所有字符总长度。
// 空间复杂度：O(C)，字符集大小 C = 26。
// ============================================================================
// clang-format on

class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        // 布尔数组记录 allowed 中的允许字符
        boolean[] s = new boolean[26];
        for (char c : allowed.toCharArray()) {
            s[c - 'a'] = true;
        }
        int ans = 0;
        for (String w : words) {
            // 检查当前单词是否所有字符均合法
            if (check(w, s)) {
                ++ans;
            }
        }
        return ans;
    }

    private boolean check(String w, boolean[] s) {
        for (int i = 0; i < w.length(); ++i) {
            // 出现非法字符立即返回 false
            if (!s[w.charAt(i) - 'a']) {
                return false;
            }
        }
        return true;
    }
}