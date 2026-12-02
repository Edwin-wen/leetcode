// ============================================================================
// 1617. 统计子树中城市之间最大距离 - 方法一：二进制枚举 + DFS 求直径
// 【算法思路】
// 由于城市数 n <= 15，可用长度为 n 的二进制掩码 mask 枚举所有非空城市子集（跳过仅含 1 个节点的 2 的幂）。
// 对每个子集，任取其最高位节点 cur 执行第一次 DFS，访问节点时将其从临时掩码 msk 中清除：若结束后 msk == 0 说明子集连通（是一棵合法子树），且此时找到的最远点 nxt 为直径一端；再从 nxt 执行第二次 DFS 即可求得子树直径 mx，将 ans[mx - 1] 加 1。
// 【图示推演】
// 以 n = 4, edges = [[1,2],[2,3],[2,4]]（0-indexed: 0-1, 1-2, 1-3）为例：
// mask = 0111(2)（节点 {0, 1, 2}）：
// 第 1 次 DFS 从 cur=2 出发 -> 访问 2->1->0，msk 清零（连通），最远点 nxt=0
// 第 2 次 DFS 从 nxt=0 出发 -> 最远到达 2，直径 mx = 2 -> ans[1] += 1
// 【复杂度分析】
// 时间复杂度：O(2^n * n)，枚举 2^n 个子集，每个子集最多执行两次 O(n) 的 DFS。
// 空间复杂度：O(n)，存储邻接表、答案数组及递归栈。
// ============================================================================

function countSubgraphsForEachDiameter(n: number, edges: number[][]): number[] {
    const g = Array.from({ length: n }, () => []);
    for (const [u, v] of edges) {
        g[u - 1].push(v - 1);
        g[v - 1].push(u - 1);
    }
    const ans: number[] = new Array(n - 1).fill(0);
    let [mx, msk, nxt] = [0, 0, 0];
    const dfs = (u: number, d: number) => {
        if (mx < d) {
            mx = d;
            nxt = u;
        }
        // 标记节点 u 已访问并从剩余掩码中移除
        msk ^= 1 << u;
        for (const v of g[u]) {
            if ((msk >> v) & 1) {
                dfs(v, d + 1);
            }
        }
    };
    for (let mask = 1; mask < 1 << n; ++mask) {
        // 跳过单节点子集
        if ((mask & (mask - 1)) === 0) {
            continue;
        }
        msk = mask;
        mx = 0;
        const cur = 31 - numberOfLeadingZeros(msk);
        dfs(cur, 0);
        // msk 为 0 说明子集连通，从 nxt 二次 DFS 求直径
        if (msk === 0) {
            msk = mask;
            mx = 0;
            dfs(nxt, 0);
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
