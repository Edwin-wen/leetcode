// ============================================================================
// 1660. 纠正二叉树 - 方法一：DFS
//
// 【算法思路】
// 无效节点的右指针错误地指向了同层右侧的某个节点。若采用「先右子树、后左子树」的顺序进行 DFS，
// 被错误指向的右侧节点一定会在无效节点之前被访问并加入集合 vis。
// 因此当遍历到节点 root 时，若发现 root.right 已在 vis 中，即可确认 root 为无效节点，直接返回 null 将其整棵子树移除。
//
// 【图示推演】
// 示例：root = [1, 2, 3]，错误边 2.right -> 3
//   先右后左 DFS：访问 1 -> 访问 3（vis={1, 3}）
//   再访问 2：检查 2.right == 3 已在 vis 中 -> 返回 null
//   最终 1.left 置为 null，返回纠正后的树 [1, null, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点最多访问一次。
// 空间复杂度：O(n)，哈希集合 vis 与递归栈空间。
// ============================================================================

/**
 * Definition for a binary tree node.
 * function TreeNode(val, left, right) {
 *     this.val = (val===undefined ? 0 : val)
 *     this.left = (left===undefined ? null : left)
 *     this.right = (right===undefined ? null : right)
 * }
 */
/**
 * @param {TreeNode} root
 * @param {number} from
 * @param {number} to
 * @return {TreeNode}
 */
var correctBinaryTree = function (root) {
    const dfs = root => {
        // 若右子节点已被访问，说明当前节点无效，返回 null 剪枝
        if (!root || vis.has(root.right)) {
            return null;
        }
        // 记录当前节点已访问
        vis.add(root);
        // 先递归右子树再递归左子树，确保右侧节点先入 vis
        root.right = dfs(root.right);
        root.left = dfs(root.left);
        return root;
    };
    const vis = new Set();
    return dfs(root);
};
