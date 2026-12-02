// ============================================================================
// 885. 螺旋矩阵 III - 方法一：按步长规律模拟
//
// 【算法思路】
// 从 (rStart, cStart) 出发，按「东 -> 南 -> 西 -> 北」顺时针螺旋行走，各段步长呈现出 1, 1, 2, 2, 3, 3, ... 的严格规律（即每走完两个方向，步长加 1）。
// 每次移动一步后检查当前坐标是否落在 [0, rows) x [0, cols) 的网格边界内：若在界内则加入答案数组；当收集到 rows * cols 个有效坐标时立即返回。
//
// 【图示推演】
// 示例：rows = 1, cols = 4, rStart = 0, cStart = 0
// 起点：(0,0) -> ans=[(0,0)]
// k=1 东1步: (0,1) 在界内 -> ans=[(0,0),(0,1)]
// k=1 南1步: (1,1) 越界忽略
// k=2 西2步: (1,0), (1,-1) 越界忽略
// k=2 北2步: (0,-1), (-1,-1) 越界忽略
// k=3 东3步: (-1,0), (-1,1), (-1,2) 越界忽略
// ... 继续螺旋，依次在界内收集 (0,2), (0,3)，满 4 个点返回
//
// 【复杂度分析】
// - 时间复杂度：O(max(rows, cols)^2)，螺旋覆盖整个网格所需的总步数为最大边长的平方级。
// - 空间复杂度：O(1)（不计返回结果数组所占用的 O(rows * cols) 空间）。
// ============================================================================

/**
 * @param {number} rows
 * @param {number} cols
 * @param {number} rStart
 * @param {number} cStart
 * @return {number[][]}
 */
var spiralMatrixIII = function (rows, cols, rStart, cStart) {
    // prettier-ignore
    const dir = [[1,0],[0,1],[-1,0],[0,-1]];
    let [x, y, i, size] = [cStart, rStart, 0, 0];
    const ans = [[y, x]];
    const total = rows * cols;

    while (ans.length < total) {
        // 每走完两个方向（东/南 或 西/北），步长 size 加 1
        if (i % 2 === 0) size++;

        for (let j = 0; ans.length < total && j < size; j++) {
            x += dir[i][0];
            y += dir[i][1];

            // 若当前坐标落在网格内则加入答案
            if (0 <= x && x < cols && 0 <= y && y < rows) {
                ans.push([y, x]);
            }
        }

        // 顺时针切换到下一个方向
        i = (i + 1) % 4;
    }

    return ans;
};
