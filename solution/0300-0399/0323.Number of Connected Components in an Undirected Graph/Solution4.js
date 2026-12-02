// ============================================================================
// 323. 无向图中连通分量的数目 - 方法四：显式栈（迭代 DFS）
//
// 【算法思路】
// 当无向图存在长链时，递归 DFS 可能触发栈溢出或超过语言递归深度限制。
// 因此改用显式栈模拟深度优先遍历：遇到未访问节点 i 时将连通分量数加 1，先将 i 标记为已访问再压入栈；每次弹出栈顶 u，遍历其邻居 v，将未访问的 v 立即标记并压栈，避免节点重复入栈。
//
// 【图示推演】
// 以 n = 5, edges = [[0,1], [1,2], [3,4]] 为例：
//   i=0 未访问: ans=1, vis[0]=true, stk=[0]
//     弹出 0 -> 标记并压入 1 (stk=[1]) -> 弹出 1 -> 标记并压入 2 (stk=[2]) -> 弹出 2
//   i=3 未访问: ans=2, vis[3]=true, stk=[3]
//     弹出 3 -> 标记并压入 4 (stk=[4]) -> 弹出 4 -> 最终返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，每条无向边和每个节点均只处理常数次。
// 空间复杂度：O(n + m)，用于存储邻接表、访问数组与显式栈。
// ============================================================================

/**
 * @param {number} n
 * @param {number[][]} edges
 * @return {number}
 */
var countComponents = function (n, edges) {
    const g = Array.from({ length: n }, () => []);
    // 遍历边集构建无向图邻接表
    for (const [a, b] of edges) {
        g[a].push(b);
        g[b].push(a);
    }
    const vis = Array(n).fill(false);
    let ans = 0;
    for (let i = 0; i < n; ++i) {
        // 已访问过的节点跳过，属于之前发现的连通块
        if (vis[i]) {
            continue;
        }
        ++ans;
        // 以显式数组栈代替递归深度搜索，入栈即标记
        const stk = [i];
        vis[i] = true;
        while (stk.length) {
            const u = stk.pop();
            for (const v of g[u]) {
                // 未访问邻居入栈前先标记已访问，防止重复入栈
                if (!vis[v]) {
                    vis[v] = true;
                    stk.push(v);
                }
            }
        }
    }
    return ans;
};
