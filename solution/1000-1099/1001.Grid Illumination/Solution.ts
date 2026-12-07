// ============================================================================
// 1001. 网格照明 - 方法一：哈希表
// 【题目描述】
// 在大小为 n x n 的网格 grid 上，每个单元格都有一盏灯，最初灯都处于 关闭 状态。
//
// 给你一个由灯的位置组成的二维数组 lamps ，其中 lamps[i] = [row_i, col_i] 表示 打开 位于 grid[row_i][col_i] 的灯。即便同一盏灯可能在 lamps 中多次列出，不会影响这盏灯处于 打开 状态。
//
// 当一盏灯处于打开状态，它将会照亮 自身所在单元格 以及同一 行 、同一 列 和两条 对角线 上的 所有其他单元格 。
//
// 另给你一个二维数组 queries ，其中 queries[j] = [row_j, col_j] 。对于第 j 个查询，如果单元格 [row_j, col_j] 是被照亮的，则查询结果为 1 ，否则为 0 。在第 j 次查询之后 [按照查询的顺序] ，关闭 位于单元格 grid[row_j][col_j] 上及相邻 8 个方向上（与单元格 grid[row_i][col_i] 共享角或边）的任何灯。
//
// 返回一个整数数组 ans 作为答案， ans[j] 应等于第 j 次查询 queries[j] 的结果，1 表示照亮，0 表示未照亮。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 5, lamps = [[0,0],[4,4]], queries = [[1,1],[1,0]]
// 输出：[1,0]
// 解释：最初所有灯都是关闭的。在执行查询之前，打开位于 [0, 0] 和 [4, 4] 的灯。第 0 次查询检查 grid[1][1] 是否被照亮（蓝色方框）。该单元格被照亮，所以 ans[0] = 1 。然后，关闭红色方框中的所有灯。
// [图示见题面]
// 第 1 次查询检查 grid[1][0] 是否被照亮（蓝色方框）。该单元格没有被照亮，所以 ans[1] = 0 。然后，关闭红色矩形中的所有灯。
// [图示见题面]
//
// 示例 2：
//
// 输入：n = 5, lamps = [[0,0],[4,4]], queries = [[1,1],[1,1]]
// 输出：[1,1]
//
// 示例 3：
//
// 输入：n = 5, lamps = [[0,0],[0,4]], queries = [[0,4],[0,1],[1,4]]
// 输出：[1,1,0]
//
// 提示：
//
// - 1 <= n <= 10^9
//
// - 0 <= lamps.length <= 20000
//
// - 0 <= queries.length <= 20000
//
// - lamps[i].length == 2
//
// - 0 <= row_i, col_i < n
//
// - queries[j].length == 2
//
// - 0 <= row_j, col_j < n
//
// 【算法思路】
// 网格边长 n 可达 10^9，不能直接开二维数组。一盏位于 (i, j) 的灯照亮行 i、列 j、主对角线 i - j 和副对角线 i + j，因此用集合 s 去重记录亮灯坐标，并用四张哈希表分别统计这四条直线上的亮灯数量。
// 每次查询 (i, j) 时，只要其所在四条直线中任意一条的灯数大于 0 即被照亮；随后遍历 (i, j) 及其周围 8 个邻格，若存在亮灯则从集合移除并将对应四条直线的计数各减 1。
// 【图示推演】
// 示例：n = 5, lamps = [[0,0],[4,4]], queries = [[1,1],[1,0]]
//   初始：row={0:1,4:1}, col={0:1,4:1}, diag1={0:2}, diag2={0:1,8:1}
//   查询 (1,1)：diag1[0]=2 > 0 -> ans[0]=1；关闭九宫格内的 (0,0)，diag1[0] 变为 1
//   查询 (1,0)：四条线计数均为 0 -> ans[1]=0 -> 返回 [1, 0]
// 【复杂度分析】
// 时间复杂度：O(m + q)，其中 m、q 分别为 lamps 和 queries 长度。空间复杂度：O(m)。
// ============================================================================

function gridIllumination(n: number, lamps: number[][], queries: number[][]): number[] {
    const row = new Map<number, number>();
    const col = new Map<number, number>();
    const diag1 = new Map<number, number>();
    const diag2 = new Map<number, number>();
    const s = new Set<string>();
    const f = (i: number, j: number) => `${i},${j}`;
    for (const [i, j] of lamps) {
        const k = f(i, j);
        if (s.has(k)) {
            continue;
        }
        // 去重记录亮灯并累加四条直线上的亮灯数
        s.add(k);
        row.set(i, (row.get(i) || 0) + 1);
        col.set(j, (col.get(j) || 0) + 1);
        diag1.set(i - j, (diag1.get(i - j) || 0) + 1);
        diag2.set(i + j, (diag2.get(i + j) || 0) + 1);
    }
    const ans: number[] = [];
    for (const [i, j] of queries) {
        // 判断查询点所在行、列、对角线是否被照亮
        if (row.get(i)! > 0 || col.get(j)! > 0 || diag1.get(i - j)! > 0 || diag2.get(i + j)! > 0) {
            ans.push(1);
        } else {
            ans.push(0);
        }
        for (let x = i - 1; x <= i + 1; ++x) {
            for (let y = j - 1; y <= j + 1; ++y) {
                if (x < 0 || x >= n || y < 0 || y >= n || !s.has(f(x, y))) {
                    continue;
                }
                // 熄灭 3x3 邻域内的亮灯并同步减少四条直线计数
                s.delete(f(x, y));
                row.set(x, row.get(x)! - 1);
                col.set(y, col.get(y)! - 1);
                diag1.set(x - y, diag1.get(x - y)! - 1);
                diag2.set(x + y, diag2.get(x + y)! - 1);
            }
        }
    }
    return ans;
}
