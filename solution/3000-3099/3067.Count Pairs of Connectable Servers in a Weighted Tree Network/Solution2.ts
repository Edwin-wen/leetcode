// ============================================================================
// 3067. 在带权树网络中统计可连接服务器对数目 - 方法二：枚举 + 显式栈
//
// 【算法思路】
// 与方法一思想相同，固定中转点 a 后分别统计各相邻分支内到 a 的距离能被 signalSpeed 整除的节点数 t，
// 并利用前缀累计 s 按 ans[a] += s * t 计算跨分支配对数。
// 为避免树退化为链时递归过深导致栈溢出（如 Python 递归深度限制），
// 改用显式栈模拟 DFS：栈中存放三元组 (当前节点, 父节点, 到 a 的累计距离)，迭代统计合法节点数。
//
// 【图示推演】
// 从邻居 b 出发，初始栈 stk = [(b, a, w)]：
//   弹出 (u, parent, ws)：若 ws % signalSpeed == 0 则 cnt += 1
//   将 u 除 parent 外的所有邻居 (v, u, ws + w_uv) 压栈
// 栈空后返回 cnt，与此前分支累计 s 相乘加入 ans[a]。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为节点数，枚举 n 个中转点，每次迭代遍历整棵树 O(n)。
// 空间复杂度：O(n)，邻接表与显式栈所需空间。
// ============================================================================

function countPairsOfConnectableServers(edges: number[][], signalSpeed: number): number[] {
    const n = edges.length + 1;
    const g: [number, number][][] = Array.from({ length: n }, () => []);
    for (const [a, b, w] of edges) {
        g[a].push([b, w]);
        g[b].push([a, w]);
    }
    const count = (start: number, fa: number, dist: number): number => {
        let cnt = 0;
        // 用显式栈保存 (当前节点, 父节点, 累计距离) 替代递归
        const stk: number[][] = [[start, fa, dist]];
        while (stk.length) {
            const [a, parent, ws] = stk.pop()!;
            // 累计距离能被 signalSpeed 整除时计数加一
            if (ws % signalSpeed === 0) {
                cnt++;
            }
            for (const [b, w] of g[a]) {
                if (b !== parent) {
                    stk.push([b, a, ws + w]);
                }
            }
        }
        return cnt;
    };
    const ans: number[] = Array(n).fill(0);
    for (let a = 0; a < n; ++a) {
        let s = 0;
        for (const [b, w] of g[a]) {
            const t = count(b, a, w);
            // 当前分支的 t 个合法节点与此前分支累计的 s 个节点两两配对
            ans[a] += s * t;
            s += t;
        }
    }
    return ans;
}
