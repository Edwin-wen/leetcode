// ============================================================================
// 623. 在二叉树中增加一行 - 方法一：DFS
//
// 【算法思路】
// 先处理特殊情况 depth == 1：新建值为 val 的节点作为新根，原树 root 作为其左子树。
// 当 depth > 1 时，从根节点（深度 1）开始深度优先遍历，当到达深度 depth - 1 的节点 cur 时，创建两个值为 val 的新节点分别承接 cur 原来的左、右子树，并挂回 cur 的左右指针，随后剪枝返回。
//
// 【图示推演】
// root = [4, 2, 6, 3, 1, 5], val = 1, depth = 2
//   根节点 4 处于深度 1 == depth - 1:
//     原左子树 2 -> 新左节点(1).left = 2
//     原右子树 6 -> 新右节点(1).right = 6
//     4.left = 新左(1), 4.right = 新右(1)
//   结果树第 2 层新增 [1, 1]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（最坏递归栈深度），其中 n 为二叉树节点数。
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

function addOneRow(root: TreeNode | null, val: number, depth: number): TreeNode | null {
    function dfs(root, d) {
        if (!root) {
            return;
        }
        // 到达深度 depth - 1 时原地插入左右新节点
        if (d == depth - 1) {
            // 新左节点继承原 left，新右节点继承原 right
            root.left = new TreeNode(val, root.left, null);
            root.right = new TreeNode(val, null, root.right);
            return;
        }
        // 继续向下层递归遍历
        dfs(root.left, d + 1);
        dfs(root.right, d + 1);
    }
    // depth 为 1 时创建新根并挂接原树
    if (depth == 1) {
        return new TreeNode(val, root);
    }
    dfs(root, 1);
    return root;
}
