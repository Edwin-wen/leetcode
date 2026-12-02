// ============================================================================
// 1469. 寻找所有的独生节点 - 方法一：DFS
// 【算法思路】
// 独生节点是其父节点的唯一子节点。在 DFS 遍历二叉树时，对每个非空且非叶子的节点检查其左右孩子。
// 若左孩子为空则右孩子为独生节点，若右孩子为空则左孩子为独生节点，将其值加入答案后继续递归遍历左右子树。
// 【图示推演】
// root = [1, 2, 3, null, 4]
// 访问 1: 左右孩子 2、3 均非空 -> 无独生节点
// 访问 2: 左空右为 4 -> 记录独生节点 4; 访问 4: 左右均空(叶子) -> 返回
// 访问 3: 左右均空(叶子) -> 返回; 最终返回 [4]
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为二叉树节点数。
// ============================================================================

/**
 * Definition for a binary tree node.
 * class TreeNode {
 *     val: number
 *     left: TreeNode | null
 *     right: TreeNode | null
 *     constructor(val?: number, left?: TreeNode | null, right?: TreeNode | null) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.left = (left===undefined ? null : left)
 *         this.right = (right===undefined ? null : right)
 *     }
 * }
 */

function getLonelyNodes(root: TreeNode | null): number[] {
    const ans: number[] = [];
    const dfs = (root: TreeNode | null) => {
        // 空节点或叶子节点（左右均为 null）直接返回
        if (!root || root.left === root.right) {
            return;
        }
        if (!root.left) {
            // 左子树为空时记录右子节点
            ans.push(root.right.val);
        }
        if (!root.right) {
            // 右子树为空时记录左子节点
            ans.push(root.left.val);
        }
        dfs(root.left);
        dfs(root.right);
    };
    dfs(root);
    return ans;
}
