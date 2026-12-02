// ============================================================================
// 2371. 最小化网格中的最大值 - 方法一：排序 + 贪心
//
// 【算法思路】
// 网格中所有元素互不相同，为了保持同行、同列元素的相对大小且使最大值最小，按原值从小到大依次为每个位置 (i, j) 分配尽可能小的正整数。
// 维护每行与每列当前已填入的最大值 rowMax[i] 和 colMax[j]（初始为 0）：当前格子必须严格大于同行列已填的所有较小原值，因此贪心填入 max(rowMax[i], colMax[j]) + 1，并同步更新 rowMax[i] 和 colMax[j]。
//
// 【图示推演】
// 示例：grid = [[3, 1], [2, 5]]
//   按原值升序：(1, 0, 1) -> (2, 1, 0) -> (3, 0, 0) -> (5, 1, 1)
//   (0,1): max(0,0)+1=1 -> rowMax=[1,0], colMax=[0,1]
//   (1,0): max(0,0)+1=1 -> rowMax=[1,1], colMax=[1,1]
//   (0,0): max(1,1)+1=2 -> rowMax=[2,1], colMax=[2,1]
//   (1,1): max(1,1)+1=2 -> 结果 [[2,1], [1,2]]
//
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，对全部 mn 个元素排序占主导。
// 空间复杂度：O(mn)，用于存储三元组数组及结果矩阵。
// ============================================================================

function minScore(grid: number[][]): number[][] {
    const m = grid.length;
    const n = grid[0].length;
    const nums = [];
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            nums.push([grid[i][j], i, j]);
        }
    }
    // 按原值升序排序全部单元格
    nums.sort((a, b) => a[0] - b[0]);
    const rowMax = new Array(m).fill(0);
    const colMax = new Array(n).fill(0);
    const ans = Array.from({ length: m }, _ => new Array(n));
    for (const [_, i, j] of nums) {
        // 贪心填入比同行同列已填值都大的最小正整数
        ans[i][j] = Math.max(rowMax[i], colMax[j]) + 1;
        // 更新该行与该列的最大值
        rowMax[i] = colMax[j] = ans[i][j];
    }
    return ans;
}
