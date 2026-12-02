// ============================================================================
// 1639. 通过给定词典构造目标字符串的方案数 - 方法二：预处理 + 前缀动态规划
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

function numWays(words: string[], target: string): number {
    const m = target.length;
    const n = words[0].length;
    const f = new Array(m + 1).fill(0).map(() => new Array(n + 1).fill(0));
    const mod = 1e9 + 7;
    for (let j = 0; j <= n; ++j) {
        // 初始化空前缀方案数为 1
        f[0][j] = 1;
    }
    const cnt = new Array(n).fill(0).map(() => new Array(26).fill(0));
    for (const w of words) {
        for (let j = 0; j < n; ++j) {
            // 预处理每一列中各个小写字母的出现次数
            ++cnt[j][w.charCodeAt(j) - 97];
        }
    }
    for (let i = 1; i <= m; ++i) {
        for (let j = 1; j <= n; ++j) {
            // 转移：不选第 j-1 列 + 选第 j-1 列匹配 target[i-1]
            f[i][j] = f[i][j - 1] + f[i - 1][j - 1] * cnt[j - 1][target.charCodeAt(i - 1) - 97];
            f[i][j] %= mod;
        }
    }
    return f[m][n];
}
