// ============================================================================
// 1639. 通过给定词典构造目标字符串的方案数 - 方法三：预处理 + 后缀动态规划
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

function numWays(words: string[], target: string): number {
    const m = target.length;
    const n = words[0].length;
    const mod = 1e9 + 7;
    const cnt = new Array(n).fill(0).map(() => new Array(26).fill(0));
    for (const w of words) {
        for (let j = 0; j < n; ++j) {
            // 预处理每一列中各个小写字母的出现次数
            ++cnt[j][w.charCodeAt(j) - 97];
        }
    }
    const f = new Array(m + 1).fill(0).map(() => new Array(n + 1).fill(0));
    for (let j = 0; j <= n; ++j) {
        // 边界：target 匹配完毕时任意列位置均有 1 种方案
        f[m][j] = 1;
    }
    for (let i = m - 1; i >= 0; --i) {
        for (let j = n - 1; j >= 0; --j) {
            // 逆序转移：跳过第 j 列 + 使用第 j 列匹配 target[i]
            const ans = f[i][j + 1] + f[i + 1][j + 1] * cnt[j][target.charCodeAt(i) - 97];
            f[i][j] = ans % mod;
        }
    }
    return f[0][0];
}
