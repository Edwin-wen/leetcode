// ============================================================================
// 1001. 网格照明 - 方法一：哈希表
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
