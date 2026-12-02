// ============================================================================
// 1092. 最短公共超序列 - 方法一：动态规划 + 构造
//
// 【算法思路】
// 最短公共超序列的长度等于 |str1| + |str2| - LCS(str1, str2)，其中公共子序列只需保留一次，其余字符按相对顺序插入。
// 先用二维动态规划求出两串前缀的最长公共子序列长度表 f[i][j]，再从右下角 (m, n) 逆向回溯转移路径，收集字符后反转即可。
//
// 【图示推演】
// str1 = 「abac」(m=4), str2 = 「cab」(n=3), LCS = 「ab」(长度 2)
// 从 (i=4, j=3) 回溯：
//   (4,3) f[4][3]=2 == f[3][3] -> 取 str1[3]='c', i->3
//   (3,3) f[3][3]=2 == f[2][3] -> 取 str1[2]='a', i->2
//   (2,3) f[2][3]=2 != f[1][3], f[2][2] -> str1[1]==str2[2]='b', 取 'b', i->1, j->2
//   (1,2) str1[0]==str2[1]='a', 取 'a', i->0, j->1
//   (0,1) i==0 -> 取 str2[0]='c', j->0
// 逆序收集 「cabac」 反转后得 「cabac」
//
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)，其中 m、n 分别为两字符串长度。
// ============================================================================

function shortestCommonSupersequence(str1: string, str2: string): string {
    const m = str1.length;
    const n = str2.length;
    const f = new Array(m + 1).fill(0).map(() => new Array(n + 1).fill(0));
    // 动态规划求解两前缀的最长公共子序列长度 f[i][j]
    for (let i = 1; i <= m; ++i) {
        for (let j = 1; j <= n; ++j) {
            if (str1[i - 1] == str2[j - 1]) {
                f[i][j] = f[i - 1][j - 1] + 1;
            } else {
                f[i][j] = Math.max(f[i - 1][j], f[i][j - 1]);
            }
        }
    }
    let ans: string[] = [];
    let i = m;
    let j = n;
    // 从 (m, n) 倒推构造超序列字符数组
    while (i > 0 || j > 0) {
        if (i === 0) {
            ans.push(str2[--j]);
        } else if (j === 0) {
            ans.push(str1[--i]);
        } else {
            // 依据转移方向选取差异字符或公共字符，最后反转并拼接
            if (f[i][j] === f[i - 1][j]) {
                ans.push(str1[--i]);
            } else if (f[i][j] === f[i][j - 1]) {
                ans.push(str2[--j]);
            } else {
                ans.push(str1[--i]);
                --j;
            }
        }
    }
    return ans.reverse().join('');
}
