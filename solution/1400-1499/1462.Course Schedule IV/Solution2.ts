// ============================================================================
// 1462. 课程表 IV - 方法二：拓扑排序
// 【算法思路】
// 课程依赖构成有向无环图（DAG），按拓扑序从入度为 0 的课程出发依次向后继节点传递先修关系。
// 处理边 i -> j 时，不仅标记 f[i][j] = true，还将 i 的所有先修课程 h（满足 f[h][i] = true）合并为 j 的先修课程。
// 【图示推演】
// 先修关系: 0 -> 1 -> 2, 初始入度 indeg = [0, 1, 1]
// 出队 0: 置 f[0][1]=true, indeg[1] 变为 0 入队
// 出队 1: 置 f[1][2]=true, 继承 1 的祖先 0 得 f[0][2]=true, indeg[2] 变为 0
// 查询 [0, 2] -> 查表返回 true
// 【复杂度分析】
// 时间复杂度：O(n * (n + m) + q)，最坏 O(n^3)，空间复杂度：O(n^2)，其中 m 为先修关系数。
// ============================================================================

function checkIfPrerequisite(n: number, prerequisites: number[][], queries: number[][]): boolean[] {
    const f = Array.from({ length: n }, () => Array(n).fill(false));
    const g: number[][] = Array.from({ length: n }, () => []);
    const indeg: number[] = Array(n).fill(0);
    for (const [a, b] of prerequisites) {
        g[a].push(b);
        // 构建有向图并统计入度
        ++indeg[b];
    }
    const q: number[] = [];
    for (let i = 0; i < n; ++i) {
        if (indeg[i] === 0) {
            q.push(i);
        }
    }
    while (q.length) {
        const i = q.shift()!;
        for (const j of g[i]) {
            f[i][j] = true;
            for (let h = 0; h < n; ++h) {
                // 将节点 i 的先修集合合并到后继节点 j
                f[h][j] ||= f[h][i];
            }
            if (--indeg[j] === 0) {
                // 入度归零时加入队列继续拓扑排序
                q.push(j);
            }
        }
    }
    return queries.map(([a, b]) => f[a][b]);
}
