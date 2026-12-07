// ============================================================================
// 3135. 通过添加或删除结尾字符来同化字符串 - 方法一：动态规划
//
// 【算法思路】
// 由于只能在字符串两端添加或删除字符，最终保留下来未被改动的必然是 initial 与 target 的一段公共连续子串。
// 设最长公共子串长度为 mx，则最少需从 initial 删除 m - mx 个字符，再添加 n - mx 个字符构成 target，总操作数为 m + n - 2 * mx。用二维 DP f[i][j] 表示以 initial[i-1] 与 target[j-1] 结尾的最长公共子串长度即可求出 mx。
//
// 【图示推演】
// 示例：initial = 「abcde」(m=5), target = 「cdef」(n=4)
//   DP 转移（仅列相等位置）：
//     initial[2]='c' == target[0]='c' -> f[3][1] = 1
//     initial[3]='d' == target[1]='d' -> f[4][2] = f[3][1] + 1 = 2
//     initial[4]='e' == target[2]='e' -> f[5][3] = f[4][2] + 1 = 3 (mx = 3，对应 「cde」)
//   最少操作数 = 5 + 4 - 2 * 3 = 3（删 'a','b'，加 'f'）
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，双重循环填表，m、n 分别为两字符串长度。
// 空间复杂度：O(m * n)，二维 DP 数组 f 的空间开销。
// ============================================================================

function minOperations(initial: string, target: string): number {
    const m = initial.length;
    const n = target.length;
    const f: number[][] = Array.from({ length: m + 1 }, () => Array(n + 1).fill(0));
    let mx: number = 0;
    for (let i = 1; i <= m; ++i) {
        for (let j = 1; j <= n; ++j) {
            if (initial[i - 1] === target[j - 1]) {
                // 字符匹配则延续公共子串长度并更新 mx
                f[i][j] = f[i - 1][j - 1] + 1;
                mx = Math.max(mx, f[i][j]);
            }
        }
    }
    // 总操作数为 m + n - 2 * mx
    return m + n - 2 * mx;
}
