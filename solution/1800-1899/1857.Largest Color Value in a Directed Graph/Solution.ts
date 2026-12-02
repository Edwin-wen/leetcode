// ============================================================================
// 1857. 有向图中最大颜色值 - 方法一：拓扑排序（Kahn 算法）+ 动态规划
//
// 【算法思路】
// 1. 建图并统计每个节点的入度 indeg；将所有入度为 0 的节点入队，并初始化 dp[i][colors[i] - 'a'] = 1。
// 2. 定义 dp[i][k] 表示以节点 i 为终点的所有有向路径中，颜色 k 出现的最大次数。拓扑排序每次出队节点 i，遍历其出边 i -> j：
//    - 状态转移：dp[j][k] = max(dp[j][k], dp[i][k] + (colors[j] == k))，同时更新全局最大值 ans；
//    - 将 indeg[j] 减 1，若归零则将 j 入队。
// 3. 记录出队节点总数 cnt；若 cnt < n 说明图中存在环，返回 -1，否则返回 ans。
//
// 【图示推演】
// 以 colors = 「abaca」, edges = [[0,1],[0,2],[2,3],[3,4]] 为例：
//   入度为 0 的起点：0('a') -> dp[0]['a']=1
//   0->1('b'): dp[1]['a']=1, dp[1]['b']=1
//   0->2('a'): dp[2]['a']=2 -> 2->3('c'): dp[3]['a']=2, dp[3]['c']=1 -> 3->4('a'): dp[4]['a']=3
//   cnt == 5 == n（无环），返回最大颜色值 3
//
// 【复杂度分析】
// - 时间复杂度：O((n + m) * |Σ|)，其中 |Σ| = 26 为颜色种数，每条边进行 26 次状态转移。
// - 空间复杂度：O(m + n * |Σ|)，邻接表与二维 DP 数组。
// ============================================================================

function largestPathValue(colors: string, edges: number[][]): number {
    const n = colors.length;
    const indeg = Array(n).fill(0);
    const g: Map<number, number[]> = new Map();
    for (const [a, b] of edges) {
        if (!g.has(a)) g.set(a, []);
        // 建图并统计入度
        g.get(a)!.push(b);
        indeg[b]++;
    }
    const q: number[] = [];
    const dp: number[][] = Array.from({ length: n }, () => Array(26).fill(0));
    for (let i = 0; i < n; i++) {
        // 入度为 0 的节点入队并初始化 dp
        if (indeg[i] === 0) {
            q.push(i);
            const c = colors.charCodeAt(i) - 97;
            dp[i][c]++;
        }
    }
    let cnt = 0;
    let ans = 1;
    while (q.length) {
        const i = q.pop()!;
        cnt++;
        if (g.has(i)) {
            for (const j of g.get(i)!) {
                indeg[j]--;
                if (indeg[j] === 0) q.push(j);
                const c = colors.charCodeAt(j) - 97;
                for (let k = 0; k < 26; k++) {
                    // 沿有向边更新 26 种颜色的最大出现次数
                    dp[j][k] = Math.max(dp[j][k], dp[i][k] + (c === k ? 1 : 0));
                    ans = Math.max(ans, dp[j][k]);
                }
            }
        }
    }
    // 若 cnt < n 说明存在环，返回 -1
    return cnt < n ? -1 : ans;
}
