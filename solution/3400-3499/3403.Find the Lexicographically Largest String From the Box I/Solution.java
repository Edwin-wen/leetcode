// clang-format off
// ============================================================================
// 3403. 从盒子中找出字典序最大的字符串 I - 方法一：枚举左端点 + 贪心取最长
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