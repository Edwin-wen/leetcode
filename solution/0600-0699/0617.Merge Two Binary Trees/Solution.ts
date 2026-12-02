// ============================================================================
// 617. 合并二叉树 - 方法一：递归
//
// 【算法思路】
// 同时从两棵树的根节点出发同步前序遍历合并：
// 若某一方当前节点为空，则直接返回另一方子树；若双方均非空，则将两节点值相加构造新节点（或累加到其中一方），并递归合并左子树与右子树。
//
// 【图示推演】
//    树1: 1       树2: 2         合并后: 3
//        ╱ ╲          ╱ ╲               ╱ ╲
//       3   2        1   3             4   5
//      ╱                ╲   ╲           ╱ ╲   ╲
//     5                  4   7         5   4   7
//   root1=null 返回 root2; root2=null 返回 root1; 均非空则相加并递归左右
//
// 【复杂度分析】
// 时间复杂度 O(min(m, n))，空间复杂度 O(min(m, n))（递归栈深度），其中 m, n 分别为两棵树的节点数。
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

function mergeTrees(root1: TreeNode | null, root2: TreeNode | null): TreeNode | null {
    // 两节点均为空时返回 null
    if (root1 === null && root2 === null) return null;
    // 仅一侧为空时直接返回非空的另一侧节点
    if (root1 === null) return root2;
    if (root2 === null) return root1;
    // 分别递归合并左右子树后构造求和的新节点
    const left = mergeTrees(root1.left, root2.left);
    const right = mergeTrees(root1.right, root2.right);
    return new TreeNode(root1.val + root2.val, left, right);
}
