// clang-format off
// ============================================================================
// 2273. 移除字母异位词后的结果数组 - 方法一：模拟
//
// 【算法思路】
// 连续互为字母异位词的一组单词，最终只会保留该组中的第一个单词。
// 先将 words[0] 加入结果数组，随后从 i = 1 开始顺序遍历：只要 words[i] 与前一个单词 words[i - 1] 不是字母异位词，就将 words[i] 加入答案。
// 辅助函数 check(s, t) 通过比较长度及 26 个字母的频次差来判断 s 与 t 是否不为字母异位词。
//
// 【图示推演】
// 以 words = [「abba」, 「baba」, 「bbaa」, 「cd」, 「cd」] 为例：
//   初始化 ans = [「abba」]
//   i=1: 「abba」 与 「baba」 是异位词 -> 跳过
//   i=2: 「baba」 与 「bbaa」 是异位词 -> 跳过
//   i=3: 「bbaa」 与 「cd」 不是异位词 -> 加入 「cd」, ans = [「abba」, 「cd」]
//   i=4: 「cd」 与 「cd」 是异位词 -> 跳过，最终返回 [「abba」, 「cd」]
//
// 【复杂度分析】
// 时间复杂度：O(L)，其中 L 为数组 words 中所有字符串的总长度。
// 空间复杂度：O(|Sigma|)，仅需长度为 26 的计数数组（不计返回值空间）。
// ============================================================================
// clang-format on

class Solution {
    public List<String> removeAnagrams(String[] words) {
        List<String> ans = new ArrayList<>();
        ans.add(words[0]);
        for (int i = 1; i < words.length; ++i) {
            // 当前词与前一个词不为异位词时才保留到结果列表
            if (check(words[i - 1], words[i])) {
                ans.add(words[i]);
            }
        }
        return ans;
    }

    private boolean check(String s, String t) {
        // 长度不同必不为字母异位词，直接返回 true
        if (s.length() != t.length()) {
            return true;
        }
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); ++i) {
            ++cnt[s.charAt(i) - 'a'];
        }
        for (int i = 0; i < t.length(); ++i) {
            // 若 t 中某字符频次超过 s，说明不是字母异位词
            if (--cnt[t.charAt(i) - 'a'] < 0) {
                return true;
            }
        }
        return false;
    }
}
