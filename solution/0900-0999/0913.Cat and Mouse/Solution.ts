// ============================================================================
// 913. 猫和老鼠 - 方法一：拓扑排序
//
// 【题目描述】
// 两位玩家分别扮演猫和老鼠，在一张 无向 图上进行游戏，两人轮流行动。
//
// 图的形式是：graph[a] 是一个列表，由满足 ab 是图中的一条边的所有节点 b 组成。
//
// 老鼠从节点 1 开始，第一个出发；猫从节点 2 开始，第二个出发。在节点 0 处有一个洞。
//
// 在每个玩家的行动中，他们 必须 沿着图中与所在当前位置连通的一条边移动。例如，如果老鼠在节点 1 ，那么它必须移动到 graph[1] 中的任一节点。
//
// 此外，猫无法移动到洞中（节点 0）。
//
// 然后，游戏在出现以下三种情形之一时结束：
//
// - 如果猫和老鼠出现在同一个节点，猫获胜。
//
// - 如果老鼠到达洞中，老鼠获胜。
//
// - 如果某一位置重复出现（即，玩家的位置和移动顺序都与上一次行动相同），游戏平局。
//
// 给你一张图 graph ，并假设两位玩家都都以最佳状态参与游戏：
//
// - 如果老鼠获胜，则返回 1；
//
// - 如果猫获胜，则返回 2；
//
// - 如果平局，则返回 0 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：graph = [[2,5],[3],[0,4,5],[1,4,5],[2,3],[0,2,3]]
// 输出：0
//
// 示例 2：
//
// [图示见题面]
//
// 输入：graph = [[1,3],[0],[3],[0,2]]
// 输出：1
//
// 提示：
//
// - 3 <= graph.length <= 50
//
// - 1 <= graph[i].length < graph.length
//
// - 0 <= graph[i][j] < graph.length
//
// - graph[i][j] != i
//
// - graph[i] 互不相同
//
// - 猫和老鼠在游戏中总是可以移动
//
// 【算法思路】
// 1. 用三元组 (m, c, t) 表示游戏状态：老鼠在 m、猫在 c、当前轮到 t（0 为鼠、1 为猫）行动；ans[m][c][t] 记录胜负（默认 0 平局），degree[m][c][t] 记录该状态的合法出度（猫不能进入洞 0）。
// 2. 边界终局入队：老鼠在洞 (0, j, *) 必为鼠胜；猫鼠同格 (i, i, *) 必为猫胜。
// 3. 逆向拓扑排序：从已知胜负的状态 (m, c, t) 反推前驱状态 (pm, pc, pt)。若前驱行动方 pt 与当前胜者相同，则前驱直接必胜并入队；否则将前驱出度减 1，若出度归零说明所有出路均必败，前驱判为对方胜并入队。
// 4. 队列清空后，未被确定的状态即为平局，返回初始状态 ans[1][2][MOUSE_TURN]。
//
// 【图示推演】
// 状态转移逆向推导示意：
//   终局 (0, c, CAT_TURN) [鼠胜] <--- 前驱 (pm, c, MOUSE_TURN)
//     └─ 前驱轮到鼠行动且能一步入洞 -> 直接标记为鼠胜并入队
//   终局 (i, i, MOUSE_TURN) [猫胜] <--- 前驱 (i, pc, CAT_TURN)
//     └─ 前驱轮到猫行动且能一步抓鼠 -> 直接标记为猫胜并入队
//   若某前驱所有后继均被判定为对方胜，出度降为 0 时标记为对方胜。
//
// 【复杂度分析】
// - 时间复杂度：O(n^3)，状态数为 O(n^2)，每个状态最多入队一次并遍历 O(n) 个前驱。
// - 空间复杂度：O(n^2)，用于存储 ans、degree 与 BFS 队列。
// ============================================================================

function catMouseGame(graph: number[][]): number {
    const [HOLE, MOUSE_START, CAT_START] = [0, 1, 2];
    const [MOUSE_TURN, CAT_TURN] = [0, 1];
    const [MOUSE_WIN, CAT_WIN, TIE] = [1, 2, 0];

    function get_prev_states(state: [number, number, number]): [number, number, number][] {
        const [m, c, t] = state;
        const pt = t ^ 1;
        const pre = [] as [number, number, number][];

        if (pt === CAT_TURN) {
            for (const pc of graph[c]) {
                if (pc !== HOLE) {
                    pre.push([m, pc, pt]);
                }
            }
        } else {
            for (const pm of graph[m]) {
                pre.push([pm, c, pt]);
            }
        }
        return pre;
    }

    const n = graph.length;
    const ans: number[][][] = Array.from({ length: n }, () =>
        Array.from({ length: n }, () => [TIE, TIE]),
    );
    const degree: number[][][] = Array.from({ length: n }, () =>
        Array.from({ length: n }, () => [0, 0]),
    );

    for (let i = 0; i < n; i++) {
        for (let j = 1; j < n; j++) {
            // 初始化各状态出度，猫不能进入洞 0 故减去与洞相邻的边
            degree[i][j][MOUSE_TURN] = graph[i].length;
            degree[i][j][CAT_TURN] = graph[j].length;
        }
        for (const j of graph[HOLE]) {
            degree[i][j][CAT_TURN] -= 1;
        }
    }

    const q: [number, number, number][] = [];

    for (let j = 1; j < n; j++) {
        // 边界终局入队：老鼠进洞必胜，猫鼠同格猫必胜
        ans[0][j][MOUSE_TURN] = ans[0][j][CAT_TURN] = MOUSE_WIN;
        q.push([0, j, MOUSE_TURN], [0, j, CAT_TURN]);
    }
    for (let i = 1; i < n; i++) {
        ans[i][i][MOUSE_TURN] = ans[i][i][CAT_TURN] = CAT_WIN;
        q.push([i, i, MOUSE_TURN], [i, i, CAT_TURN]);
    }

    while (q.length > 0) {
        const state = q.shift()!;
        const [m, c, t] = state;
        const result = ans[m][c][t];

        for (const prev_state of get_prev_states(state)) {
            const [pm, pc, pt] = prev_state;
            if (ans[pm][pc][pt] === TIE) {
                // 前驱行动方与当前胜者一致时，前驱直接必胜
                const win =
                    (result === MOUSE_WIN && pt === MOUSE_TURN) ||
                    (result === CAT_WIN && pt === CAT_TURN);
                if (win) {
                    ans[pm][pc][pt] = result;
                    q.push(prev_state);
                } else {
                    // 否则前驱出度减 1，出度归零说明无路可走、判为对方胜
                    degree[pm][pc][pt] -= 1;
                    if (degree[pm][pc][pt] === 0) {
                        ans[pm][pc][pt] = result;
                        q.push(prev_state);
                    }
                }
            }
        }
    }

    return ans[MOUSE_START][CAT_START][MOUSE_TURN];
}
