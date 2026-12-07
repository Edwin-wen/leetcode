// ============================================================================
// 1728. 猫和老鼠 II - 方法一：逆向拓扑排序（博弈论状态图）
//
// 【题目描述】
// 一只猫和一只老鼠在玩一个叫做猫和老鼠的游戏。
//
// 它们所处的环境设定是一个 rows x cols 的方格 grid ，其中每个格子可能是一堵墙、一块地板、一位玩家（猫或者老鼠）或者食物。
//
// - 玩家由字符 'C' （代表猫）和 'M' （代表老鼠）表示。
//
// - 地板由字符 '.' 表示，玩家可以通过这个格子。
//
// - 墙用字符 '#' 表示，玩家不能通过这个格子。
//
// - 食物用字符 'F' 表示，玩家可以通过这个格子。
//
// - 字符 'C' ， 'M' 和 'F' 在 grid 中都只会出现一次。
//
// 猫和老鼠按照如下规则移动：
//
// - 老鼠 先移动 ，然后两名玩家轮流移动。
//
// - 每一次操作时，猫和老鼠可以跳到上下左右四个方向之一的格子，他们不能跳过墙也不能跳出 grid 。
//
// - catJump 和 mouseJump 是猫和老鼠分别跳一次能到达的最远距离，它们也可以跳小于最大距离的长度。
//
// - 它们可以停留在原地。
//
// - 老鼠可以跳跃过猫的位置。
//
// 游戏有 4 种方式会结束：
//
// - 如果猫跟老鼠处在相同的位置，那么猫获胜。
//
// - 如果猫先到达食物，那么猫获胜。
//
// - 如果老鼠先到达食物，那么老鼠获胜。
//
// - 如果老鼠不能在 1000 次操作以内到达食物，那么猫获胜。
//
// 给你 rows x cols 的矩阵 grid 和两个整数 catJump 和 mouseJump ，双方都采取最优策略，如果老鼠获胜，那么请你返回 true ，否则返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：grid = ["####F","#C...","M...."], catJump = 1, mouseJump = 2
// 输出：true
// 解释：猫无法抓到老鼠，也没法比老鼠先到达食物。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：grid = ["M.C...F"], catJump = 1, mouseJump = 4
// 输出：true
//
// 示例 3：
//
// 输入：grid = ["M.C...F"], catJump = 1, mouseJump = 3
// 输出：false
//
// 示例 4：
//
// 输入：grid = ["C...#","...#F","....#","M...."], catJump = 2, mouseJump = 5
// 输出：false
//
// 示例 5：
//
// 输入：grid = [".M...","..#..","#..#.","C#.#.","...#F"], catJump = 3, mouseJump = 1
// 输出：true
//
// 提示：
//
// - rows == grid.length
//
// - cols = grid[i].length
//
// - 1
//
// - grid[i][j] 只包含字符 'C' ，'M' ，'F' ，'.' 和 '#' 。
//
// - grid 中只包含一个 'C' ，'M' 和 'F' 。
//
// - 1
//
// 【算法思路】
// 将二维网格展平为一维编号 v = i * n + j，分别预处理老鼠和猫从每个合法格子可一步跳达的邻接表 gMouse 与 gCat。
// 定义博弈状态 (m, c, t)：老鼠在 m、猫在 c、当前轮到 t 移动（0 表示鼠，1 表示猫）；ans[m][c][t] 为 1 表示鼠胜，2 表示猫胜，0 表示未决；degree[m][c][t] 记录该状态的合法后继状态数。
// 从所有已知终局（鼠先到食物、猫先到食物、猫鼠同格）入队出发做逆向拓扑排序：若前驱状态的行动方与当前胜方一致，则前驱状态立即必胜；否则将前驱状态出度减 1，若出度归零说明所有走法皆导致对方胜，故前驱状态必败。
//
// 【图示推演】
// 终局初始化（入队）：
//   (food, i, 1) -> ans=1（鼠刚跳到食物，鼠胜）
//   (i, food, 0) -> ans=2（猫刚跳到食物，猫胜）
//   (i, i, 0/1)  -> ans=2（猫鼠同格，猫胜）
// 逆推前驱 (pm, pc, pt) <- (m, c, t)（胜方 res）：
//   若 pt == res - 1：行动方可主动走到必胜态 -> ans[pm][pc][pt] = res 入队
//   否则：degree[pm][pc][pt]--，归 0 时说明无路可逃 -> ans[pm][pc][pt] = res 入队
// 最终判断初始态 ans[mouseStart][catStart][0] == 1
//
// 【复杂度分析】
// - 时间复杂度：O(m^2 * n^2 * (m + n))，状态总数为 2 * (m*n)^2，每个状态最多沿四个方向扩展 O(m + n) 条边。
// - 空间复杂度：O(m^2 * n^2)，用于存储 degree、ans 状态表及拓扑队列。
// ============================================================================

function canMouseWin(grid: string[], catJump: number, mouseJump: number): boolean {
    const m = grid.length;
    const n = grid[0].length;

    let catStart = 0;
    let mouseStart = 0;
    let food = 0;

    const dirs = [-1, 0, 1, 0, -1];

    const gMouse: number[][] = Array.from({ length: m * n }, () => []);
    const gCat: number[][] = Array.from({ length: m * n }, () => []);

    for (let i = 0; i < m; i++) {
        for (let j = 0; j < n; j++) {
            const c = grid[i][j];

            if (c === '#') continue;

            const v = i * n + j;

            if (c === 'C') catStart = v;
            else if (c === 'M') mouseStart = v;
            else if (c === 'F') food = v;

            for (let d = 0; d < 4; d++) {
                const a = dirs[d];
                const b = dirs[d + 1];

                // 沿四个方向预处理老鼠与猫在跳跃范围内可达的邻接点
                for (let k = 0; k <= mouseJump; k++) {
                    const x = i + k * a;
                    const y = j + k * b;

                    if (!(0 <= x && x < m && 0 <= y && y < n && grid[x][y] !== '#')) break;

                    gMouse[v].push(x * n + y);
                }

                for (let k = 0; k <= catJump; k++) {
                    const x = i + k * a;
                    const y = j + k * b;

                    if (!(0 <= x && x < m && 0 <= y && y < n && grid[x][y] !== '#')) break;

                    gCat[v].push(x * n + y);
                }
            }
        }
    }

    function getPrevStates(m: number, c: number, t: number, ans: number[][][]): number[][] {
        const pt = t ^ 1;
        const pre: number[][] = [];

        if (pt === 1) {
            for (const pc of gCat[c]) {
                if (ans[m][pc][1] === 0) pre.push([m, pc, pt]);
            }
        } else {
            for (const pm of gMouse[m]) {
                if (ans[pm][c][0] === 0) pre.push([pm, c, pt]);
            }
        }

        return pre;
    }

    function calc(): number {
        const N = m * n;

        const degree: number[][][] = Array.from({ length: N }, () =>
            Array.from({ length: N }, () => [0, 0]),
        );

        const ans: number[][][] = Array.from({ length: N }, () =>
            Array.from({ length: N }, () => [0, 0]),
        );

        for (let i = 0; i < N; i++) {
            for (let j = 0; j < N; j++) {
                degree[i][j][0] = gMouse[i].length;
                degree[i][j][1] = gCat[j].length;
            }
        }

        const q: number[][] = [];

        for (let i = 0; i < N; i++) {
            // 初始化所有终局状态并入队
            ans[food][i][1] = 1;
            ans[i][food][0] = 2;
            ans[i][i][1] = 2;
            ans[i][i][0] = 2;

            q.push([food, i, 1]);
            q.push([i, food, 0]);
            q.push([i, i, 0]);
            q.push([i, i, 1]);
        }

        while (q.length) {
            const [mPos, cPos, t] = q.shift()!;
            const currentAns = ans[mPos][cPos][t];

            for (const [pm, pc, pt] of getPrevStates(mPos, cPos, t, ans)) {
                // 前驱行动方与当前胜方一致则直接必胜，否则扣减出度直至归 0
                if (pt === currentAns - 1) {
                    ans[pm][pc][pt] = currentAns;
                    q.push([pm, pc, pt]);
                } else {
                    degree[pm][pc][pt]--;
                    if (degree[pm][pc][pt] === 0) {
                        ans[pm][pc][pt] = currentAns;
                        q.push([pm, pc, pt]);
                    }
                }
            }
        }

        // 返回初始状态下老鼠先手的博弈结果
        return ans[mouseStart][catStart][0];
    }

    return calc() === 1;
}
