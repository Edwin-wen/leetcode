// ============================================================================
// 3249. 统计好节点的数目 - 方法一：DFS
// 【算法思路】
// 根据 edges 构建无向树邻接表 g，从根节点 0 开始执行深度优先搜索 dfs(a, fa)，返回以 a 为根的子树节点总数。
// 遍历节点 a 的所有子节点 b，累加子树大小 cnt 并用 pre 记录首个子树的节点数；若所有子节点返回的子树大小均相等（叶子节点天然满足），则将 a 计入好节点总数。
// 【图示推演】
// 示例: 0 - 1 (子树 3, 4), 0 - 2 (子树 5, 6)
// 叶子 3,4,5,6 返回 size=1 -> 均为好节点 (+4)
// 节点 1: 子树大小 [1, 1] 相等 -> 好节点 (+1), 返回 size=3
// 节点 2: 子树大小 [1, 1] 相等 -> 好节点 (+1), 返回 size=3
// 节点 0: 子树大小 [3, 3] 相等 -> 好节点 (+1), 总计 7
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为树的节点数。
// ============================================================================

function countGoodNodes(edges: number[][]): number {
    const n = edges.length + 1;
    const g: number[][] = Array.from({ length: n }, () => []);
    for (const [a, b] of edges) {
        g[a].push(b);
        g[b].push(a);
    }
    let ans = 0;
    const dfs = (a: number, fa: number): number => {
        let [pre, cnt, ok] = [-1, 1, 1];
        for (const b of g[a]) {
            if (b !== fa) {
                // 递归求子节点 b 的子树大小并累加到当前子树总大小
                const cur = dfs(b, a);
                cnt += cur;
                if (pre < 0) {
                    pre = cur;
                // 若存在两个子节点子树大小不等，标记 ok 为 0
                } else if (pre !== cur) {
                    ok = 0;
                }
            }
        }
        // 累加当前节点是否为好节点
        ans += ok;
        return cnt;
    };
    dfs(0, -1);
    return ans;
}
