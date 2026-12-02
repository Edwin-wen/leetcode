// ============================================================================
// 329. 矩阵中的最长递增路径 - 方法一：记忆化搜索
//
// 【算法思路】
// 由于路径上的元素值必须严格递增，路径天然构成有向无环图（DAG），不存在环路，满足无后效性。
// 定义 dfs(i, j) 表示从单元格 (i, j) 出发的最长严格递增路径长度，并用数组 f[i][j] 缓存已计算结果。
// 对 (i, j) 枚举上下左右四个相邻格 (x, y)，若越界外且 matrix[x][y] > matrix[i][j]，则递归求 dfs(x, y) 取最大值，最后加上自身长度 1 存入 f[i][j]。对所有起点取最大即得答案。
//
// 【图示推演】
// 以 matrix = [[9,9,4],[6,6,8],[2,1,1]] 为例，记忆化计算结果 f：
//   matrix: [9, 9, 4]     f: [1, 1, 2]  (4->9 长度为 2)
//           [6, 6, 8]        [2, 2, 1]  (6->9 长度为 2)
//           [2, 1, 1]        [3, 4, 2]  (1->2->6->9 长度为 4)
//   全局最大 f[i][j] = 4
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个单元格最多计算一次并枚举 4 个方向。
// 空间复杂度：O(m * n)，用于存储记忆化缓存表和递归调用栈。
// ============================================================================

function longestIncreasingPath(matrix: number[][]): number {
    const m = matrix.length;
    const n = matrix[0].length;
    const f: number[][] = Array(m)
        .fill(0)
        .map(() => Array(n).fill(0));
    const dirs = [-1, 0, 1, 0, -1];
    const dfs = (i: number, j: number): number => {
        // 若缓存值大于 0 则直接复用
        if (f[i][j] > 0) {
            return f[i][j];
        }
        for (let k = 0; k < 4; ++k) {
            const x = i + dirs[k];
            const y = j + dirs[k + 1];
            // 判断四邻坐标合法且满足严格递增条件
            if (x >= 0 && x < m && y >= 0 && y < n && matrix[x][y] > matrix[i][j]) {
                f[i][j] = Math.max(f[i][j], dfs(x, y));
            }
        }
        // 后继最优长度加 1 存入 f[i][j]
        return ++f[i][j];
    };
    let ans = 0;
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            // 遍历所有起点取最长递增路径
            ans = Math.max(ans, dfs(i, j));
        }
    }
    return ans;
}
