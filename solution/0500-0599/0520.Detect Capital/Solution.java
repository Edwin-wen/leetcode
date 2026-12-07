// clang-format off
// ============================================================================
// 520. 检测大写字母 - 方法一：统计大写字母个数
//
// 【题目描述】
// 我们定义，在以下情况时，单词的大写用法是正确的：
//
// - 全部字母都是大写，比如 "USA" 。
//
// - 所有字母都不是大写，比如 "leetcode" 。
//
// - 只有首字母大写， 比如 "Google" 。
//
// 给你一个字符串 word 。如果大写用法正确，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：word = "USA"
// 输出：true
//
// 示例 2：
//
// 输入：word = "FlaG"
// 输出：false
//
// 提示：
//
// - 1 <= word.length <= 100
//
// - word 由小写和大写英文字母组成
//
// 【算法思路】
// 统计字符串 word 中大写字母的个数 cnt。合法的大小写形式有且仅有三种情况：
// 1）cnt == 0（全小写）；2）cnt == len(word)（全大写）；3）cnt == 1 且 word[0] 为大写（仅首字母大写）。满足其一即返回 true。
//
// 【图示推演】
// 「USA」：cnt = 3 == len(3) -> true
// 「leetcode」：cnt = 0 -> true
// 「Google」：cnt = 1 且 word[0]=='G' 大写 -> true
// 「FlaG」：cnt = 2，既非 0 也非 4 且非 1 -> false
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)。
// ============================================================================
// clang-format on

class Solution {
    public boolean detectCapitalUse(String word) {
        int cnt = 0;
        // 单次遍历累计大写字母数量 cnt
        for (char c : word.toCharArray()) {
            if (Character.isUpperCase(c)) {
                ++cnt;
            }
        }
        // 若全小写、全大写或仅首位大写则返回 true
        return cnt == 0 || cnt == word.length()
            || (cnt == 1 && Character.isUpperCase(word.charAt(0)));
    }
}