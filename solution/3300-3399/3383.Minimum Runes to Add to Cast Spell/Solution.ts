// ============================================================================
// 3383. 施法所需最低符文数量 - 方法一：BFS 闭包 + 逆后序贪心
// 【算法思路】
// 先从所有魔法水晶 crystals 出发做多源 BFS，将所有已能接收到魔力的焦点标记为 vis = 1。
// 对剩余未点亮的节点执行 DFS，标记 vis = 2 并记录后序遍历序列 seq；逆序遍历 seq（等价于在缩点后的 DAG 上按拓扑序从源点开始处理），每遇到仍未点亮（vis == 2）的节点，就必须向其添加 1 条新符文，再从该点 BFS 点亮其所有可达节点。
// 【图示推演】
// 示例 2: n=7, crystals=[3,5], 边 0->1->2->0, 3->4, 5->6
// 1. 多源 BFS(3, 5) 点亮 {3, 4, 5, 6} (vis=1)
// 2. 剩余 {0, 1, 2} 做 DFS 得后序 seq = [2, 1, 0] (vis=2)
// 3. 逆序遍历 seq: 遇到 0 (vis==2) -> ans++(=1), BFS(0) 点亮 {0, 1, 2}
// 4. 后续 1, 2 已是 vis==1 跳过 -> 返回 1
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为节点数，m 为边数，每个点最多被 BFS 和 DFS 各访问一次。空间复杂度：O(n + m)。
// ============================================================================

function minRunesToAdd(
    n: number,
    crystals: number[],
    flowFrom: number[],
    flowTo: number[],
): number {
    const g: number[][] = Array.from({ length: n }, () => []);
    for (let i = 0; i < flowFrom.length; i++) {
        const a = flowFrom[i],
            b = flowTo[i];
        g[a].push(b);
    }

    const vis: number[] = Array(n).fill(0);
    for (const x of crystals) {
        vis[x] = 1;
    }

    const bfs = (q: number[]) => {
        while (q.length > 0) {
            const a = q.shift()!;
            for (const b of g[a]) {
                if (vis[b] === 1) continue;
                vis[b] = 1;
                q.push(b);
            }
        }
    };

    const seq: number[] = [];
    const dfs = (a: number) => {
        vis[a] = 2;
        for (const b of g[a]) {
            if (vis[b] > 0) continue;
            dfs(b);
        }
        seq.push(a);
    };

    // 从初始水晶出发 BFS 标记已点亮节点
    bfs(crystals);

    // 对剩余节点做 DFS 记录后序序列 seq
    for (let i = 0; i < n; i++) {
        if (vis[i] === 0) {
            dfs(i);
        }
    }

    seq.reverse();

    let ans = 0;
    // 逆序遍历 seq，未点亮则新增 1 条符文并 BFS 扩展
    for (const i of seq) {
        if (vis[i] === 2) {
            bfs([i]);
            vis[i] = 1;
            ans++;
        }
    }

    return ans;
}
