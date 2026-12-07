// clang-format off
// ============================================================================
// 1639. 通过给定词典构造目标字符串的方案数 - 方法二：预处理 + 前缀动态规划
// 【题目描述】
// 给你一个字符串列表 words 和一个目标字符串 target 。words 中所有字符串都 长度相同 。
//
// 你的目标是使用给定的 words 字符串列表按照下述规则构造 target ：
//
// - 从左到右依次构造 target 的每一个字符。
//
// - 为了得到 target 第 i 个字符（下标从 0 开始），当 target[i] = words[j][k] 时，你可以使用 words 列表中第 j 个字符串的第 k 个字符。
//
// - 一旦你使用了 words 中第 j 个字符串的第 k 个字符，你不能再使用 words 字符串列表中任意单词的第 x 个字符（x ）。也就是说，所有单词下标小于等于 k 的字符都不能再被使用。
//
// - 请你重复此过程直到得到目标字符串 target 。
//
// 请注意， 在构造目标字符串的过程中，你可以按照上述规定使用 words 列表中 同一个字符串 的 多个字符 。
//
// 请你返回使用 words 构造 target 的方案数。由于答案可能会很大，请对 10^9 + 7 取余 后返回。
//
// （译者注：此题目求的是有多少个不同的 k 序列，详情请见示例。）
//
// 示例 1：
//
// 输入：words = ["acca","bbbb","caca"], target = "aba"
// 输出：6
// 解释：总共有 6 种方法构造目标串。
// "aba" -> 下标为 0 ("acca")，下标为 1 ("bbbb")，下标为 3 ("caca")
// "aba" -> 下标为 0 ("acca")，下标为 2 ("bbbb")，下标为 3 ("caca")
// "aba" -> 下标为 0 ("acca")，下标为 1 ("bbbb")，下标为 3 ("acca")
// "aba" -> 下标为 0 ("acca")，下标为 2 ("bbbb")，下标为 3 ("acca")
// "aba" -> 下标为 1 ("caca")，下标为 2 ("bbbb")，下标为 3 ("acca")
// "aba" -> 下标为 1 ("caca")，下标为 2 ("bbbb")，下标为 3 ("caca")
//
// 示例 2：
//
// 输入：words = ["abba","baab"], target = "bab"
// 输出：4
// 解释：总共有 4 种不同形成 target 的方法。
// "bab" -> 下标为 0 ("baab")，下标为 1 ("baab")，下标为 2 ("abba")
// "bab" -> 下标为 0 ("baab")，下标为 1 ("baab")，下标为 3 ("baab")
// "bab" -> 下标为 0 ("baab")，下标为 2 ("baab")，下标为 3 ("baab")
// "bab" -> 下标为 1 ("abba")，下标为 2 ("baab")，下标为 3 ("baab")
//
// 示例 3：
//
// 输入：words = ["abcd"], target = "abcd"
// 输出：1
//
// 示例 4：
//
// 输入：words = ["abab","baba","abba","baab"], target = "abba"
// 输出：16
//
// 提示：
//
// - 1
//
// - 1
//
// - words 中所有单词长度相同。
//
// - 1
//
// - words[i] 和 target 都仅包含小写英文字母。
//
// 【算法思路】
// 先预处理 cnt[j][c] 表示第 j 列中字母 c 出现的次数。
// 定义 f[i][j] 表示只使用前 j 列构造 target 前 i 个字符的方案数，边界 f[0][j] = 1（构造空串恒有 1 种方案）。
// 状态转移：不选第 j-1 列为 f[i][j - 1]，选第 j-1 列匹配 target[i-1] 为 f[i - 1][j - 1] * cnt[j - 1][target[i - 1]]，两者相加取模，最终答案为 f[m][n]。
// 【图示推演】
// words = [「acca」,「bbbb」,「caca」], target = 「aba」
// 初始化 f[0][0..4] = 1
// i=1('a'): f[1][1]=1, f[1][2]=2, f[1][3]=2, f[1][4]=4
// i=2('b'): f[2][2]=1, f[2][3]=3, f[2][4]=5
// i=3('a'): f[3][4] = f[3][3] + f[2][3] * cnt[3]['a'] = 0 + 3 * 2 = 6
// 【复杂度分析】
// 时间复杂度：O(L * n + m * n)，其中 L 为单词数，n 为单词长度，m 为 target 长度。
// 空间复杂度：O(m * n + n * 26)，用于二维 DP 表和列字符频次表。
// ============================================================================
// clang-format on

class Solution {
public:
    int numWays(vector<string>& words, string target) {
        int m = target.size(), n = words[0].size();
        const int mod = 1e9 + 7;
        long long f[m + 1][n + 1];
        memset(f, 0, sizeof(f));
        // 初始化空前缀方案数为 1
        fill(f[0], f[0] + n + 1, 1);
        vector<vector<int>> cnt(n, vector<int>(26));
        for (auto& w : words) {
            for (int j = 0; j < n; ++j) {
                // 预处理每一列中各个小写字母的出现次数
                ++cnt[j][w[j] - 'a'];
            }
        }
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                // 转移：不选第 j-1 列 + 选第 j-1 列匹配 target[i-1]
                f[i][j] = f[i][j - 1] + f[i - 1][j - 1] * cnt[j - 1][target[i - 1] - 'a'];
                f[i][j] %= mod;
            }
        }
        return f[m][n];
    }
};