// ============================================================================
// 1022. 从根到叶的二进制数之和 - 方法一：递归
//
// 【算法思路】
// 每条从根节点到叶节点的路径对应一个从高位到低位的二进制数。沿着树向下递归时，把父节点传下的路径前缀值 x 左移一位并或上当前节点值 root.val，即 x = (x << 1) | root.val。
// 若当前节点为空，说明不存在有效路径，返回 0。
// 若当前节点左右子树皆为空（即叶节点），直接返回累计好的二进制数 x；否则递归返回左右子树的路径和之和。
//
// 【图示推演】
// 以 root = [1, 0, 1, 0, 1, 0, 1] 为例：
//         1 (x=1)
//       ╱         ╲
//     0 (10=2)    1 (11=3)
//    ╱   ╲       ╱   ╲
//   0(4)  1(5)  0(6)  1(7)
// 叶子总和 = 4 + 5 + 6 + 7 = 22。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点恰好访问一次。
// 空间复杂度：O(n)，最坏情况（链状树）递归调用栈深度为 n。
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

function sumRootToLeaf(root: TreeNode | null): number {
    const dfs = (node: TreeNode | null, x: number): number => {
        // 空节点返回 0，不产生路径贡献
        if (node === null) {
            return 0;
        }

        // 将上层路径二进制值左移一位并或上当前节点值
        x = (x << 1) | node.val;

        // 抵达叶节点时直接返回当前累计值 x
        if (node.left === null && node.right === null) {
            return x;
        }

        // 非叶节点则递归相加左右子树的返回值
        return dfs(node.left, x) + dfs(node.right, x);
    };

    return dfs(root, 0);
}
