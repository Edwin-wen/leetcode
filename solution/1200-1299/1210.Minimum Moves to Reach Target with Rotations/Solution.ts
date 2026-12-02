// ============================================================================
// 1210. 穿过迷宫的最少移动次数 - 方法一：BFS
// 【算法思路】
// 1. 长度为 2 的蛇可用尾部一维下标 a = i1*n + j1 与朝向 status（0 水平 / 1 垂直）唯一标识，状态总数最多 2*n^2。将 (a, b) 放入队列做按层 BFS，首次到达目标 (n^2-2, n^2-1) 的层数即为最少步数。
// 2. 每步尝试 4 种合法转移：整体右移、整体下移、水平时顺时针旋转（需下方两格均为空）、垂直时逆时针旋转（需右方两格均为空），通过 vis[a][status] 去重。
// 【图示推演】
// 起点: 尾(0,0) 头(0,1), status=0(水平)
// 每层枚举: 右移(j+1), 下移(i+1), 水平顺旋(需 grid[i1+1][j2]==0), 垂直逆旋(需 grid[i2][j1+1]==0)
// 首次出队 (n^2-2, n^2-1) 时返回当前层数 ans；队列耗尽则返回 -1
// 【复杂度分析】
// 时间复杂度：O(n^2)，每个状态至多入队一次；空间复杂度：O(n^2)。
// ============================================================================

function minimumMoves(grid: number[][]): number {
    const n = grid.length;
    const target: number[] = [n * n - 2, n * n - 1];
    const q: number[][] = [[0, 1]];
    const vis = Array.from({ length: n * n }, () => Array(2).fill(false));
    vis[0][0] = true;

    const move = (i1: number, j1: number, i2: number, j2: number) => {
        if (i1 >= 0 && i1 < n && j1 >= 0 && j1 < n && i2 >= 0 && i2 < n && j2 >= 0 && j2 < n) {
            const a = i1 * n + j1;
            const b = i2 * n + j2;
            const status = i1 === i2 ? 0 : 1;
            // 新位置两格为空且状态未访问时入队并标记
            if (!vis[a][status] && grid[i1][j1] == 0 && grid[i2][j2] == 0) {
                q.push([a, b]);
                vis[a][status] = true;
            }
        }
    };

    let ans = 0;
    while (q.length) {
        for (let k = q.length; k; --k) {
            const p: number[] = q.shift();
            if (p[0] === target[0] && p[1] === target[1]) {
                return ans;
            }
            const [i1, j1] = [~~(p[0] / n), p[0] % n];
            const [i2, j2] = [~~(p[1] / n), p[1] % n];
            move(i1, j1 + 1, i2, j2 + 1);
            move(i1 + 1, j1, i2 + 1, j2);
            // 水平状态满足右下格为空时顺时针旋转
            if (i1 == i2 && i1 + 1 < n && grid[i1 + 1][j2] == 0) {
                move(i1, j1, i1 + 1, j1);
            }
            // 垂直状态满足右下格为空时逆时针旋转
            if (j1 == j2 && j1 + 1 < n && grid[i2][j1 + 1] == 0) {
                move(i1, j1, i1, j1 + 1);
            }
        }
        ++ans;
    }
    return -1;
}
