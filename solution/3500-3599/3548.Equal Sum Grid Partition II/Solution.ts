// ============================================================================
// 3548. 等和矩阵分割 II - 方法一：枚举分割线
// 【算法思路】
// 编写 check(g) 枚举所有水平分割线（将矩阵分为上部分 0..i 和下部分 i+1..m-1），并通过转置矩阵复用 check(rotate(grid)) 覆盖所有垂直分割线。
// 用 s1、s2 与哈希表 cnt1、cnt2 动态维护上下两部分的元素和与元素频次。若 s1 == s2 直接返回 true；否则设 diff = |s1 - s2|，在和较大的一侧查找是否存在值为 diff 的单元格。
// 为保证移除该单元格后该侧仍连通，需满足以下条件之一：(1) 该侧行数 > 1 且列数 > 1；(2) 该侧仅 1 行且 diff 位于该行首尾端点；(3) 该侧仅 1 列（n == 1）且 diff 位于该列首尾端点。
// 【图示推演】
// 以 grid = [[1, 2], [3, 4]] 为例：
// 1. 水平分割 i=0：上 [1,2] (s1=3)，下 [3,4] (s2=7)，diff = 4，下侧仅 1 行且右端 g[1][1]=4==diff -> 可移除 4 但需检查，实际上例转置后同样可切
// 2. 垂直分割（转置后 [[1,3],[2,4]]）：上 s1=4, 下 s2=6, diff=2，下侧 1 行且首端为 2 -> 移除后仍连通，返回 true
// 【复杂度分析】
// 时间复杂度：O(m * n)，水平和转置后各线性扫描一次矩阵。
// 空间复杂度：O(m * n)，哈希表与转置矩阵占用 O(m * n) 空间。
// ============================================================================

function canPartitionGrid(grid: number[][]): boolean {
    // 分别检查水平分割与转置后的垂直分割
    return check(grid) || check(rotate(grid));
}

function check(g: number[][]): boolean {
    const m = g.length,
        n = g[0].length;
    let s1 = 0,
        s2 = 0;

    const cnt1 = new Map<number, number>();
    const cnt2 = new Map<number, number>();

    for (const row of g) {
        for (const x of row) {
            s2 += x;
            cnt2.set(x, (cnt2.get(x) || 0) + 1);
        }
    }

    for (let i = 0; i < m - 1; i++) {
        // 将第 i 行元素从下部分转移至上部分并维护哈希计数
        for (const x of g[i]) {
            s1 += x;
            s2 -= x;

            cnt1.set(x, (cnt1.get(x) || 0) + 1);
            cnt2.set(x, (cnt2.get(x) || 0) - 1);
        }

        if (s1 === s2) return true;

        if (s1 < s2) {
            const diff = s2 - s1;
            if ((cnt2.get(diff) || 0) > 0) {
                if (
                    // 检验从下部分移除 diff 后剩余区域是否保持连通
                    (m - i - 1 > 1 && n > 1) ||
                    (i === m - 2 && (g[i + 1][0] === diff || g[i + 1][n - 1] === diff)) ||
                    (n === 1 && (g[i + 1][0] === diff || g[m - 1][0] === diff))
                )
                    return true;
            }
        } else {
            const diff = s1 - s2;
            if ((cnt1.get(diff) || 0) > 0) {
                if (
                    // 检验从上部分移除 diff 后剩余区域是否保持连通
                    (i + 1 > 1 && n > 1) ||
                    (i === 0 && (g[0][0] === diff || g[0][n - 1] === diff)) ||
                    (n === 1 && (g[0][0] === diff || g[i][0] === diff))
                )
                    return true;
            }
        }
    }

    return false;
}

function rotate(grid: number[][]): number[][] {
    const m = grid.length,
        n = grid[0].length;
    const t: number[][] = Array.from({ length: n }, () => Array(m).fill(0));

    for (let i = 0; i < m; i++) {
        for (let j = 0; j < n; j++) {
            t[j][i] = grid[i][j];
        }
    }

    return t;
}
