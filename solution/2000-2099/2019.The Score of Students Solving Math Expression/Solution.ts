// ============================================================================
// 2019. 解出数学表达式的学生分数 - 方法一：区间动态规划
//
// 【算法思路】
// 先按标准「先乘后加」优先级用 cal(s) 算出表达式的唯一正确答案 x。
// 表达式含 m = (n + 1) / 2 个数字，用区间 DP 集合 f[i][j] 记录第 i 到第 j 个数字按任意运算顺序可能得到的所有不超过 1000 的结果（题目保证学生答案不超过 1000，且运算符只有 + 与 *，中间结果单调不减故可剪枝）。
// 枚举分割点 k 合并 f[i][k] 与 f[k + 1][j] 后，统计 answers 频次：等于 x 每人得 5 分，否则若在 f[0][m - 1] 中每人得 2 分。
//
// 【图示推演】
// 以 s = 「7+3*1*2」, answers = [20, 13, 42] 为例：
//   正确计算 cal(s)：7 + (3*1*2) = 13
//   区间 DP 合并 f[0][3]：{13, 20}（如 (7+3)*1*2 = 20）
//   打分：13 得 5 分，20 得 2 分，42 得 0 分  ==> 总分 7
//
// 【复杂度分析】
// 时间复杂度：O(m^3 * M^2)，其中 m <= 16 为数字个数，M <= 1000 为值域剪枝上限。
// 空间复杂度：O(m^2 * M)。
// ============================================================================

function scoreOfStudents(s: string, answers: number[]): number {
    const n = s.length;
    const cal = (s: string): number => {
        let res = 0;
        let pre = s.charCodeAt(0) - '0'.charCodeAt(0);
        for (let i = 1; i < s.length; i += 2) {
            // 按先乘后加优先级计算表达式的标准正确答案
            const cur = s.charCodeAt(i + 1) - '0'.charCodeAt(0);
            if (s[i] === '+') {
                res += pre;
                pre = cur;
            } else {
                pre *= cur;
            }
        }
        res += pre;
        return res;
    };
    const x = cal(s);
    const m = (n + 1) >> 1;
    const f: Set<number>[][] = Array(m)
        .fill(0)
        .map(() =>
            Array(m)
                .fill(0)
                .map(() => new Set()),
        );
    for (let i = 0; i < m; ++i) {
        f[i][i].add(s[i << 1].charCodeAt(0) - '0'.charCodeAt(0));
    }
    for (let i = m - 1; i >= 0; --i) {
        for (let j = i; j < m; ++j) {
            for (let k = i; k < j; ++k) {
                for (const l of f[i][k]) {
                    for (const r of f[k + 1][j]) {
                        // 根据分界点 k 的运算符组合左右子区间结果，剪枝 > 1000 的值
                        const op = s[(k << 1) + 1];
                        if (op === '+' && l + r <= 1000) {
                            f[i][j].add(l + r);
                        } else if (op === '*' && l * r <= 1000) {
                            f[i][j].add(l * r);
                        }
                    }
                }
            }
        }
    }
    const cnt: number[] = Array(1001).fill(0);
    for (const v of answers) {
        ++cnt[v];
    }
    let ans = cnt[x] * 5;
    for (let i = 0; i <= 1000; ++i) {
        // 非正确答案但属于任意运算顺序结果集的答案每人得 2 分
        if (i !== x && f[0][m - 1].has(i)) {
            ans += cnt[i] << 1;
        }
    }
    return ans;
}
