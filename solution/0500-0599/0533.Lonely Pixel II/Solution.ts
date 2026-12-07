// ============================================================================
// 533. 孤独像素 II - 方法一：行计数 + 按列分组校验行模板
//
// 【题目描述】
// 给你一个大小为 m x n 的二维字符数组 picture ，表示一张黑白图像，数组中的 'B' 表示黑色像素，'W' 表示白色像素。另给你一个整数 target ，请你找出并返回符合规则的 黑色 孤独像素的数量。
//
// 黑色孤独像素是指位于某一特定位置 (r, c) 的字符 'B' ，其中：
//
// - 行 r 和列 c 中的黑色像素恰好有 target 个。
//
// - 列 c 中所有黑色像素所在的行必须和行 r 完全相同。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：picture = [["W","B","W","B","B","W"],["W","B","W","B","B","W"],["W","B","W","B","B","W"],["W","W","B","W","B","W"]], target = 3
// 输出：6
// 解释：所有绿色的 'B' 都是我们所求的像素(第 1 列和第 3 列的所有 'B' )
// 以行 r = 0 和列 c = 1 的 'B' 为例：
// - 规则 1 ，行 r = 0 和列 c = 1 都恰好有 target = 3 个黑色像素
// - 规则 2 ，列 c = 1 的黑色像素分别位于行 0，行 1 和行 2。和行 r = 0 完全相同。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：picture = [["W","W","B"],["W","W","B"],["W","W","B"]], target = 1
// 输出：0
//
// 提示：
//
// - m == picture.length
//
// - n == picture[i].length
//
// - 1 <= m, n <= 200
//
// - picture[i][j] 为 'W' 或 'B'
//
// - 1 <= target <= min(m, n)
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
