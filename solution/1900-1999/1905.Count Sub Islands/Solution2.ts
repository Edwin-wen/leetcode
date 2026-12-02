// ============================================================================
// 1905. 统计子岛屿 - 方法二：显式栈迭代 DFS
//
// 【算法思路】
// 与方法一逻辑相同，但使用显式栈（vector / ArrayDeque / list）代替系统递归调用栈遍历 grid2 的连通块，避免 500 x 500 网格中出现超长蛇形岛屿导致递归栈溢出。
// 遇到 grid2[i][j] == 1 时将其置 0 并压栈，循环弹栈并用 ok &= grid1[a][b] 记录合法性，同时将四邻中未访问的陆地置 0 入栈，遍历完整个连通块后将 ok 累加到答案。
//
// 【图示推演】
// 起点 (i,j) 置 0 入栈, ok = 1
// 弹栈 (a,b) -> ok &= grid1[a][b] -> 四邻中 grid2[x][y]==1 者置 0 并压栈
// 栈空时整座岛遍历完毕 -> ans += ok
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)，每个格子最多入栈和出栈各一次。
// - 空间复杂度：O(m * n)，显式栈最多存储所有陆地格子。
// ============================================================================

function countSubIslands(grid1: number[][], grid2: number[][]): number {
    const [m, n] = [grid1.length, grid1[0].length];
    let ans = 0;
    const dirs = [-1, 0, 1, 0, -1];
    const flood = (i: number, j: number): number => {
        let ok = 1;
        grid2[i][j] = 0;
        // 使用显式栈迭代遍历当前连通块
        const stk: number[][] = [[i, j]];
        while (stk.length) {
            const [a, b] = stk.pop()!;
            // 按位与校验该格子在 grid1 中是否为陆地
            ok &= grid1[a][b];
            for (let k = 0; k < 4; ++k) {
                const x = a + dirs[k];
                const y = b + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && grid2[x][y]) {
                    // 相邻陆地置 0 后入栈
                    grid2[x][y] = 0;
                    stk.push([x, y]);
                }
            }
        }
        return ok;
    };
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; j++) {
            if (grid2[i][j]) {
                ans += flood(i, j);
            }
        }
    }
    return ans;
}
