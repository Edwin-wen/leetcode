// clang-format off
// ============================================================================
// 2273. 移除字母异位词后的结果数组 - 方法一：模拟
//
// 【题目描述】
// 给你一个下标从 0 开始的字符串数组 words ，其中 words[i] 由小写英文字符组成。
//
// 在一步操作中，需要选出任一下标 i ，从 words 中 删除 words[i] 。其中下标 i 需要同时满足下述两个条件：
//
// - 0 < i < words.length
//
// - words[i - 1] 和 words[i] 是 字母异位词 。
//
// 只要可以选出满足条件的下标，就一直执行这个操作。
//
// 在执行所有操作后，返回 words 。可以证明，按任意顺序为每步操作选择下标都会得到相同的结果。
//
// 字母异位词 是由重新排列源单词的字母得到的一个新单词，所有源单词中的字母通常恰好只用一次。例如，"dacb" 是 "abdc" 的一个字母异位词。
//
// 示例 1：
//
// 输入：words = ["abba","baba","bbaa","cd","cd"]
// 输出：["abba","cd"]
// 解释：
// 获取结果数组的方法之一是执行下述步骤：
// - 由于 words[2] = "bbaa" 和 words[1] = "baba" 是字母异位词，选择下标 2 并删除 words[2] 。
// 现在 words = ["abba","baba","cd","cd"] 。
// - 由于 words[1] = "baba" 和 words[0] = "abba" 是字母异位词，选择下标 1 并删除 words[1] 。
// 现在 words = ["abba","cd","cd"] 。
// - 由于 words[2] = "cd" 和 words[1] = "cd" 是字母异位词，选择下标 2 并删除 words[2] 。
// 现在 words = ["abba","cd"] 。
// 无法再执行任何操作，所以 ["abba","cd"] 是最终答案。
//
// 示例 2：
//
// 输入：words = ["a","b","c","d","e"]
// 输出：["a","b","c","d","e"]
// 解释：
// words 中不存在互为字母异位词的两个相邻字符串，所以无需执行任何操作。
//
// 提示：
//
// - 1 <= words.length <= 100
//
// - 1 <= words[i].length <= 10
//
// - words[i] 由小写英文字母组成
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
