// ============================================================================
// 2368. 受限条件下可到达节点的数目 - 方法二：BFS
//
// 【算法思路】
// 建图后同样将所有受限节点预先标记为已访问，避免跨入受限分支。
// 使用队列从节点 0 开始广度优先搜索：每出队一个节点答案加一，并将其所有未访问邻居标记已访问后入队，队列为空时返回总数。
//
// 【图示推演】
// 示例：n = 7, restricted = [4, 5]
//   初始 vis={0, 4, 5}, q=[0], ans=0
//   弹出 0(ans=1) -> 邻居 1 入队；弹出 1(ans=2) -> 邻居 2, 3 入队
//   依次弹出 2(ans=3), 3(ans=4) -> 队列空，返回 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点至多入队出队一次。
// 空间复杂度：O(n)，用于邻接表、访问数组和队列。
//
// 【语言实现说明】
// 本文件使用数组 pop() 弹出元素（后进先出），遍历顺序等同于迭代 DFS，仍线性访问所有可达节点。
// ============================================================================

function reachableNodes(n: number, edges: number[][], restricted: number[]): number {
    const vis: boolean[] = Array(n).fill(false);
    const g: number[][] = Array.from({ length: n }, () => []);
    for (const [a, b] of edges) {
        g[a].push(b);
        g[b].push(a);
    }
    for (const i of restricted) {
        // 预先标记受限节点为已访问
        vis[i] = true;
    }
    const q: number[] = [0];
    let ans = 0;
    // 循环弹出可达节点并累加计数
    for (vis[0] = true; q.length; ++ans) {
        const i = q.pop()!;
        for (const j of g[i]) {
            // 将未访问邻居标记并压入容器
            if (!vis[j]) {
                vis[j] = true;
                q.push(j);
            }
        }
    }
    return ans;
}
