// ============================================================================
// 1810. 隐藏网格下的最小消耗路径 - 方法一：DFS 建图 + 堆优化 Dijkstra
//
// 【题目描述】
// 这是一个交互问题。
//
// 有一个机器人存在于网格中，你需要通过不断尝试使他从初始单元到达目标单元。网格的规格为m x n，并且每个单元的属性值要不为空，要不已被占用。题目保证初始网格和目标网格不同且均为空。
//
// 每个单元格都有消耗值，你需要在每次移动至此单元格后支付该费用。在机器人启动前，初始单元的费用不被计算在内。
//
// 你需要找到机器人移动至目标网格的最小总消耗。但可惜的是你并不知道网格的尺寸、初始单元和目标单元。你只允许通过询问GridMaster类获得信息。
//
// GridMaster类存在以下功能：
//
// - boolean canMove(char direction) 当机器人可以向这个方向移动时，返回true；反之返回false。
//
// - int move(char direction) 沿该方向移动机器人，并返回移动到该单元的消耗值。如果此移动将机器人移动到被占有的单元格或离开网格，则移动将被忽略，机器人将保持在相同的位置，函数将返回-1。
//
// - boolean isTarget() ：如果机器人当前位于目标单元格上，则返回true；反之返回 false 。
//
// 请注意，上述函数中的方向应该是{ 'U'、'D'、'L'、'R' }中的字符，分别表示向上、向下、左和右方向。
//
// 返回使机器人从其初始起始单元到目标单元的最小总消耗。如果单元格之间不存在有效路径，则返回-1。
//
// 测试实例:
//
// 测试输入一个大小为m x n的二维数组 grid 和四个int型参数 r1, c1, r2, 和 c2 :
//
// - grid[i][j] == 0 表示网格 (i, j) 已被占用。
//
// - grid[i][j] >= 1 表示网格单元 (i, j) 为空并且 grid[i][j] 的值为移动至此网格的成本值。
//
// - (r1, c1) 为初始单元。
//
// - (r2, c2) 为目标单元。
//
// 请注意，你将无法在你的代码中获知这些信息。
//
// 示例 1:
//
// 输入: grid = [[2,3],[1,1]], r1 = 0, c1 = 1, r2 = 1, c2 = 0
// 输出: 2
// 解释: 其中一种可能路径描述如下：
// 机器人最开始站在单元格 (0, 1) ，用 3 表示
// - master.canMove('U') 返回 false
// - master.canMove('D') 返回 true
// - master.canMove('L') 返回 true
// - master.canMove('R') 返回 false
// - master.move('L') 机器人移动到单元格 (0, 0) 并返回 2
// - master.isTarget() 返回 false
// - master.canMove('U') 返回 false
// - master.canMove('D') 返回 true
// - master.canMove('L') 返回 false
// - master.canMove('R') 返回 true
// - master.move('D') 机器人移动到单元格 (1, 0) 并返回 1
// - master.isTarget() 返回 true
// - master.move('L') 机器人不移动并返回 -1
// - master.move('R') 机器人移动到单元格 (1, 1) 并返回 1
// 现在我们知道了机器人达到目标单元(1, 0)的最小消耗成本为2。
//
// 示例 2:
//
// 输入: grid = [[0,3,1],[3,4,2],[1,2,0]], r1 = 2, c1 = 0, r2 = 0, c2 = 2
// 输出: 9
// 解释: 最小消耗路径为 (2,0) -> (2,1) -> (1,1) -> (1,2) -> (0,2).
//
// 示例 3:
//
// 输入: grid = [[1,0],[0,1]], r1 = 0, c1 = 0, r2 = 1, c2 = 1
// 输出: -1
// 解释: 不存在可使机器人到达目标单元的路径。
//
// 提示:
//
// - 1
//
// - m == grid.length
//
// - n == grid[i].length
//
// - 0
//
// 【算法思路】
// 网格大小不超过 100 x 100，可将起点固定在 200 x 200 画布的中心 (100, 100)，保证探索不会越界。
// 第一步：使用 DFS 结合 master.canMove 和 master.move 遍历所有可达格子，记录每个格子的进入代价 g[x][y] 以及终点坐标，
// 每次递归返回前沿反方向 (k + 2) % 4 移回原位，恢复机器人现场。
// 第二步：若终点可达，则在已知非负权网格图上运行小根堆优化的 Dijkstra 算法，求起点到终点的最小消耗路径。
//
// 【图示推演】
// 起点 (100, 100), g[100][100] = 0
// DFS 探索: 尝试 U/R/D/L -> move 进入记录 g[nx][ny] -> 递归 -> 反向 move 回溯
// 建图完成后运行 Dijkstra:
//   pq 弹出当前最小代价 (w, x, y) -> 到达 target 直接返回 w
//   否则松弛四邻域并入堆。
//
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，DFS 建图 O(mn)，堆优化 Dijkstra 为 O(mn log(mn))。
// 空间复杂度：O(mn)，存储网格代价数组、距离数组及优先队列。
// ============================================================================

/**
 * // This is the GridMaster's API interface.
 * // You should not implement it, or speculate about its implementation
 * function GridMaster() {
 *
 *     @param {character} direction
 *     @return {boolean}
 *     this.canMove = function(direction) {
 *         ...
 *     };
 *     @param {character} direction
 *     @return {integer}
 *     this.move = function(direction) {
 *         ...
 *     };
 *     @return {boolean}
 *     this.isTarget = function() {
 *         ...
 *     };
 * };
 */

/**
 * @param {GridMaster} master
 * @return {integer}
 */
var findShortestPath = function (master) {
    const [m, n] = [200, 200];
    const [sx, sy] = [100, 100];
    const inf = Number.MAX_SAFE_INTEGER;
    const dirs = [-1, 0, 1, 0, -1];
    const s = ['U', 'R', 'D', 'L'];
    const g = Array.from({ length: m }, () => Array(n).fill(-1));
    let target = [-1, -1];
    const dfs = (x, y) => {
        if (master.isTarget()) {
            target = [x, y];
        }
        for (let k = 0; k < 4; ++k) {
            const dx = dirs[k],
                dy = dirs[k + 1];
            const nx = x + dx,
                ny = y + dy;
            if (
                0 <= nx &&
                nx < m &&
                0 <= ny &&
                ny < n &&
                g[nx][ny] === -1 &&
                master.canMove(s[k])
            ) {
                // 向方向 k 移动记录消耗，递归后沿反方向回溯恢复位置
                g[nx][ny] = master.move(s[k]);
                dfs(nx, ny);
                master.move(s[(k + 2) % 4]);
            }
        }
    };
    g[sx][sy] = 0;
    dfs(sx, sy);
    if (target[0] === -1 && target[1] === -1) {
        return -1;
    }
    const dist = Array.from({ length: m }, () => Array(n).fill(inf));
    dist[sx][sy] = 0;
    const pq = new MinPriorityQueue(node => node[0]);
    pq.enqueue([0, sx, sy]);
    while (!pq.isEmpty()) {
        const [w, x, y] = pq.dequeue();
        // 小根堆首次弹出终点即为最小消耗路径
        if (x === target[0] && y === target[1]) {
            return w;
        }
        if (w > dist[x][y]) {
            continue;
        }
        for (let k = 0; k < 4; ++k) {
            const nx = x + dirs[k],
                ny = y + dirs[k + 1];
            if (0 <= nx && nx < m && 0 <= ny && ny < n && g[nx][ny] !== -1) {
                const nd = w + g[nx][ny];
                // 松弛四邻域最短距离并将更优状态入堆
                if (nd < dist[nx][ny]) {
                    dist[nx][ny] = nd;
                    pq.enqueue([nd, nx, ny]);
                }
            }
        }
    }
    return -1;
};
