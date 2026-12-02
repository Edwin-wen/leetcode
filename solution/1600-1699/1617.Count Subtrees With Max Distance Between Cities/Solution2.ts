// ============================================================================
// 1617. 统计子树中城市之间最大距离 - 方法二：二进制枚举 + BFS 求直径
// 【算法思路】
// 与方法一相同，利用二进制掩码 mask 枚举所有至少包含 2 个节点的城市子集。
// 将求连通性与树直径的两次搜索改为队列实现的按层 BFS：首次 BFS 清除访问过的节点位并记录最后出队的最远节点 nxt；若 msk 归零说明子集连通，再从 nxt 做第二次 BFS，扩展层数即为子树直径 mx，将 ans[mx - 1] 加 1。
// 【图示推演】
// 以 mask = 1111(2)（节点 {0, 1, 2, 3}，中心为 1）为例：
// 第 1 次 BFS 从 cur=3 出发：层 0={3} -> 层 1={1} -> 层 2={0, 2}，msk=0（连通），nxt=2
// 第 2 次 BFS 从 nxt=2 出发：层 0={2} -> 层 1={1} -> 层 2={0, 3}，层数 mx = 2
// 更新 ans[2 - 1] += 1
// 【复杂度分析】
// 时间复杂度：O(2^n * n)，枚举 2^n 个子集，每个子集最多执行两次 O(n) 的 BFS。
// 空间复杂度：O(n)，存储邻接表与 BFS 队列。
// ============================================================================

function countSubgraphsForEachDiameter(n: number, edges: number[][]): number[] {
    const g = Array.from({ length: n }, () => []);
    for (const [u, v] of edges) {
        g[u - 1].push(v - 1);
        g[v - 1].push(u - 1);
    }
    const ans: number[] = new Array(n - 1).fill(0);
    let [msk, nxt] = [0, 0];
    const bfs = (u: number) => {
        let d = -1;
        const q = [u];
        msk ^= 1 << u;
        while (q.length) {
            ++d;
            for (let k = q.length; k; --k) {
                u = q.shift()!;
                nxt = u;
                for (const v of g[u]) {
                    if ((msk >> v) & 1) {
                        // 清除已访问邻接点 v 的掩码位并入队
                        msk ^= 1 << v;
                        q.push(v);
                    }
                }
            }
        }
        return d;
    };
    for (let mask = 1; mask < 1 << n; ++mask) {
        // 跳过单节点子集
        if ((mask & (mask - 1)) === 0) {
            continue;
        }
        msk = mask;
        const cur = 31 - numberOfLeadingZeros(msk);
        bfs(cur);
        // msk 为 0 时子集连通，从 nxt 二次 BFS 求直径
        if (msk === 0) {
            msk = mask;
            const mx = bfs(nxt);
            ++ans[mx - 1];
        }
    }
    return ans;
}

function numberOfLeadingZeros(i: number): number {
    if (i == 0) return 32;
    let n = 1;
    if (i >>> 16 == 0) {
        n += 16;
        i <<= 16;
    }
    if (i >>> 24 == 0) {
        n += 8;
        i <<= 8;
    }
    if (i >>> 28 == 0) {
        n += 4;
        i <<= 4;
    }
    if (i >>> 30 == 0) {
        n += 2;
        i <<= 2;
    }
    n -= i >>> 31;
    return n;
}
