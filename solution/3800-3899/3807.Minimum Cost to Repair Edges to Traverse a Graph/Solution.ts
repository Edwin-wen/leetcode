// ============================================================================
// 3807. 修复边以遍历图的最小成本 - 方法一：二分查找 + BFS
// 【算法思路】
// 预算 money 越大，可修复的边越多，从 0 到 n - 1 的最短边数越容易不超过 k，可行性具备单调性。
// 最小可行成本必然等于某条边的修复权值，因此先将 edges 按边权升序排序，再对边下标进行二分查找。
// 对每个二分中点 mid，用前 mid + 1 条边建图并执行按层 BFS，判断 0 到 n - 1 的最少边数是否不超过 k。
// 【图示推演】
// 示例：n = 3, edges = [[0,1,10],[1,2,10],[0,2,100]], k = 1
// 按权值排序：edges[0]=(0,1,10), edges[1]=(1,2,10), edges[2]=(0,2,100)
// 二分过程 [l=0, r=2]：
//   mid=1 (cost=10): 仅含边 0-1-2，0->2 最短路 2 > k=1 -> 不可行，l = 2
//   结束 l=r=2，验证 check(2) (cost=100): 含边 0-2，0->2 最短路 1 <= 1 -> 可行
// 返回 edges[2][2] = 100
// 【复杂度分析】
// 时间复杂度：O((m + n) log m)，空间复杂度：O(m + n)，其中 n 为节点数，m 为边数。
// ============================================================================

function minCost(n: number, edges: number[][], k: number): number {
    // 按修复成本升序排列所有边
    edges.sort((a, b) => a[2] - b[2]);

    const check = (idx: number): boolean => {
        const g: number[][] = Array.from({ length: n }, () => []);
        // 仅用前 idx + 1 条边构建当前候选子图
        for (let i = 0; i <= idx; i++) {
            const [u, v] = edges[i];
            g[u].push(v);
            g[v].push(u);
        }

        let q: number[] = [0];
        const vis: boolean[] = Array(n).fill(false);
        vis[0] = true;

        let dist = 0;
        while (q.length > 0) {
            const nq: number[] = [];
            for (const u of q) {
                if (u === n - 1) {
                    // BFS 按层推进，首次到达 n - 1 时校验距离是否不超过 k
                    return dist <= k;
                }
                for (const v of g[u]) {
                    if (!vis[v]) {
                        vis[v] = true;
                        nq.push(v);
                    }
                }
            }
            q = nq;
            dist++;
        }
        return false;
    };

    let [l, r] = [0, edges.length - 1];
    while (l < r) {
        // 二分收缩最小可行的边下标区间
        const mid = (l + r) >> 1;
        if (check(mid)) {
            r = mid;
        } else {
            l = mid + 1;
        }
    }
    // 验证最终左端点是否可行并返回最小成本或 -1
    return check(l) ? edges[l][2] : -1;
}
