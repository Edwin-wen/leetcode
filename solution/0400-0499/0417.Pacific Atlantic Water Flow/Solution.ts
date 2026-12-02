// ============================================================================
// 417. 太平洋大西洋水流问题 - 方法一：多源 BFS 逆流搜索
//
// 【算法思路】
// 正向从每个格子往低处流水需要重复探索大量公共路径。逆向思考：水只能从高处或等高处流向低处，因此从太平洋边界（左、上）和大西洋边界（右、下）各自出发，逆流向「高度不低于当前格」的邻格爬坡。
// 分别用队列 q1、q2 和访问矩阵 vis1、vis2 对两大洋执行多源广度优先搜索（BFS）。
// 搜索结束后，同时被 vis1[i][j] 和 vis2[i][j] 标记为 true 的单元格即为雨水可同时流向太平洋和大西洋的坐标。
//
// 【图示推演】
// 逆流规则：当前格 (x, y) -> 邻格 (nx, ny) 需满足 heights[nx][ny] >= heights[x][y]
//   太平洋边界 (上边 & 左边) ===多源 BFS===> 标记 vis1
//   大西洋边界 (下边 & 右边) ===多源 BFS===> 标记 vis2
//   最终答案 = { (i, j) | vis1[i][j] && vis2[i][j] }
//
// 【复杂度分析】
// 时间复杂度：O(mn)，两次 BFS 中每个单元格最多入队一次。
// 空间复杂度：O(mn)，两个布尔访问矩阵与队列最多存储 mn 个元素。
// ============================================================================

function pacificAtlantic(heights: number[][]): number[][] {
    const m = heights.length,
        n = heights[0].length;
    const vis1: boolean[][] = Array.from({ length: m }, () => Array(n).fill(false));
    const vis2: boolean[][] = Array.from({ length: m }, () => Array(n).fill(false));
    const q1: [number, number][] = [];
    const q2: [number, number][] = [];
    const dirs = [-1, 0, 1, 0, -1];

    // 初始化左右两边界入对应大洋队列
    for (let i = 0; i < m; ++i) {
        q1.push([i, 0]);
        vis1[i][0] = true;
        q2.push([i, n - 1]);
        vis2[i][n - 1] = true;
    }
    // 初始化上下两边界入对应大洋队列
    for (let j = 0; j < n; ++j) {
        q1.push([0, j]);
        vis1[0][j] = true;
        q2.push([m - 1, j]);
        vis2[m - 1][j] = true;
    }

    const bfs = (q: [number, number][], vis: boolean[][]) => {
        while (q.length) {
            const [x, y] = q.shift()!;
            for (let k = 0; k < 4; ++k) {
                const nx = x + dirs[k],
                    ny = y + dirs[k + 1];
                if (
                    nx >= 0 &&
                    nx < m &&
                    ny >= 0 &&
                    ny < n &&
                    !vis[nx][ny] &&
                    // 仅向高度大于等于当前格且未访问的邻格逆流扩展
                    heights[nx][ny] >= heights[x][y]
                ) {
                    vis[nx][ny] = true;
                    q.push([nx, ny]);
                }
            }
        }
    };

    bfs(q1, vis1);
    bfs(q2, vis2);

    const ans: number[][] = [];
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            // 取两份访问矩阵的交集作为最终坐标列表
            if (vis1[i][j] && vis2[i][j]) {
                ans.push([i, j]);
            }
        }
    }
    return ans;
}
