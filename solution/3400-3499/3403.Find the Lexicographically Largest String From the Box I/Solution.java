// clang-format off
// ============================================================================
// 3403. 从盒子中找出字典序最大的字符串 I - 方法一：枚举左端点 + 贪心取最长
// 【题目描述】
// 给你一个字符串 word 和一个整数 numFriends。
//
// Alice 正在为她的 numFriends 位朋友组织一个游戏。游戏分为多个回合，在每一回合中：
//
// - word 被分割成 numFriends 个 非空 字符串，且该分割方式与之前的任意回合所采用的都 不完全相同 。
//
// - 所有分割出的字符串都会被放入一个盒子中。
//
// 在所有回合结束后，找出盒子中 字典序最大的 字符串。
//
// 示例 1：
//
// 输入: word = "dbca", numFriends = 2
//
// 输出: "dbc"
//
// 解释:
//
// 所有可能的分割方式为：
//
// - "d" 和 "bca"。
//
// - "db" 和 "ca"。
//
// - "dbc" 和 "a"。
//
// 示例 2：
//
// 输入: word = "gggg", numFriends = 4
//
// 输出: "g"
//
// 解释:
//
// 唯一可能的分割方式为："g", "g", "g", 和 "g"。
//
// 提示:
//
// - 1 <= word.length <= 5 * 10^3
//
// - word 仅由小写英文字母组成。
//
// - 1 <= numFriends <= word.length
//
// 【算法思路】
// 当 numFriends == 1 时无法分割，整串 word 即为答案。当 numFriends > 1 时，若固定某段子串的左端点为 i，由于相同前缀下子串越长字典序越大，应贪心地让该段尽可能长。
// 其余 numFriends - 1 个朋友至少各需 1 个非空字符，因此以 i 为起点的合法子串最大长度为 n - (numFriends - 1)（受限于末尾 n - i）。枚举所有左端点 i，截取对应最长合法子串并取字典序最大者即可。
// 【图示推演】
// 示例 1: word = 「dbca」, n = 4, numFriends = 2 -> 单段最大长度 = 4 - 1 = 3
// i=0: 截取 word[0:3] = 「dbc」
// i=1: 截取 word[1:4] = 「bca」
// i=2: 截取 word[2:4] = 「ca」; i=3: 「a」
// 比较字典序最大值 -> 返回 「dbc」
// 【复杂度分析】
// 时间复杂度：O(n^2)，枚举 n 个起点，每次截取与比较耗时 O(n)。空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public String answerString(String word, int numFriends) {
        // 只有 1 位朋友时无需分割，直接返回 word
        if (numFriends == 1) {
            return word;
        }
        int n = word.length();
        String ans = "";
        for (int i = 0; i < n; ++i) {
            // 固定左端点 i，贪心取最大允许长度 n - (numFriends - 1)
            String t = word.substring(i, Math.min(n, i + n - (numFriends - 1)));
            // 比较并保留字典序最大的候选子串
            if (ans.compareTo(t) < 0) {
                ans = t;
            }
        }
        return ans;
    }
}