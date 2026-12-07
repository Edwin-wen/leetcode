// ============================================================================
// 3235. 判断矩形的两个角落是否可达 - 方法一：DFS + 数学
// 【题目描述】
// 给你两个正整数 xCorner 和 yCorner 和一个二维整数数组 circles ，其中 circles[i] = [x_i, y_i, r_i] 表示一个圆心在 (x_i, y_i) 半径为 r_i 的圆。
//
// 坐标平面内有一个左下角在原点，右上角在 (xCorner, yCorner) 的矩形。你需要判断是否存在一条从左下角到右上角的路径满足：路径 完全 在矩形内部，不会 触碰或者经过 任何 圆的内部和边界，同时 只 在起点和终点接触到矩形。
//
// 如果存在这样的路径，请你返回 true ，否则返回 false 。
//
// 示例 1：
//
// 输入：X = 3, Y = 4, circles = [[2,1,1]]
//
// 输出：true
//
// 解释：
//
// [图示见题面]
//
// 黑色曲线表示一条从 (0, 0) 到 (3, 4) 的路径。
//
// 示例 2：
//
// 输入：X = 3, Y = 3, circles = [[1,1,2]]
//
// 输出：false
//
// 解释：
//
// [图示见题面]
//
// 不存在从 (0, 0) 到 (3, 3) 的路径。
//
// 示例 3：
//
// 输入：X = 3, Y = 3, circles = [[2,1,1],[1,2,1]]
//
// 输出：false
//
// 解释：
//
// [图示见题面]
//
// 不存在从 (0, 0) 到 (3, 3) 的路径。
//
// 示例 4：
//
// 输入：X = 4, Y = 4, circles = [[5,5,1]]
//
// 输出：true
//
// 解释：
//
// [图示见题面]
//
// 提示：
//
// - 3 <= xCorner, yCorner <= 10^9
//
// - 1 <= circles.length <= 1000
//
// - circles[i].length == 3
//
// - 1 <= x_i, y_i, r_i <= 10^9
//
// 【算法思路】
// 若起点 (0, 0) 或终点 (xCorner, yCorner) 落在任意圆内（含边界），则必然不可达；否则只有当若干在矩形内相交的圆连通并同时触碰「左/上边界」与「右/下边界」时，才会阻断对角路径。
// 从所有触碰左或上边界的圆出发做 DFS，若两圆相交且连心线上按半径比例分割的交点位于矩形内部，则沿该边继续搜索，一旦触及右或下边界即返回不可达。
// 【图示推演】
// 矩形 (0,0)-(xCorner,yCorner):
//   上边界 ───────┐
//   │   ○─○       │  若圆链连通 左╱上边界 与 右╱下边界
//   │      ╲      │  则完全阻断 (0,0) -> (xCorner,yCorner)
//   └───────●─────┘  下边界
// 对每个触碰左╱上边界的圆执行 DFS，判定能否到达触碰右╱下边界的圆
// 【复杂度分析】
// 时间复杂度 O(n^2)，空间复杂度 O(n)，其中 n 为圆的数量。
// ============================================================================

function canReachCorner(xCorner: number, yCorner: number, circles: number[][]): boolean {
    const inCircle = (x: bigint, y: bigint, cx: bigint, cy: bigint, r: bigint): boolean => {
        const dx = x - cx;
        const dy = y - cy;
        return dx * dx + dy * dy <= r * r;
    };

    const crossLeftTop = (cx: bigint, cy: bigint, r: bigint): boolean => {
        const a = BigInt(Math.abs(Number(cx))) <= r && cy >= 0n && cy <= BigInt(yCorner);
        const b =
            BigInt(Math.abs(Number(cy - BigInt(yCorner)))) <= r &&
            cx >= 0n &&
            cx <= BigInt(xCorner);
        return a || b;
    };

    const crossRightBottom = (cx: bigint, cy: bigint, r: bigint): boolean => {
        const a =
            BigInt(Math.abs(Number(cx - BigInt(xCorner)))) <= r &&
            cy >= 0n &&
            cy <= BigInt(yCorner);
        const b = BigInt(Math.abs(Number(cy))) <= r && cx >= 0n && cx <= BigInt(xCorner);
        return a || b;
    };

    const n = circles.length;
    const vis: boolean[] = new Array(n).fill(false);

    const dfs = (i: number): boolean => {
        const [x1, y1, r1] = circles[i].map(BigInt);
        // 已到达触碰右或下边界的圆，说明路径被阻断
        if (crossRightBottom(x1, y1, r1)) {
            return true;
        }
        vis[i] = true;
        for (let j = 0; j < n; j++) {
            if (vis[j]) continue;
            const [x2, y2, r2] = circles[j].map(BigInt);
            if ((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2) > (r1 + r2) * (r1 + r2)) {
                continue;
            }
            if (
                // 两圆相交且连心线定比分点在矩形内部，继续深搜圆 j
                x1 * r2 + x2 * r1 < (r1 + r2) * BigInt(xCorner) &&
                y1 * r2 + y2 * r1 < (r1 + r2) * BigInt(yCorner) &&
                dfs(j)
            ) {
                return true;
            }
        }
        return false;
    };

    for (let i = 0; i < n; i++) {
        const [x, y, r] = circles[i].map(BigInt);
        // 起点或终点被圆覆盖，直接返回不可达
        if (inCircle(0n, 0n, x, y, r) || inCircle(BigInt(xCorner), BigInt(yCorner), x, y, r)) {
            return false;
        }
        if (!vis[i] && crossLeftTop(x, y, r) && dfs(i)) {
            return false;
        }
    }

    return true;
}
