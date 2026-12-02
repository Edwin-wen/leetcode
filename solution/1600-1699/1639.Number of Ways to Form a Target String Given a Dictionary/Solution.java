// clang-format off
// ============================================================================
// 1639. 通过给定词典构造目标字符串的方案数 - 方法一：预处理 + 记忆化搜索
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
