// ============================================================================
// 2581. 统计可能的树根数目 - 方法一：树形 DP（换根）
//
// 【算法思路】
// 若对每个节点分别作为根做一次 DFS 统计猜中次数，时间复杂度为 O(n^2) 会超时。
// 使用换根 DP：首先用哈希表 gs 统计每条有向猜测 (u, v) 的出现次数，再以 0 为根执行第一次 DFS（dfs1），
// 累加所有由父指向子的边 (i, j) 在 gs 中的次数，得到以 0 为根时的猜中总数 cnt。
// 随后执行第二次 DFS（dfs2）进行换根：当树根从父节点 i 移动到子节点 j 时，全树只有边 (i, j) 反转方向：
//   - 原父子边 (i, j) 失效：cnt -= gs[(i, j)]；
//   - 新父子边 (j, i) 生效：cnt += gs[(j, i)]。
// 访问每个节点时若当前 cnt >= k 则答案加 1，回溯时恢复 cnt。
//
// 【图示推演】
// 以 edges=[[0,1],[1,2],[1,3],[4,2]], guesses=[[1,3],[0,1],[1,0],[2,4]], k=3 为例：
//   dfs1 以 0 为根：猜中 (0,1), (1,3), (2,4) -> cnt = 3 >= 3 (节点 0 合法)
//   换根 0->1：失去 (0,1) 得 -1，获得 (1,0) 得 +1 -> cnt = 3 >= 3 (节点 1 合法)
//   换根 1->2：边 (1,2),(2,1) 均不在 guesses -> cnt = 3 >= 3 (节点 2 合法)
//   换根 1->3：失去 (1,3) -> cnt = 2 < 3；换根 2->4：失去 (2,4) -> cnt = 2 < 3 -> 返回 3。
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为节点数，m 为猜测数，两次 DFS 遍历整棵树各 O(n)。
// 空间复杂度：O(n + m)，邻接表、猜测哈希表及递归栈占用 O(n + m) 空间。
// ============================================================================

function rootCount(edges: number[][], guesses: number[][], k: number): number {
    const n = edges.length + 1;
    const g: number[][] = Array.from({ length: n }, () => []);
    const gs: Map<number, number> = new Map();
    const f = (i: number, j: number) => i * n + j;
    for (const [a, b] of edges) {
        g[a].push(b);
        g[b].push(a);
    }
    for (const [a, b] of guesses) {
        const x = f(a, b);
        gs.set(x, gs.has(x) ? gs.get(x)! + 1 : 1);
    }
    let ans = 0;
    let cnt = 0;
    const dfs1 = (i: number, fa: number): void => {
        for (const j of g[i]) {
            if (j !== fa) {
                // 第一遍 DFS 计算以 0 为根时命中的猜测数 cnt
                cnt += gs.get(f(i, j)) || 0;
                dfs1(j, i);
            }
        }
    };
    const dfs2 = (i: number, fa: number): void => {
        // 当前节点作为根时猜中数不少于 k 则计入答案
        ans += cnt >= k ? 1 : 0;
        for (const j of g[i]) {
            if (j !== fa) {
                const a = gs.get(f(i, j)) || 0;
                const b = gs.get(f(j, i)) || 0;
                // 换根至子节点 j 时调整 (i, j) 与 (j, i) 的贡献并回溯恢复
                cnt -= a;
                cnt += b;
                dfs2(j, i);
                cnt -= b;
                cnt += a;
            }
        }
    };
    dfs1(0, -1);
    dfs2(0, -1);
    return ans;
}
