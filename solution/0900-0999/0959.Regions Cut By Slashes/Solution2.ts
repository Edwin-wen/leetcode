// ============================================================================
// 959. 由斜杠划分区域 - 方法二：2x2 细分网格 + DFS
// 【算法思路】
// 将每个 1x1 方格细分为 2x2 网格：空格全填 0；「╱」 将右上和左下填 1（其余 0）；「╲」 将左上和右下填 2（其余 0）。
// 在 2n x 2n 网格上对未访问的 0 格子做 DFS 统计连通分量数：除四方向移动外，若相邻两方向同为 1 或同为 2（形成斜线通道），则额外向对应对角方向继续 DFS。
// 【图示推演】
// 例：grid = [「 ╱」, 「╱ 」] 细分后为 4x4 网格
// 斜线处标记为 1，空白处为 0
// 对每个未访问的 0 块发起 DFS（含对角穿透判断），共发现 2 个连通块。
// 【复杂度分析】
// 时间复杂度：O(n^2)，每个细分格最多访问常数次。空间复杂度：O(n^2)。
// ============================================================================

function regionsBySlashes(grid: string[]): number {
    const createGraph = () => {
        const n = grid.length;
        const g = Array.from({ length: n * 2 }, () => Array(n * 2).fill(0));

        for (let i = 0; i < n; i++) {
            for (let j = 0; j < n; j++) {
                const [y, x] = [i * 2, j * 2];

                switch (grid[i][j]) {
                    case '/':
                        // 构建 2n x 2n 细分网格，区分斜杠(1)、反斜杠(2)与空白(0)
                        g[y][x] = g[y + 1][x + 1] = 0;
                        g[y][x + 1] = g[y + 1][x] = 1;
                        break;

                    case '\\':
                        g[y][x] = g[y + 1][x + 1] = 2;
                        g[y][x + 1] = g[y + 1][x] = 0;
                        break;

                    default:
                        g[y][x] = g[y][x + 1] = g[y + 1][x] = g[y + 1][x + 1] = 0;
                        break;
                }
            }
        }

        return g;
    };

    const isValid = (x: number) => 0 <= x && x < n;
    const dfs = (i: number, j: number) => {
        if (!isValid(i) || !isValid(j) || g[i][j]) return;

        g[i][j] = -1;
        const dirs = [-1, 0, 1, 0, -1];
        const neighbours: number[] = [];

        for (let d = 0; d < 4; d++) {
            const [y, x] = [i + dirs[d], j + dirs[d + 1]];

            if (isValid(y) && isValid(x)) {
                dfs(y, x);
                neighbours.push(g[y][x]);
            } else {
                neighbours.push(-1);
            }
        }

        const [top, right, bottom, left] = neighbours;
        // 遇到斜线夹角开口时向对应对角格扩展 DFS
        if (top === 1 && right === 1) dfs(i - 1, j + 1);
        if (bottom === 1 && left === 1) dfs(i + 1, j - 1);
        if (top === 2 && left === 2) dfs(i - 1, j - 1);
        if (bottom === 2 && right === 2) dfs(i + 1, j + 1);
    };

    const g = createGraph();
    const n = g.length;
    let res = 0;

    for (let i = 0; i < n; i++) {
        for (let j = 0; j < n; j++) {
            // 每发现一个未访问的 0 块即触发一次 DFS 并累加区域数
            if (g[i][j] === 0) {
                dfs(i, j);
                res++;
            }
        }
    }

    return res;
}
