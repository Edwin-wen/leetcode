// clang-format off
// ============================================================================
// 1832. 判断句子是否为全字母句 - 方法一：数组 / 集合计数
//
// 【算法思路】
// 全字母句要求 26 个小写英文字母均至少出现一次。
// 遍历字符串 sentence，用长度为 26 的布尔数组（或哈希集合）记录出现过的字母，
// 最后检查是否全部 26 个字母均已出现即可。
//
// 【图示推演】
// 示例: sentence = 「leetcode」
//   记录出现字母: l, e, t, c, o, d (共 6 种)
//   检查 26 个字母 -> 'a' 未出现 -> 返回 false。
//
// 【复杂度分析】
// 时间复杂度：O(n + C)，遍历字符串 O(n)，检查字符集 O(C)，其中 C = 26。
// 空间复杂度：O(C)，存储长度为 26 的标记数组或集合。
// ============================================================================
// clang-format on

class Solution {
    public boolean checkIfPangram(String sentence) {
        boolean[] vis = new boolean[26];
        for (int i = 0; i < sentence.length(); ++i) {
            // 标记每个出现过的小写字母
            vis[sentence.charAt(i) - 'a'] = true;
        }
        for (boolean v : vis) {
            // 若存在未出现的字母则返回 false
            if (!v) {
                return false;
            }
        }
        return true;
    }
}