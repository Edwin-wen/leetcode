// ============================================================================
// 2316. 统计无向图中无法互相到达点对数 - 方法二：显式栈迭代 DFS
// 【算法思路】
// 当无向图退化为长链时，递归 DFS 可能导致调用栈溢出；改用显式栈迭代求每个连通分量的大小 t。
// 从每个未访问节点出发，入栈时立即标记 vis，弹栈时计数 cnt++，并将所有未访问邻居标记后压栈。
// 每求得一个连通分量大小 t，将 s * t 累加至不可达点对总数 ans，再更新前缀节点总数 s += t。
// 【图示推演】
// n = 7, 连通分量 {0,2,4,5}(t=4), {1,6}(t=2), {3}(t=1)
// 从 0 压栈 -> 弹出并扩展 2,5,4 -> 统计 t=4, ans=0, s=4
// 从 1 压栈 -> 弹出并扩展 6     -> 统计 t=2, ans=8, s=6
// 从 3 压栈 -> 弹出             -> 统计 t=1, ans=14, s=7
// 【复杂度分析】
// 时间复杂度：O(n + m)，每个节点入栈出栈各一次，每条边检查两次。
// 空间复杂度：O(n + m)，邻接表、访问数组与显式栈共占线性空间。
// ============================================================================

function countPairs(n: number, edges: number[][]): number {
    const g: number[][] = Array.from({ length: n }, () => []);
    for (const [a, b] of edges) {
        g[a].push(b);
        g[b].push(a);
    }
    const vis: boolean[] = Array(n).fill(false);
    const dfs = (i: number): number => {
        if (vis[i]) {
            return 0;
        }
        vis[i] = true;
        // 使用显式数组栈进行迭代 DFS
        const stk: number[] = [i];
        let cnt = 0;
        while (stk.length) {
            const u = stk.pop()!;
            cnt++;
            for (const j of g[u]) {
                if (!vis[j]) {
                    // 邻居入栈前标记 vis 防止重复访问
                    vis[j] = true;
                    stk.push(j);
                }
            }
        }
        return cnt;
    };
    let [ans, s] = [0, 0];
    for (let i = 0; i < n; ++i) {
        const t = dfs(i);
        // 累加当前连通块与此前已遍历点间的不可达点对
        ans += s * t;
        s += t;
    }
    return ans;
}
