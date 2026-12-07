// ============================================================================
// 3552. 网格传送门旅游 - 方法一：0-1 BFS
// 【算法思路】
// 网格中向四邻域移动的边权为 1，同字母传送门之间传送的边权为 0，且每个字母的传送门最多使用一次。这是典型的边权仅为 0 和 1 的最短路问题，适合使用双端队列 0-1 BFS。
// 先预处理哈希表 g，将每个大写字母对应的所有网格坐标分组保存。从 (0, 0) 出发，维护最短距离数组 dist。
// 每次从队头弹出 (i, j)：若到达终点直接返回；若该位置是尚未使用的传送门字母 c，则将 g[c] 中所有更优位置以距离 d 压入队头并删除 g[c]（防止重复传送）；再向四个方向扩展非障碍物邻居，以距离 d + 1 压入队尾。
// 【图示推演】
// 以 matrix = [「A..」, 「.A.」, 「...」] 为例：
// 1. 初始队头弹出 (0, 0) (d=0)，为传送门 'A' -> 零代价传送至 (1, 1) (d=0) 压入队头，并删除 'A'
// 2. 队头弹出 (1, 1) (d=0) -> 普通移动扩展 (1, 2) (d=1), (2, 1) (d=1) 压入队尾
// 3. 弹出 (1, 2) (d=1) -> 扩展终点 (2, 2) (d=2)，最终返回 2
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个格子和每个传送门字母最多被松弛处理常数次。
// 空间复杂度：O(m * n)，距离数组、双端队列与传送门映射表均占 O(m * n) 空间。
//
// 【语言实现说明】
// TypeScript 版本使用定长数组与双向指针手动实现 O(1) 双端队列，避免内置数组 shift/unshift 的 O(n) 开销。
// ============================================================================

function minMoves(matrix: string[]): number {
    const m = matrix.length,
        n = matrix[0].length;
    const g = new Map<string, [number, number][]>();
    for (let i = 0; i < m; i++) {
        for (let j = 0; j < n; j++) {
            const c = matrix[i][j];
            if (/^[A-Za-z]$/.test(c)) {
                if (!g.has(c)) g.set(c, []);
                g.get(c)!.push([i, j]);
            }
        }
    }

    const dirs = [-1, 0, 1, 0, -1];
    const INF = Number.MAX_SAFE_INTEGER;
    const dist: number[][] = Array.from({ length: m }, () => Array(n).fill(INF));
    dist[0][0] = 0;

    // 使用定长数组与左右指针手动实现 O(1) 双端队列
    const cap = m * n * 2 + 5;
    const dq = new Array<[number, number]>(cap);
    let l = cap >> 1,
        r = cap >> 1;
    const pushFront = (v: [number, number]) => {
        dq[--l] = v;
    };
    const pushBack = (v: [number, number]) => {
        dq[r++] = v;
    };
    const popFront = (): [number, number] => dq[l++];
    const empty = () => l === r;

    pushBack([0, 0]);

    while (!empty()) {
        const [i, j] = popFront();
        const d = dist[i][j];
        if (i === m - 1 && j === n - 1) return d;

        const c = matrix[i][j];
        if (g.has(c)) {
            for (const [x, y] of g.get(c)!) {
                if (d < dist[x][y]) {
                    dist[x][y] = d;
                    // 零代价传送压入队头，随后删除该传送门字母
                    pushFront([x, y]);
                }
            }
            g.delete(c);
        }

        for (let idx = 0; idx < 4; idx++) {
            const x = i + dirs[idx],
                y = j + dirs[idx + 1];
            if (0 <= x && x < m && 0 <= y && y < n && matrix[x][y] !== '#' && d + 1 < dist[x][y]) {
                dist[x][y] = d + 1;
                // 普通四方向移动代价为 1，压入队尾
                pushBack([x, y]);
            }
        }
    }
    return -1;
}
