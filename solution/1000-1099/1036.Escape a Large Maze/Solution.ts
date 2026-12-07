// ============================================================================
// 1036. 逃离大迷宫 - 方法一：DFS
//
// 【题目描述】
// 在一个 10^6 x 10^6 的网格中，每个网格上方格的坐标为 (x, y) 。
//
// 现在从源方格 source = [s_x, s_y] 开始出发，意图赶往目标方格 target = [t_x, t_y] 。数组 blocked 是封锁的方格列表，其中每个 blocked[i] = [x_i, y_i] 表示坐标为 (x_i, y_i) 的方格是禁止通行的。
//
// 每次移动，都可以走到网格中在四个方向上相邻的方格，只要该方格 不 在给出的封锁列表 blocked 上。同时，不允许走出网格。
//
// 只有在可以通过一系列的移动从源方格 source 到达目标方格 target 时才返回 true。否则，返回 false。
//
// 示例 1：
//
// 输入：blocked = [[0,1],[1,0]], source = [0,0], target = [0,2]
// 输出：false
// 解释：
// 从源方格无法到达目标方格，因为我们无法在网格中移动。
// 无法向北或者向东移动是因为方格禁止通行。
// 无法向南或者向西移动是因为不能走出网格。
//
// 示例 2：
//
// 输入：blocked = [], source = [0,0], target = [999999,999999]
// 输出：true
// 解释：
// 因为没有方格被封锁，所以一定可以到达目标方格。
//
// 提示：
//
// - 0
//
// - blocked[i].length == 2
//
// - 0
//
// - source.length == target.length == 2
//
// - 0
//
// - source != target
//
// - 题目数据保证 source 和 target 不在封锁列表内
//
// 【算法思路】
// 网格规模达 10^6 x 10^6，但障碍数 k = |blocked| <= 200。k 个障碍贴着网格角落斜向排列时，最多能围住 k*(k-1)/2 <= k^2/2 个方格。
// 因此分别从 source 和 target 出发做深度优先搜索：若中途遇到对方，或访问的方格数超过 m = k^2 / 2（说明已突破最大可能包围圈），则该端未被围死；两端均未被围死时必然可达。
//
// 【图示推演】
// 假设 |blocked| = k，最大包围面积出现在角落直角三角形：
//   (0,0) . . X
//   . . X
//   . X          面积 <= k*(k-1)/2 < k^2/2
// 双向 DFS：source 能访问 > m 格（或直达 target）且 target 能访问 > m 格（或直达 source）=> true
//
// 【复杂度分析】
// - 时间复杂度：O(k^2)，其中 k 为 blocked 的长度，每次 DFS 最多访问 k^2 / 2 + 1 个格子。
// - 空间复杂度：O(k^2)，哈希集合与递归栈最多存储 O(k^2) 个坐标状态。
// ============================================================================

function isEscapePossible(blocked: number[][], source: number[], target: number[]): boolean {
    const n = 10 ** 6;
    // k 个障碍最多能围住的格子数上界为 k^2 / 2
    const m = (blocked.length ** 2) >> 1;
    const dirs = [-1, 0, 1, 0, -1];

    const s = new Set<number>();
    const f = (i: number, j: number): number => i * n + j;

    for (const [x, y] of blocked) {
        s.add(f(x, y));
    }

    const dfs = (sx: number, sy: number, tx: number, ty: number, vis: Set<number>): boolean => {
        vis.add(f(sx, sy));
        // 已访问格子数超过最大包围面积，说明未被围死
        if (vis.size > m) {
            return true;
        }
        for (let k = 0; k < 4; k++) {
            const x = sx + dirs[k],
                y = sy + dirs[k + 1];
            if (x >= 0 && x < n && y >= 0 && y < n) {
                if (x === tx && y === ty) {
                    return true;
                }
                const key = f(x, y);
                if (!s.has(key) && !vis.has(key) && dfs(x, y, tx, ty, vis)) {
                    return true;
                }
            }
        }
        return false;
    };

    // 必须同时验证 source 与 target 双方均未被围死
    return (
        dfs(source[0], source[1], target[0], target[1], new Set()) &&
        dfs(target[0], target[1], source[0], source[1], new Set())
    );
}
