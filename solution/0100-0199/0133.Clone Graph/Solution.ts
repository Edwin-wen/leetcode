// ============================================================================
// 133. 克隆图 - 方法一：哈希表 + DFS
//
// 【算法思路】
// 深拷贝连通无向图时不仅要复制节点值，还要重建邻居引用，且无向图天然存在环，直接递归会产生死循环。
// 使用哈希表 g 建立「原节点指针/引用 -> 克隆节点」的映射，起到记忆化与防环访问标记的双重作用。
// 在 dfs(node) 中：若 node 为空直接返回空；若 node 已在 g 中说明早已创建过副本，直接返回 g[node] 截断环路；否则新建节点 cloned 并立刻写入 g[node] = cloned，再遍历原节点邻居递归克隆并填入 cloned.neighbors。
//
// 【图示推演】
// 示例：1 -- 2（互为邻居构成 2 元环）
// dfs(1): 建 1' -> 先登记 g[1]=1' -> 递归邻居 dfs(2)
//   dfs(2): 建 2' -> 先登记 g[2]=2' -> 递归邻居 dfs(1)
//     dfs(1): 命中 g[1] 直接返回 1' -> 2'.neighbors=[1'] -> 返回 2'
//   1'.neighbors=[2'] -> 返回 1'（深拷贝完成且无环死循环）
//
// 【复杂度分析】
// - 时间复杂度：O(V + E)，每个节点与每条边各自只会被访问和克隆一次。
// - 空间复杂度：O(V)，哈希表 g 存储所有 V 个节点的映射，递归栈深度最坏 O(V)。
// ============================================================================

/**
 * Definition for _Node.
 * class _Node {
 *     val: number
 *     neighbors: _Node[]
 *
 *     constructor(val?: number, neighbors?: _Node[]) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.neighbors = (neighbors===undefined ? [] : neighbors)
 *     }
 * }
 *
 */

function cloneGraph(node: _Node | null): _Node | null {
    // 哈希表 g 保存原节点到深拷贝节点的映射
    const g: Map<_Node, _Node> = new Map();
    const dfs = (node: _Node | null): _Node | null => {
        if (!node) {
            return null;
        }
        // 若节点已存在映射中，直接返回副本截断回边
        if (g.has(node)) {
            return g.get(node);
        }
        const cloned = new _Node(node.val);
        // 在递归处理邻居前先缓存映射，防止双向边引发无限递归
        g.set(node, cloned);
        for (const nxt of node.neighbors) {
            cloned.neighbors.push(dfs(nxt));
        }
        return cloned;
    };
    return dfs(node);
}
