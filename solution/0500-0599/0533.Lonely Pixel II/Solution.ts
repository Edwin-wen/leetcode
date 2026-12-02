// ============================================================================
// 533. 孤独像素 II - 方法一：行计数 + 按列分组校验行模板
//
// 【算法思路】
// 条件要求第 r 行与第 c 列均有恰好 target 个 「B」，且第 c 列所有 「B」 所在的行必须与第 r 行完全一致。
// 第一遍扫描统计每行的 「B」 个数 rows[i]，并用邻接表 g[j] 收集第 j 列中所有出现 「B」 的行号。
// 随后遍历每一列 j：取首个行号 i1 = g[j][0] 作为模板，仅当 rows[i1] == target、g[j].size() == target（该列也有 target 个 「B」）且 g[j] 中每一行都与第 i1 行逐格相同时，该列的 target 个黑像素全部合法，累加到答案。
//
// 【图示推演】
// 示例：第 1 列含 「B」 的行 g[1] = [0, 1, 2]，target = 3
// 模板行 i1=0 共有 rows[0]=3 个 「B」，且列长度 len(g[1]) == 3
// 逐一核对第 0、1、2 行整行完全相同 -> 第 1 列的 3 个黑像素均合法，ans += 3
//
// 【复杂度分析】
// - 时间复杂度：O(m * n^2)，最坏情况下对 n 列分别校验最多 m 行的长度 n 的行相等性（总计不超过 m*n 格比对时也可视作 O(mn) 至 O(mn^2)）。
// - 空间复杂度：O(m * n)，列分组表 g 共存储矩阵中所有 「B」 的行号，行计数数组占 O(m)。
// ============================================================================

function findBlackPixel(picture: string[][], target: number): number {
    const m: number = picture.length;
    const n: number = picture[0].length;
    const g: number[][] = Array.from({ length: n }, () => []);
    const rows: number[] = Array(m).fill(0);

    // 统计各行黑像素个数并按列收集出现 「B」 的行号
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            if (picture[i][j] === 'B') {
                ++rows[i];
                g[j].push(i);
            }
        }
    }

    let ans: number = 0;
    for (let j = 0; j < n; ++j) {
        // 该列无黑像素或模板行黑点数不为 target 时跳过
        if (g[j].length === 0 || rows[g[j][0]] !== target) {
            continue;
        }
        const i1: number = g[j][0];
        let ok: number = 0;
        // 检验列黑点数相等且涉及行与模板行拼串完全相同
        if (g[j].length === rows[i1]) {
            ok = target;
            for (const i2 of g[j]) {
                if (picture[i1].join('') !== picture[i2].join('')) {
                    ok = 0;
                    break;
                }
            }
        }
        ans += ok;
    }
    return ans;
}
