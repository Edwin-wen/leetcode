// clang-format off
// ============================================================================
// 1639. 通过给定词典构造目标字符串的方案数 - 方法一：预处理 + 记忆化搜索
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
// words 中所有单词等长，同一列的字符可互换使用且列号必须严格递增。先预处理 cnt[j][c] 表示第 j 列中字母 c 出现的次数。
// 设计记忆化搜索 dfs(i, j) 表示从第 j 列开始构造 target[i..] 的方案数：若 i >= m 说明构造完成返回 1；若 j >= n 说明列已耗尽返回 0。
// 否则有两种转移：跳过第 j 列得 dfs(i, j + 1)，或使用第 j 列匹配 target[i] 得 dfs(i + 1, j + 1) * cnt[j][target[i]]，相加取模即可。
// 【图示推演】
// words = [「acca」,「bbbb」,「caca」], target = 「aba」
// 列计数 cnt: col0:{a:1,b:1,c:1}, col1:{b:1,c:1,a:1}, col2:{c:2,b:1}, col3:{a:2,b:1}
// dfs(0,0) -> 跳过col0: dfs(0,1)
//          -> 选col0('a',1次): 1 * dfs(1,1)
// 记忆化缓存 f[i][j] 避免重复计算，最终 dfs(0,0) = 6
// 【复杂度分析】
// 时间复杂度：O(L * n + m * n)，其中 L 为单词数，n 为单词长度，m 为 target 长度。
// 空间复杂度：O(m * n + n * 26)，用于记忆化缓存和列字符频次表。
// ============================================================================
// clang-format on

class Solution {
    private int m;
    private int n;
    private String target;
    private Integer[][] f;
    private int[][] cnt;
    private final int mod = (int) 1e9 + 7;

    public int numWays(String[] words, String target) {
        m = target.length();
        n = words[0].length();
        f = new Integer[m][n];
        this.target = target;
        cnt = new int[n][26];
        for (var w : words) {
            for (int j = 0; j < n; ++j) {
                // 预处理每一列中各个小写字母的出现次数
                cnt[j][w.charAt(j) - 'a']++;
            }
        }
        return dfs(0, 0);
    }

    private int dfs(int i, int j) {
        // target 已全部匹配完毕，返回 1 种有效方案
        if (i >= m) {
            return 1;
        }
        if (j >= n) {
            return 0;
        }
        if (f[i][j] != null) {
            return f[i][j];
        }
        // 跳过第 j 列或使用第 j 列匹配 target[i]，累加并取模
        long ans = dfs(i, j + 1);
        ans += 1L * dfs(i + 1, j + 1) * cnt[j][target.charAt(i) - 'a'];
        ans %= mod;
        return f[i][j] = (int) ans;
    }
}
