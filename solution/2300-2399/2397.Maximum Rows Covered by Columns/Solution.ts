// ============================================================================
// 2397. 被列覆盖的最多行数 - 方法一：二进制枚举
// 【算法思路】
// 由于列数 n <= 12，可以将矩阵每一行压缩为一个 n 位二进制整数 rows[i]，其第 j 位为 1 表示 matrix[i][j] == 1。
// 枚举所有 2^n 种列选择掩码 mask，仅保留二进制中 1 的个数恰好等于 numSelect 的掩码；若某行满足 (rows[i] & mask) == rows[i]，说明该行所有 1 均被选中列覆盖，统计并更新最大覆盖行数。
// 【图示推演】
// 以 matrix = [[0,0,0],[1,0,1],[0,1,1],[0,0,1]], numSelect = 2 为例：
//   行掩码（低位对应第 0 列）：rows = [000, 101, 110, 100]
//   枚举 mask = 101 (选第 0, 2 列，popcount=2)：
//     000 & 101 == 000 (覆盖)
//     101 & 101 == 101 (覆盖)
//     110 & 101 == 100 != 110 (未覆盖)
//     100 & 101 == 100 (覆盖)  => 共覆盖 3 行
// 【复杂度分析】
// 时间复杂度：O(m * n + C(n, numSelect) * m) <= O(2^n * m)，其中 m、n 为矩阵行列数。
// 空间复杂度：O(m)，用于存储每行压缩后的位掩码数组 rows。
// ============================================================================

function maximumRows(matrix: number[][], numSelect: number): number {
    const [m, n] = [matrix.length, matrix[0].length];
    const rows: number[] = Array(m).fill(0);
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            if (matrix[i][j]) {
                // 将第 i 行的 1 压缩为位掩码 rows[i]
                rows[i] |= 1 << j;
            }
        }
    }
    let ans = 0;
    for (let mask = 1; mask < 1 << n; ++mask) {
        // 通过 SWAR 位计数过滤出选中 numSelect 列的掩码
        if (bitCount(mask) !== numSelect) {
            continue;
        }
        let t = 0;
        for (const x of rows) {
            // 判断当前行所有 1 是否均为 mask 的子集
            if ((x & mask) === x) {
                ++t;
            }
        }
        ans = Math.max(ans, t);
    }
    return ans;
}

function bitCount(i: number): number {
    i = i - ((i >>> 1) & 0x55555555);
    i = (i & 0x33333333) + ((i >>> 2) & 0x33333333);
    i = (i + (i >>> 4)) & 0x0f0f0f0f;
    i = i + (i >>> 8);
    i = i + (i >>> 16);
    return i & 0x3f;
}
