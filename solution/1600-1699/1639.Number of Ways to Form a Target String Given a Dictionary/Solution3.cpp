// clang-format off
// ============================================================================
// 1639. 通过给定词典构造目标字符串的方案数 - 方法三：预处理 + 后缀动态规划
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
// 将方法一的记忆化搜索改写为自底向上的后缀动态规划，避免递归深度达到 n 时触发栈溢出。
// 先预处理 cnt[j][c] 统计第 j 列各字母出现次数；定义 f[i][j] 表示从第 j 列起构造 target[i..] 的方案数，初始化边界 f[m][j] = 1。
// 按 i 从 m-1 到 0、j 从 n-1 到 0 逆序填表：f[i][j] = (f[i][j + 1] + f[i + 1][j + 1] * cnt[j][target[i]]) % mod，最终返回 f[0][0]。
// 【图示推演】
// 边界: f[m][0..n] = 1, 其余为 0
// 逆序转移: (i, j) 依赖右侧 (i, j+1) 与右下 (i+1, j+1)
//   f[i][j] <-- f[i][j+1] (跳过第 j 列)
//           <-- f[i+1][j+1] * cnt[j][target[i]] (选用第 j 列)
// 最终 f[0][0] 即为总方案数
// 【复杂度分析】
// 时间复杂度：O(L * n + m * n)，其中 L 为单词数，n 为单词长度，m 为 target 长度。
// 空间复杂度：O(m * n + n * 26)，用于二维 DP 表和列字符频次表。
// ============================================================================
// clang-format on

class Solution {
public:
    int numWays(vector<string>& words, string target) {
        const int mod = 1e9 + 7;
        int m = target.size(), n = words[0].size();
        vector<vector<int>> cnt(n, vector<int>(26));
        for (auto& w : words) {
            for (int j = 0; j < n; ++j) {
                // 预处理每一列中各个小写字母的出现次数
                ++cnt[j][w[j] - 'a'];
            }
        }
        vector<vector<int>> f(m + 1, vector<int>(n + 1));
        for (int j = 0; j <= n; ++j) {
            // 边界：target 匹配完毕时任意列位置均有 1 种方案
            f[m][j] = 1;
        }
        for (int i = m - 1; i >= 0; --i) {
            for (int j = n - 1; j >= 0; --j) {
                // 逆序转移：跳过第 j 列 + 使用第 j 列匹配 target[i]
                long long ans = f[i][j + 1];
                ans += 1LL * f[i + 1][j + 1] * cnt[j][target[i] - 'a'];
                f[i][j] = ans % mod;
            }
        }
        return f[0][0];
    }
};
