// clang-format off
// ============================================================================
// 1582. 二进制矩阵中的特殊位置 - 方法一：计数
//
// 【算法思路】
// 1. 第一次遍历矩阵，用数组 rows[i] 统计第 i 行中 1 的个数，用 cols[j] 统计第 j 列中 1 的个数。
// 2. 第二次遍历矩阵，若 mat[i][j] == 1 且 rows[i] == 1 且 cols[j] == 1，说明该行该列仅此一个 1，即为特殊位置，答案加 1。
//
// 【图示推演】
// mat = [[1, 0, 0], [0, 0, 1], [1, 0, 0]]
// rows = [1, 1, 1], cols = [2, 0, 1]
// 检查所有 1: (0,0) cols[0]=2 否; (1,2) rows[1]=1 且 cols[2]=1 是; (2,0) cols[0]=2 否
// 特殊位置总数 = 1
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)，其中 m、n 分别为矩阵的行数与列数，遍历矩阵两遍。
// - 空间复杂度：O(m + n)，用于存储每行与每列的 1 计数数组。
// ============================================================================
// clang-format on

int numSpecial(int** mat, int matSize, int* matColSize) {
    int m = matSize, n = matColSize[0];
    int rows[m];
    int cols[n];
    memset(rows, 0, sizeof(rows));
    memset(cols, 0, sizeof(cols));

    for (int i = 0; i < m; ++i) {
        for (int j = 0; j < n; ++j) {
            // 统计每一行和每一列中 1 的个数
            rows[i] += mat[i][j];
            cols[j] += mat[i][j];
        }
    }

    int ans = 0;
    for (int i = 0; i < m; ++i) {
        for (int j = 0; j < n; ++j) {
            // 当前位置为 1 且所在行、列均恰有 1 个 1，即为特殊位置
            if (mat[i][j] == 1 && rows[i] == 1 && cols[j] == 1) {
                ans++;
            }
        }
    }

    // 返回特殊位置总数
    return ans;
}
