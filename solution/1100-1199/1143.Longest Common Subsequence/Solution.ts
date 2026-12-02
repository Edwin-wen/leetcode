// ============================================================================
// 1143. 最长公共子序列 - 方法一：动态规划
// 【算法思路】
// 定义二维 DP 数组 f[i][j] 表示 text1 前 i 个字符与 text2 前 j 个字符的最长公共子序列（LCS）长度，初始 f[0][*]=0、f[*][0]=0。
// 状态转移：若 text1[i-1] == text2[j-1]，两字符可共同加入 LCS，故 f[i][j] = f[i-1][j-1] + 1；否则至少舍弃其中一侧末尾字符，取 f[i][j] = max(f[i-1][j], f[i][j-1])。最终答案为 f[m][n]。
// 【图示推演】
// 示例：text1 = 「abcde」, text2 = 「ace」
//     '' a c e
//  ''  0 0 0 0
//  a   0 1 1 1   (a==a -> f[1][1]=1)
//  b   0 1 1 1
//  c   0 1 2 2   (c==c -> f[3][2]=2)
//  d   0 1 2 2
//  e   0 1 2 3   (e==e -> f[5][3]=3)
// 【复杂度分析】
// 时间复杂度：O(m * n)，其中 m、n 分别为两字符串长度。
// 空间复杂度：O(m * n)，用于存储二维 DP 表 f。
// ============================================================================

function longestCommonSubsequence(text1: string, text2: string): number {
    const m = text1.length;
    const n = text2.length;
    const f = Array.from({ length: m + 1 }, () => Array(n + 1).fill(0));
    for (let i = 1; i <= m; i++) {
        for (let j = 1; j <= n; j++) {
            if (text1[i - 1] === text2[j - 1]) {
                // 末尾字符相同，LCS 长度在左上角基础上加 1
                f[i][j] = f[i - 1][j - 1] + 1;
            } else {
                // 末尾字符不同，取上方或左侧状态较大值
                f[i][j] = Math.max(f[i - 1][j], f[i][j - 1]);
            }
        }
    }
    return f[m][n];
}
