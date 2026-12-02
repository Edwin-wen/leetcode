// ============================================================================
// 1485. 克隆含随机指针的二叉树 - 方法一：哈希表 + DFS
//
// 【算法思路】
// 1. 由于 random 指针可能指向任意节点甚至形成环，若直接递归会导致重复创建或死循环。
// 2. 使用哈希表 seen 维护「原节点 -> 拷贝节点」的映射关系。
// 3. 深度优先遍历 dfs(root)：若 root 为空则返回空；若 root 已在 seen 中则直接返回对应拷贝节点；否则先新建 NodeCopy 并立即写入 seen（破环的关键），再依次递归拷贝 left、right 与 random 指针。
//
// 【图示推演】
// 示例：1 -> right: 4 -> left: 7，且 4.random = 7, 7.random = 1
//   dfs(1): 新建 1', seen[1]=1' -> 递归 right=4
//   dfs(4): 新建 4', seen[4]=4' -> 递归 left=7
//   dfs(7): 新建 7', seen[7]=7' -> 递归 random=1 (命中 seen[1]=1')
//   回溯 4: 递归 random=7 (命中 seen[7]=7') -> 完成整棵树深拷贝
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅被创建和展开一次。
// - 空间复杂度：O(n)，哈希表与递归调用栈空间均为 O(n)。
// ============================================================================

/**
 * Definition for Node.
 * class Node {
 *     val: number
 *     left: Node | null
 *     right: Node | null
 *     random: Node | null
 *     constructor(val?: number, left?: Node | null, right?: Node | null, random?: Node | null) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.left = (left===undefined ? null : left)
 *         this.right = (right===undefined ? null : right)
 *         this.random = (random===undefined ? null : random)
 *     }
 * }
 */

function copyRandomBinaryTree(root: Node | null): NodeCopy | null {
    const seen = new Map<Node, NodeCopy>();
    const dfs = (root: Node | null): NodeCopy | null => {
        if (root === null) {
            return null;
        }
        // 若该节点已克隆则直接复用映射结果
        if (seen.has(root)) {
            return seen.get(root)!;
        }
        const copy = new NodeCopy(root.val);
        // 先写入 Map 再递归，避免 random 成环死循环
        seen.set(root, copy);
        copy.left = dfs(root.left);
        copy.right = dfs(root.right);
        // 递归拷贝 random 指针
        copy.random = dfs(root.random);
        return copy;
    };
    return dfs(root);
}
