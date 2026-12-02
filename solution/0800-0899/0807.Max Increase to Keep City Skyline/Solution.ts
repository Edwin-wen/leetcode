// ============================================================================
// 807. 保持城市天际线 - 方法一：贪心
// 【算法思路】
// 从四个方向观测到的天际线分别对应矩阵每一行的最大值 rowMax 和每一列的最大值 colMax。
// 要在不改变任意方向天际线的前提下最大化增高总和，每个位置 (i, j) 的建筑高度最多可以增加到 min(rowMax[i], colMax[j])，增量为 min(rowMax[i], colMax[j]) - grid[i][j]。
// 先预处理出每行与每列的最大值，再遍历矩阵累加每个位置的可增高度即可。
// 【图示推演】
// 以 grid = [[3,0,8,4],[2,4,5,7],[9,2,6,3],[0,3,1,0]] 为例：
//   rowMax = [8, 7, 9, 3]  （各行最大值）
//   colMax = [9, 4, 8, 7]  （各列最大值）
//   位置 (0,0): min(8,9) - 3 = 8 - 3 = 5
//   位置 (0,1): min(8,4) - 0 = 4 - 0 = 4  ... 全部累加得到总增量 35
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为矩阵边长，需要两次遍历矩阵。
// 空间复杂度：O(n)，需要两个长度为 n 的数组分别记录行最大值和列最大值。
// ============================================================================

function maxIncreaseKeepingSkyline(grid: number[][]): number {
    const m = grid.length;
    const n = grid[0].length;
    // 初始化记录行最大值与列最大值的数组
    const rowMax = Array(m).fill(0);
    const colMax = Array(n).fill(0);
    // 遍历所有街区，更新对应行和列的天际线高度
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            rowMax[i] = Math.max(rowMax[i], grid[i][j]);
            colMax[j] = Math.max(colMax[j], grid[i][j]);
        }
    }
    let ans = 0;
    // 累加每个街区提升到 min(rowMax[i], colMax[j]) 所能贡献的增量
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            ans += Math.min(rowMax[i], colMax[j]) - grid[i][j];
        }
    }
    return ans;
}
