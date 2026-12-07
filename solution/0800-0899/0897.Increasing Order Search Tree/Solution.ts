// ============================================================================
// 897. 递增顺序搜索树 - 方法一：DFS 中序遍历
//
// 【题目描述】
// 给你一棵二叉搜索树的 root ，请你 按中序遍历 将其重新排列为一棵递增顺序搜索树，使树中最左边的节点成为树的根节点，并且每个节点没有左子节点，只有一个右子节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [5,3,6,2,4,null,8,1,null,null,null,7,9]
// 输出：[1,null,2,null,3,null,4,null,5,null,6,null,7,null,8,null,9]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [5,1,7]
// 输出：[1,null,5,null,7]
//
// 提示：
//
// - 树中节点数的取值范围是 [1, 100]
//
// - 0 <= Node.val <= 1000
//
// 【算法思路】
// 二叉搜索树的中序遍历结果天然是有序递增序列，因此只需在中序遍历过程中原地修改结点指针，即可将其展平为只有右子结点的单链表。
// 创建一个虚拟头结点 dummy（右孩子指向 root），并用指针 prev 指向链尾（初始为 dummy）。
// 中序遍历访问到当前结点 root 时，先递归左子树，接着令 prev.right = root、清空 root.left = null 并推进 prev = root，最后递归右子树；遍历完成后返回 dummy.right。
//
// 【图示推演】
// 以 root = [5, 3, 6, 2, 4] 为例：
//    5            dummy -> 2 -> 3 -> 4 -> 5 -> 6
//   ╱ ╲            （所有结点的 left 均置为空）
//  3   6
// ╱ ╲
// 2  4
// 中序访问顺序为 2 -> 3 -> 4 -> 5 -> 6，prev 依次串接各结点并断开左指针。
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（最坏情况下树退化为链，递归栈深为 n），其中 n 为结点个数。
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

function increasingBST(root: TreeNode | null): TreeNode | null {
    // 初始化哑结点 dummy 和尾指针 prev
    const dummy = new TreeNode((right = root));
    let prev = dummy;
    const dfs = (root: TreeNode | null) => {
        if (!root) {
            return;
        }
        dfs(root.left);
        prev.right = root;
        // 先递归左子树
        root.left = null;
        // 将当前结点挂接到 prev.right，断开左指针并推进 prev
        prev = root;
        dfs(root.right);
    };
    // 继续递归右子树
    dfs(root);
    return dummy.right;
}
