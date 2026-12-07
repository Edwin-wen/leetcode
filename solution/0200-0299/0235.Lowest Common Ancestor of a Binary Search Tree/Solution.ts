// ============================================================================
// 235. 二叉搜索树的最近公共祖先 - 方法一：迭代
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
// 利用二叉搜索树（BST）左子树值小于根、右子树值大于根的有序性，可以沿着树从根直接向下定位最近公共祖先（LCA）。
// 在当前节点 root 处：若 root.val 严格小于 p 和 q 的较小值，说明 p、q 均位于右子树，令 root = root.right；若 root.val 严格大于 p 和 q 的较大值，说明 p、q 均位于左子树，令 root = root.left；否则说明 p、q 分居两侧（或其中一个正是 root 本身），当前 root 即为分岔点即 LCA。
//
// 【图示推演】
// 以 BST root=[6,2,8,0,4,7,9,null,null,3,5]，查找 p=2, q=4 为例：
//         6
//        ╱ ╲
//       2   8     1. root=6 > max(2,4)=4 => 往左走 root=2
//      ╱ ╲        2. root=2 既不小于 min(2,4) 也不大于 max(2,4)
//     0   4       => 停止！p 与 q 在此处分岔/重合，返回 2。
//        ╱ ╲
//       3   5
//
// 【复杂度分析】
// 时间复杂度：O(H)，其中 H 为树高（最坏链状树时为 O(n)，平衡时为 O(log n)），每步严格向下一层。
// 空间复杂度：O(1)，纯迭代指针移动，无需递归栈。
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
    // p 与 q 同时小于当前节点，向左侧子树推进
    while (root) {
        if (root.val > p.val && root.val > q.val) {
            root = root.left;
        // p 与 q 同时大于当前节点，向右侧子树推进
        } else if (root.val < p.val && root.val < q.val) {
            root = root.right;
        } else {
            // p、q 分居左右或其中一个就是 root，返回当前节点
            return root;
        }
    }
}
