// ============================================================================
// 2360. 图中的最长环 - 方法一：遍历出发点
//
// 【算法思路】
// 由于每个节点至多有一条出边（内向基环树森林），从任意未访问节点出发沿唯一出边前进，最终要么走到出度为 0 的终点 (-1)，要么走到一个已访问节点 j。
// 用数组 cycle 记录本次遍历经过的节点序列：若终点 j 出现在本次 cycle 的下标 k 处，则说明发现了新环，环长为 cycle.size() - k；若 j 是之前轮次访问过的节点，则不会在 cycle 中找到，直接跳过。
//
// 【图示推演】
// 示例：edges = [3, 3, 4, 2, 3]
// 1. 从 i=0 出发：0 -> 3 -> 2 -> 4 -> (回到 3)
//    cycle = [0, 3, 2, 4]，停在已访问点 j = 3
// 2. 在 cycle 中找到 j=3 位于下标 k=1 -> 环长 = 4 - 1 = 3
// 3. 从 i=1 出发：1 -> (停在已访问点 3)，cycle=[1] 不含 3 -> 无新环，返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被访问一次并在其所属 cycle 中扫描一次。
// 空间复杂度：O(n)，用于 vis 标记数组和路径列表 cycle。
// ============================================================================

function longestCycle(edges: number[]): number {
    const n = edges.length;
    const vis: boolean[] = Array(n).fill(false);
    let ans = -1;
    for (let i = 0; i < n; ++i) {
        if (vis[i]) {
            continue;
        }
        let j = i;
        const cycle: number[] = [];
        // 沿唯一出边推进，记录本轮经过的节点序列
        for (; j !== -1 && !vis[j]; j = edges[j]) {
            vis[j] = true;
            cycle.push(j);
        }
        if (j === -1) {
            continue;
        }
        for (let k = 0; k < cycle.length; ++k) {
            // 若终止节点 j 出现在本轮路径中，则发现新环
            if (cycle[k] === j) {
                // 用环长 cycle.length - k 更新答案
                ans = Math.max(ans, cycle.length - k);
                break;
            }
        }
    }
    return ans;
}
