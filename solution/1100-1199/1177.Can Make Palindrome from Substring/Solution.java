// clang-format off
// ============================================================================
// 1177. 构建回文串检测 - 方法一：前缀和
// 【算法思路】
// 子串可任意重排，因此能否在至多 k 次替换后变为回文串，只取决于子串中出现奇数次的字母种数 x：每次替换可将两个奇数频次字母配对消去，故最少需要 ⌊x / 2⌋ 次替换。
// 预处理 26 维前缀和数组 ss，其中 ss[i][j] 表示前 i 个字符中字母 j 的出现次数；对每次查询 [l, r, k]，统计区间内奇数频次字母个数 x，判断 ⌊x / 2⌋ ≤ k。
// 【图示推演】
// 以 s = 「abcda」, query = [0, 3, 1]（子串 「abcd」）为例：
//   各字母频次: a:1, b:1, c:1, d:1 -> 奇数频次字母数 x = 4
//   最少替换次数 = 4 // 2 = 2 > k(1) -> false
//   若 query = [0, 4, 1]（子串 「abcda」）：a:2, b:1, c:1, d:1 -> x = 3, 3 // 2 = 1 ≤ 1 -> true。
// 【复杂度分析】
// 时间复杂度：O((n + m) * C)，n 为串长，m 为查询数，C = 26；空间复杂度：O(n * C)。
// ============================================================================
// clang-format on

class Solution {
    public List<Boolean> canMakePaliQueries(String s, int[][] queries) {
        int n = s.length();
        int[][] ss = new int[n + 1][26];
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j < 26; ++j) {
                ss[i][j] = ss[i - 1][j];
            }
            // 递推维护 26 个字母的前缀频次数组
            ss[i][s.charAt(i - 1) - 'a']++;
        }
        List<Boolean> ans = new ArrayList<>();
        for (var q : queries) {
            int l = q[0], r = q[1], k = q[2];
            int x = 0;
            for (int j = 0; j < 26; ++j) {
                // 用前缀和差分判断每个字母在 [l, r] 内频次的奇偶性
                x += (ss[r + 1][j] - ss[l][j]) & 1;
            }
            // 奇数频次字母数的一半不超过 k 即可构造回文
            ans.add(x / 2 <= k);
        }
        return ans;
    }
}