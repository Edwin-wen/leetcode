// ============================================================================
// 3812. 翻转树上最少边 - 方法一：DFS
// 【算法思路】
// 树结构无环，每个叶节点若与目标颜色不同，唯一能改变它颜色的操作就是翻转其连向父节点的边。
// 自底向上递归 DFS：dfs(a, fa) 返回子树 a 处理完毕后，节点 a 是否仍需通过翻转父边来满足目标颜色。
// 若某子节点 b 返回 true，则必须翻转边 (a, b) 并记录其下标，同时将当前节点 a 的翻转需求 rev 取反；若根节点 0 最终仍返回 true 则无解，否则将答案升序返回。
// 【图示推演】
// 示例：n = 3, edges = [[0,1],[1,2]], start = 「010」, target = 「100」
//   树结构：0 -(e0)- 1 -(e1)- 2，初始需求 rev: [1, 1, 0]
//   dfs(2, 1): 叶子 rev[2]=0 -> 返回 false
//   dfs(1, 0): 子节点 2 返回 false，自身 rev[1]=1 -> 返回 true
//   dfs(0, -1): 子节点 1 返回 true -> 选边 e0，rev[0] 由 1 取反为 0 -> 返回 false
// 根节点需求已消化，返回升序边集 [0]
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为树中节点数（排序耗时 O(n log n)）。
// ============================================================================

function minimumFlips(n: number, edges: number[][], start: string, target: string): number[] {
    const g: number[][][] = Array.from({ length: n }, () => []);
    for (let i = 0; i < n - 1; i++) {
        const [a, b] = edges[i];
        g[a].push([b, i]);
        g[b].push([a, i]);
    }
    const ans: number[] = [];
    const dfs = (a: number, fa: number): boolean => {
        // 初始化当前节点 a 是否存在颜色差异
        let rev = start[a] !== target[a];
        for (const [b, i] of g[a]) {
            // 若子节点 b 仍需翻转父边，则加入边下标 i 并取反 rev
            if (b !== fa && dfs(b, a)) {
                ans.push(i);
                rev = !rev;
            }
        }
        return rev;
    };
    // 根节点若仍有未消化的翻转需求则无解
    if (dfs(0, -1)) {
        return [-1];
    }
    ans.sort((x, y) => x - y);
    return ans;
}
