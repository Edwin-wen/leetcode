// ============================================================================
// 1380. 矩阵中的幸运数 - 方法一：维护行最小值和列最大值
// 【算法思路】
// 幸运数需同时满足「所在行最小」且「所在列最大」，由于矩阵中所有元素互不相同，只需分别预处理出每行的最小值与每列的最大值。
// 第一次遍历矩阵更新数组 rows[i]（第 i 行最小值）和 cols[j]（第 j 列最大值）。
// 第二次遍历所有位置 (i, j)，若 rows[i] == cols[j]，说明该元素既是行最小又是列最大，加入答案列表。
// 【图示推演】
// matrix = [[3,  7,  8],     rows (行最小): [3, 9, 15]
//           [9, 11, 13],     cols (列最大): [15, 16, 17]
//           [15,16, 17]]
// 枚举 (i, j): 仅 (2, 0) 满足 rows[2] == cols[0] == 15 -> 答案 [15]
// 【复杂度分析】
// 时间复杂度：O(m * n)，遍历矩阵两次。
// 空间复杂度：O(m + n)，用于存储每行最小值和每列最大值。
// ============================================================================

function luckyNumbers(matrix: number[][]): number[] {
    const m = matrix.length;
    const n = matrix[0].length;
    // 初始化每行最小值为大数，每列最大值为 0
    const rows: number[] = new Array(m).fill(1 << 30);
    const cols: number[] = new Array(n).fill(0);
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; j++) {
            // 遍历矩阵统计每行最小值和每列最大值
            rows[i] = Math.min(rows[i], matrix[i][j]);
            cols[j] = Math.max(cols[j], matrix[i][j]);
        }
    }
    const ans: number[] = [];
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; j++) {
            // 行最小与列最大相等时收集该幸运数
            if (rows[i] === cols[j]) {
                ans.push(rows[i]);
            }
        }
    }
    return ans;
}
