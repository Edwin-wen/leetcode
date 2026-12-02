// clang-format off
// ============================================================================
// 1828. 统计一个圆中点的数目 - 方法一：双重枚举
//
// 【算法思路】
// 点集大小与查询圆数量均不超过 500，可以直接对每个查询圆 (x, y, r) 遍历所有点 (i, j)。
// 利用欧氏距离平方判断 (i - x)^2 + (j - y)^2 <= r^2（或直接开方比较）统计落在圆内及边界上的点数。
//
// 【图示推演】
// 示例: points = [[1,3],[3,3],[5,3],[2,2]], queries[0] = [2,3,1]
//   [1,3]: 1^2 + 0^2 = 1 <= 1 (计入)
//   [3,3]: 1^2 + 0^2 = 1 <= 1 (计入)
//   [5,3]: 3^2 + 0^2 = 9 >  1 (不计)
//   [2,2]: 0^2 + 1^2 = 1 <= 1 (计入) -> 共 3 个点。
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，其中 m 为查询数，n 为点数。
// 空间复杂度：O(1)，不计结果数组仅使用常数额外空间。
// ============================================================================
// clang-format on

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* countPoints(int** points, int pointsSize, int* pointsColSize, int** queries, int queriesSize, int* queriesColSize,
    int* returnSize) {
    // 为每个圆的统计结果分配返回数组
    int* ans = malloc(sizeof(int) * queriesSize);
    for (int i = 0; i < queriesSize; i++) {
        int cx = queries[i][0];
        int cy = queries[i][1];
        int r = queries[i][2];
        int count = 0;
        for (int j = 0; j < pointsSize; j++) {
            // 计算点到圆心的欧氏距离并判断是否不超过半径 r
            if (sqrt(pow(points[j][0] - cx, 2) + pow(points[j][1] - cy, 2)) <= r) {
                count++;
            }
        }
        // 记录当前圆内及边界上的总点数
        ans[i] = count;
    }
    *returnSize = queriesSize;
    return ans;
}