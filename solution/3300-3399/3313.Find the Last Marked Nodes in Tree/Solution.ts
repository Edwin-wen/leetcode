// ============================================================================
// 3313. 查找树中最后标记的节点 - 方法一：求树的直径 + DFS
// 【算法思路】
// 从节点 i 出发每秒向相邻节点扩散，最后被标记的节点即为树中距离 i 最远的节点。根据树的直径性质，树上任意节点的最远节点必然是树的某条直径的两个端点 a 或 b 之一。
// 因此做三次 DFS：第一次从 0 出发找到最远点 a（直径一端）；第二次从 a 出发求所有点到 a 的距离 dist2 并找到最远点 b（直径另一端）；第三次从 b 出发求所有点到 b 的距离 dist3。对每个节点 i，比较 dist2[i] 与 dist3[i]，取距离更远对应的端点即可。
// 【图示推演】
// edges = [[0,1],[0,2],[2,3],[2,4]]
// DFS1(0) -> 最远点 a = 3
// DFS2(3) -> dist2 = [2, 3, 1, 0, 2], 最远点 b = 1
// DFS3(1) -> dist3 = [1, 0, 2, 3, 3]
// 比较 dist2[i] > dist3[i]: i=0(2>1->3), i=1(3>0->3), i=2(1<2->1), i=3(0<3->1), i=4(2<3->1) => [3,3,1,1,1]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为树节点数，三次 DFS 均为线性。
// 空间复杂度：O(n)，用于存储邻接表、距离数组与递归栈。
// ============================================================================

function lastMarkedNodes(edges: number[][]): number[] {
    const n = edges.length + 1;
    const g: number[][] = Array.from({ length: n }, () => []);
    for (const [u, v] of edges) {
        g[u].push(v);
        g[v].push(u);
    }
    const dfs = (i: number, fa: number, dist: number[]) => {
        for (const j of g[i]) {
            if (j !== fa) {
                dist[j] = dist[i] + 1;
                dfs(j, i, dist);
            }
        }
    };

    const dist1: number[] = Array(n).fill(0);
    // 第一次 DFS 找到直径端点 a
    dfs(0, -1, dist1);
    const a = dist1.indexOf(Math.max(...dist1));

    const dist2: number[] = Array(n).fill(0);
    // 第二次 DFS 求 dist2 并找到直径另一端 b
    dfs(a, -1, dist2);
    const b = dist2.indexOf(Math.max(...dist2));

    const dist3: number[] = Array(n).fill(0);
    dfs(b, -1, dist3);

    const ans: number[] = [];
    for (let i = 0; i < n; ++i) {
        // 比较到 a 和 b 的距离，记录更远端点
        ans.push(dist2[i] > dist3[i] ? a : b);
    }
    return ans;
}
