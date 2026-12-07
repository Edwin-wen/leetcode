// ============================================================================
// 3313. 查找树中最后标记的节点 - 方法二：求树的直径 + 显式栈
// 【算法思路】
// 树上任意节点的最远点必为树直径的两个端点 a、b 之一。当树退化为链且 n = 10^5 时，递归 DFS 可能触发栈溢出，因此将三次遍历全部改为显式栈迭代实现。
// 三次显式栈遍历依次求出直径端点 a、各点到 a 的距离 dist2 及另一端点 b、各点到 b 的距离 dist3，最后对每个点 i 比较 dist2[i] 与 dist3[i] 取更远端点。
// 【图示推演】
// 显式栈保存 (当前节点 i, 父节点 fa)，避免重复回走
// 遍历 1 (起点 0) -> 最远点 a; 遍历 2 (起点 a) -> dist2 与最远点 b
// 遍历 3 (起点 b) -> dist3; 对每个 i 取 dist2[i] > dist3[i] ? a : b
// 【复杂度分析】
// 时间复杂度：O(n)，三次线性遍历。
// 空间复杂度：O(n)，用于邻接表、距离数组和显式栈。
// ============================================================================

function lastMarkedNodes(edges: number[][]): number[] {
    const n = edges.length + 1;
    const g: number[][] = Array.from({ length: n }, () => []);
    for (const [u, v] of edges) {
        g[u].push(v);
        g[v].push(u);
    }
    const dfs = (start: number, dist: number[]) => {
        // 用显式栈迭代求单源距离，避免递归栈溢出
        const stk: [number, number][] = [[start, -1]];
        while (stk.length) {
            const [i, fa] = stk.pop()!;
            for (const j of g[i]) {
                if (j !== fa) {
                    dist[j] = dist[i] + 1;
                    stk.push([j, i]);
                }
            }
        }
    };

    const dist1: number[] = Array(n).fill(0);
    // 三次遍历求出直径端点 a、b 及距离数组 dist2、dist3
    dfs(0, dist1);
    const a = dist1.indexOf(Math.max(...dist1));

    const dist2: number[] = Array(n).fill(0);
    dfs(a, dist2);
    const b = dist2.indexOf(Math.max(...dist2));

    const dist3: number[] = Array(n).fill(0);
    dfs(b, dist3);

    const ans: number[] = [];
    for (let i = 0; i < n; ++i) {
        // 比较 dist2[i] 与 dist3[i] 返回更远端点
        ans.push(dist2[i] > dist3[i] ? a : b);
    }
    return ans;
}
