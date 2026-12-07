// ============================================================================
// 3504. 子字符串连接后的最长回文串 II - 方法一：枚举回文中点 + 动态规划
// 【算法思路】
// 与 I 题思路完全一致，在 m, n <= 1000 的规模下 O(m^2 + n^2 + mn) 依然高效通过。将 t 反转后，s 与 t 首尾对称匹配转化为 s 与反转 t 的公共子串匹配。
// 先用中心扩展法预处理 g1[i]（s 中以下标 i 开头的最长回文子串长度）和 g2[j]（反转 t 中以下标 j 开头的最长回文子串长度），并用两数组最大值初始化 ans（覆盖只从单串取子串的情况）。
// 再通过二维 DP 计算 f[i][j]（以 s[i-1] 和反转 t[j-1] 结尾的最长公共后缀长度），当字符相等时 f[i][j] = f[i-1][j-1] + 1，并用 2 * f[i][j] + g1[i] 与 2 * f[i][j] + g2[j]（越界取 0）更新最大回文长度。
// 【图示推演】
// 以 s = 「abcde」, t = 「ecdba」 为例：
//   1. 反转 t 得 t_rev = 「abdce」
//   2. 预处理 g1 = [1,1,1,1,1], g2 = [1,1,1,1,1]
//   3. DP 匹配公共子串：f[2][2] = 2（对应 「ab」 与 「ba」 对称）
//      在 s[2] 接回文核 g1[2] = 1（「c」） -> 拼出 「abcba」，长度 2*2 + 1 = 5。
// 【复杂度分析】
// 时间复杂度：O(m^2 + n^2 + m * n)，其中 m、n 分别为 s 和 t 的长度。
// 空间复杂度：O(m * n)，用于存储二维 DP 数组 f 及预处理数组 g1、g2。
// ============================================================================

function longestPalindrome(s: string, t: string): number {
    function expand(s: string, g: number[], l: number, r: number): void {
        while (l >= 0 && r < s.length && s[l] === s[r]) {
            g[l] = Math.max(g[l], r - l + 1);
            l--;
            r++;
        }
    }

    function calc(s: string): number[] {
        const n = s.length;
        const g: number[] = Array(n).fill(0);
        for (let i = 0; i < n; i++) {
            expand(s, g, i, i);
            expand(s, g, i, i + 1);
        }
        return g;
    }

    const m = s.length,
        n = t.length;
    // 反转 t，使两端对称匹配等价于公共子串匹配
    t = t.split('').reverse().join('');
    // 中心扩展预处理各位置起始的最长回文子串长度
    const g1 = calc(s);
    const g2 = calc(t);
    let ans = Math.max(...g1, ...g2);

    const f: number[][] = Array.from({ length: m + 1 }, () => Array(n + 1).fill(0));

    for (let i = 1; i <= m; i++) {
        for (let j = 1; j <= n; j++) {
            if (s[i - 1] === t[j - 1]) {
                f[i][j] = f[i - 1][j - 1] + 1;
                // 用 2*f[i][j] 加上紧邻回文核长度更新全局最大回文长度
                ans = Math.max(ans, f[i][j] * 2 + (i >= m ? 0 : g1[i]));
                ans = Math.max(ans, f[i][j] * 2 + (j >= n ? 0 : g2[j]));
            }
        }
    }

    return ans;
}
