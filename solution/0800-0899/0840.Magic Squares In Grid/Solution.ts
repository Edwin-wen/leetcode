// ============================================================================
// 840. 矩阵中的幻方 - 方法一：枚举 3x3 子矩阵
// 【算法思路】
// 3 x 3 幻方要求包含 1~9 各一次（不能越界或重复），且 3 行、3 列与两条对角线的和全部相等。
// 网格最大为 10 x 10，直接枚举每个 3 x 3 子矩阵的左上角 (i, j)（满足 i + 3 <= m 且 j + 3 <= n）。
// 扫描该 3 x 3 窗口，用计数数组（或集合）校验 1~9 唯一性，同步累加各行和 row、各列和 col 以及主副对角线和 a、b，全部相等则计数加 1。
// 【图示推演】
// 以 grid = [[4,3,8,4], [9,5,1,9], [2,7,6,2]] 为例：
//   窗口 (0,0): [4,3,8 / 9,5,1 / 2,7,6] -> 含 1..9 各一次，行/列/对角线和均为 15 -> 合法(+1)
//   窗口 (0,1): [3,8,4 / 5,1,9 / 7,6,2] -> 主对角线 3+1+2=6 != 副对角线 4+1+7=12 -> 非法
//   最终返回 1。
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个左上角检查固定的 9 个格子，耗时 O(1)。
// 空间复杂度：O(1)，仅使用常数大小的计数和行列和数组。
// ============================================================================

function numMagicSquaresInside(grid: number[][]): number {
    const m = grid.length;
    const n = grid[0].length;
    const check = (i: number, j: number): number => {
        if (i + 3 > m || j + 3 > n) {
            return 0;
        }
        const cnt: number[] = Array(16).fill(0);
        const row: number[] = Array(3).fill(0);
        const col: number[] = Array(3).fill(0);
        let [a, b] = [0, 0];
        for (let x = i; x < i + 3; ++x) {
            for (let y = j; y < j + 3; ++y) {
                const v = grid[x][y];
                // 校验元素在 1~9 范围内且无重复出现
                if (v < 1 || v > 9 || ++cnt[v] > 1) {
                    return 0;
                }
                row[x - i] += v;
                col[y - j] += v;
                // 累加主副对角线之和
                if (x - i === y - j) {
                    a += v;
                }
                if (x - i === 2 - (y - j)) {
                    b += v;
                }
            }
        }
        if (a !== b) {
            return 0;
        }
        for (let k = 0; k < 3; ++k) {
            // 校验每行每列之和均等于对角线之和 a
            if (row[k] !== a || col[k] !== a) {
                return 0;
            }
        }
        return 1;
    };
    let ans = 0;
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            ans += check(i, j);
        }
    }
    return ans;
}
