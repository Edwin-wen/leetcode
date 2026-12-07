// ============================================================================
// 3965. 任务完成时间 I - 方法一：DFS
//
// 【算法思路】
// 任务依赖构成以 0 为根的有向树，非叶任务的完成时间依赖于其所有子任务的最早与最晚完成时间，适合自底向上后序 DFS。
// 叶子节点直接返回 baseTime[i]；非叶节点遍历子节点求出 earliest 与 latest，自身耗时 ownDuration = (latest - earliest) + baseTime[i]，总完成时间为 latest + ownDuration。
//
// 【图示推演】
// 示例：n = 3, edges = [[0,1],[1,2]], baseTime = [9,5,3]
// 树结构：0(9) -> 1(5) -> 2(3)
// 自底向上计算：
//   dfs(2) = 3 (叶子)
//   dfs(1)：earliest=3, latest=3, own=(3-3)+5=5 -> 3+5 = 8
//   dfs(0)：earliest=8, latest=8, own=(8-8)+9=9 -> 8+9 = 17
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点与每条边恰好访问一次。
// - 空间复杂度：O(n)，邻接表与递归栈空间均为 O(n)。
// ============================================================================

function finishTime(n: number, edges: number[][], baseTime: number[]): number {
    const g: number[][] = Array.from({ length: n }, () => []);

    for (const [u, v] of edges) {
        g[u].push(v);
    }

    const dfs = (i: number): number => {
        // 叶子任务直接返回 baseTime[i]
        if (g[i].length === 0) {
            return baseTime[i];
        }

        let earliest = Number.MAX_SAFE_INTEGER;
        let latest = -Number.MAX_SAFE_INTEGER;

        // 遍历子节点，统计最早与最晚完成时间
        for (const j of g[i]) {
            const a = dfs(j);
            earliest = Math.min(earliest, a);
            latest = Math.max(latest, a);
        }

        // 按公式计算自身耗时及最终完成时间
        const ownDuration = latest - earliest + baseTime[i];
        return latest + ownDuration;
    };

    return dfs(0);
}
