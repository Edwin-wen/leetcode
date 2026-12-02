// ============================================================================
// 2359. 找到离给定两个节点最近的节点 - 方法一：BFS + 枚举公共点
//
// 【算法思路】
// 有向图中每个节点至多一条出边（边权均为 1），分别从 node1 和 node2 出发做一次 BFS，求出到达图中每个节点的最短距离数组 d1 和 d2（不可达记为无穷大）。
// 随后按编号从小到大枚举每个节点 i，计算 max(d1[i], d2[i])，仅在严格小于当前最优距离 d 时更新答案，从而自然保证并列时返回最小节点编号。
//
// 【图示推演】
// 示例：edges = [2, 2, 3, -1], node1 = 0, node2 = 1
// 1. 从 0 出发 BFS：d1 = [0, inf, 1, 2]
// 2. 从 1 出发 BFS：d2 = [inf, 0, 1, 2]
// 3. 枚举 i=0..3 的 max(d1[i], d2[i])：[inf, inf, 1, 2] -> 最小值在 i=2 处取得
//
// 【复杂度分析】
// 时间复杂度：O(n)，建图、两次 BFS 与一次线性扫描均为 O(n)。
// 空间复杂度：O(n)，用于存储邻接表、队列和两个距离数组。
// ============================================================================

function closestMeetingNode(edges: number[], node1: number, node2: number): number {
    const n = edges.length;
    const g = Array.from({ length: n }, () => []);
    for (let i = 0; i < n; ++i) {
        if (edges[i] != -1) {
            g[i].push(edges[i]);
        }
    }
    const inf = 1 << 30;
    // BFS 求起点到所有节点的最短路径长度
    const f = (i: number) => {
        const dist = new Array(n).fill(inf);
        dist[i] = 0;
        const q: number[] = [i];
        while (q.length) {
            i = q.shift();
            for (const j of g[i]) {
                // 仅对未访问节点更新距离，防止环路死循环
                if (dist[j] == inf) {
                    dist[j] = dist[i] + 1;
                    q.push(j);
                }
            }
        }
        return dist;
    };
    const d1 = f(node1);
    const d2 = f(node2);
    let ans = -1;
    let d = inf;
    for (let i = 0; i < n; ++i) {
        const t = Math.max(d1[i], d2[i]);
        // 按节点编号升序寻找 max(d1[i], d2[i]) 的最小值
        if (t < d) {
            d = t;
            ans = i;
        }
    }
    return ans;
}
