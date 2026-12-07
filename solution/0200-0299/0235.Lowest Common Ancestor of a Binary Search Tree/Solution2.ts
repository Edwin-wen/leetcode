// ============================================================================
// 235. 二叉搜索树的最近公共祖先 - 方法二：递归
//
// 【题目描述】
// 给定一个二叉搜索树, 找到该树中两个指定节点的最近公共祖先。
//
// 百度百科中最近公共祖先的定义为：“对于有根树 T 的两个结点 p、q，最近公共祖先表示为一个结点 x，满足 x 是 p、q 的祖先且 x 的深度尽可能大（一个节点也可以是它自己的祖先）。”
//
// 例如，给定如下二叉搜索树: root = [6,2,8,0,4,7,9,null,null,3,5]
//
// [图示见题面]
//
// 示例 1:
//
// 输入: root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 8
// 输出: 6
// 解释: 节点 2 和节点 8 的最近公共祖先是 6。
//
// 示例 2:
//
// 输入: root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 4
// 输出: 2
// 解释: 节点 2 和节点 4 的最近公共祖先是 2, 因为根据定义最近公共祖先节点可以为节点本身。
//
// 说明:
//
// - 所有节点的值都是唯一的。
//
// - p、q 为不同节点且均存在于给定的二叉搜索树中。
//
// 【算法思路】
// 与迭代思路相同，借助 BST 的数值大小分布规律做单支递归裁剪：从根节点出发，只要 p 和 q 同时落在当前节点的同一侧子树，就向该侧子树递归。
// 若 root.val < min(p.val, q.val)，递归右子树；若 root.val > max(p.val, q.val)，递归左子树；一旦两者不再处于同一侧（即值落在 [min, max] 闭区间内），当前节点即为最近公共祖先。
//
// 【图示推演】
// 以 BST root=[6,2,8,0,4,7,9]，查找 p=2, q=8 为例：
//         6       min(2,8)=2 <= 6 <= max(2,8)=8
//        ╱ ╲      p=2 在左子树，q=8 在右子树
//       2   8     不满足同侧条件 => 直接返回根节点 6。
//
// 【复杂度分析】
// 时间复杂度：O(H)，最坏情况树退化为单链时为 O(n)。
// 空间复杂度：O(H)，递归调用栈的深度取决于树高，最坏 O(n)。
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

function lowestCommonAncestor(
    root: TreeNode | null,
    p: TreeNode | null,
    q: TreeNode | null,
): TreeNode | null {
    // 若 p、q 均小于当前根值，则向左子树递归
    if (root.val > p.val && root.val > q.val) {
        return lowestCommonAncestor(root.left, p, q);
    }
    // 若 p、q 均大于当前根值，则向右子树递归
    if (root.val < p.val && root.val < q.val) {
        return lowestCommonAncestor(root.right, p, q);
    }
    // 其余情况说明已找到分岔节点，直接返回 root
    return root;
}
