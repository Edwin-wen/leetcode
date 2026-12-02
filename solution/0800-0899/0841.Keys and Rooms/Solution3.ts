// ============================================================================
// 841. 钥匙和房间 - 方法三：显式栈迭代 DFS
// 【算法思路】
// 当房间钥匙连成长链时，递归 DFS 的调用深度可达 n = 1000（在 Python 等语言中可能触发递归上限）。
// 改用显式栈 stk 模拟深度优先搜索：初始压入房间 0，每次弹出栈顶房间 i，若已访问则跳过，否则标记 vis[i] = true 并将 rooms[i] 中所有钥匙压入栈。
// 循环结束后检查是否所有房间均已被标记为已访问。
// 【图示推演】
// 以 rooms = [[1], [2], [3], []] 为例：
//   初始 stk=[0] -> 弹 0 压 1 -> 弹 1 压 2 -> 弹 2 压 3 -> 弹 3
//   vis = [true, true, true, true]，全部可达返回 true。
// 【复杂度分析】
// 时间复杂度：O(n + m)，每个房间展开一次，每把钥匙入栈出栈一次。
// 空间复杂度：O(n + m)，用于访问标记数组与显式栈。
// ============================================================================

function canVisitAllRooms(rooms: number[][]): boolean {
    const n = rooms.length;
    const vis: boolean[] = Array(n).fill(false);
    const stk: number[] = [0];
    while (stk.length) {
        // 从显式栈顶弹出房间编号
        const i = stk.pop()!;
        if (vis[i]) {
            continue;
        }
        vis[i] = true;
        for (const j of rooms[i]) {
            // 将该房间内的钥匙全部压入栈
            stk.push(j);
        }
    }
    // 确认所有房间均已被访问
    return vis.every(v => v);
}
