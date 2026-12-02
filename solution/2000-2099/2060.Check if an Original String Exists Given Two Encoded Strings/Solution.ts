// ============================================================================
// 2060. 同源字符串检测 - 方法一：动态规划
// 【算法思路】
// 定义 dp[i][j] 为一个集合，存储匹配完 s1 前 i 个字符与 s2 前 j 个字符后，所有可能出现的「已匹配原串长度差 delta = len1 - len2」。
// 若 delta <= 0，s1 较短，可枚举 s1[i..] 连续 1~3 位数字累加到 delta；若 delta >= 0，s2 较短，可枚举 s2[j..] 连续 1~3 位数字从 delta 中减去；若 delta < 0 且 s1[i] 为字母则抵消 1 个差值（delta > 0 且 s2[j] 为字母同理）；若 delta == 0 则要求两字母相等同步前进。最终检查 dp[n][m] 是否包含 0。
// 【图示推演】
// 示例：s1 = 「l123e」, s2 = 「44」
//   dp[0][0] = {0} -> s1 取 'l' 需 delta<0，先由 s2 展开「4」或「44」得 delta = -4 或 -44
//   在 delta = -44 时，s1 依次匹配 'l'(+1)、'123'(拆分为 1+2+3 等或 12+3 等)、'e'(+1)
//   若某条路径到达 (n, m) 时恰好 delta == 0，则存在同源原串。
// 【复杂度分析】
// 时间复杂度：O(n * m * D)，其中 n、m <= 40，D 为可能的长度差取值个数（约 2000 以内）。
// 空间复杂度：O(n * m * D)，用于存储每个状态对应的差值集合。
// ============================================================================

function possiblyEquals(s1: string, s2: string): boolean {
    const n = s1.length,
        m = s2.length;
    let dp: Array<Array<Set<number>>> = Array.from({ length: n + 1 }, v =>
        Array.from({ length: m + 1 }, w => new Set()),
    );
    dp[0][0].add(0);

    for (let i = 0; i <= n; i++) {
        for (let j = 0; j <= m; j++) {
            for (let delta of dp[i][j]) {
                let num = 0;
                if (delta <= 0) {
                    for (let p = i; i < Math.min(i + 3, n); p++) {
                        if (isDigit(s1[p])) {
                            num = num * 10 + Number(s1[p]);
                            // delta <= 0 时枚举 s1 从 i 开始的 1~3 位连续数字，增加长度差
                            dp[p + 1][j].add(delta + num);
                        } else {
                            break;
                        }
                    }
                }

                num = 0;
                if (delta >= 0) {
                    for (let q = j; q < Math.min(j + 3, m); q++) {
                        if (isDigit(s2[q])) {
                            num = num * 10 + Number(s2[q]);
                            // delta >= 0 时枚举 s2 从 j 开始的 1~3 位连续数字，减小长度差
                            dp[i][q + 1].add(delta - num);
                        } else {
                            break;
                        }
                    }
                }

                if (i < n && delta < 0 && !isDigit(s1[i])) {
                    dp[i + 1][j].add(delta + 1);
                }

                if (j < m && delta > 0 && !isDigit(s2[j])) {
                    dp[i][j + 1].add(delta - 1);
                }

                if (i < n && j < m && delta == 0 && s1[i] == s2[j]) {
                    // 长度差为 0 时，两串当前字符必须为相同字母才能同步匹配
                    dp[i + 1][j + 1].add(0);
                }
            }
        }
    }
    return dp[n][m].has(0);
}

function isDigit(char: string): boolean {
    return /^\d{1}$/g.test(char);
}
