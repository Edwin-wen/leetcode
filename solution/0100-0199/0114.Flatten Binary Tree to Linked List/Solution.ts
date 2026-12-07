// ============================================================================
// 114. 二叉树展开为链表 - 方法一：寻找前驱节点（O(1) 原地展开）
//
// 【题目描述】
// 给你二叉树的根结点 root ，请你将它展开为一个单链表：
//
// - 展开后的单链表应该同样使用 TreeNode ，其中 right 子指针指向链表中下一个结点，而左子指针始终为 null 。
//
// - 展开后的单链表应该与二叉树 先序遍历 顺序相同。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,5,3,4,null,6]
// 输出：[1,null,2,null,3,null,4,null,5,null,6]
//
// 示例 2：
//
// 输入：root = []
// 输出：[]
//
// 示例 3：
//
// 输入：root = [0]
// 输出：[0]
//
// 提示：
//
// - 树中结点数在范围 [0, 2000] 内
//
// - -100
//
// 进阶：你可以使用原地算法（O(1) 额外空间）展开这棵树吗？
//
// 【算法思路】
// 展开后的单链表与先序遍历「根 -> 左子树 -> 右子树」顺序一致，左子树最后访问的节点是其最右节点。
// 因此对当前节点 root 原地执行如下变换即可避免使用递归栈：
// 1. 若 root.left 不为空，从 root.left 出发一路向右找到左子树的最右节点 pre（即原右子树的前驱）；
// 2. 将原右子树 root.right 接到 pre.right；
// 3. 将左子树整体移到 root.right，并把 root.left 置为空；
// 4. 令 root = root.right 向下一节点推进，直到遍历完整个单链。
//
// 【图示推演】
// 以 root = [1, 2, 5, 3, 4, null, 6] 为例：
// 处理 1：左子树最右节点 pre=4；把 5->6 接到 4->right，左子树 2 移到 1->right：
//   1 -> 2 -> 3 (left), 4 -> 5 -> 6
// 处理 2：左子树最右节点 pre=3；把 4->5->6 接到 3->right，3 移到 2->right：
//   1 -> 2 -> 3 -> 4 -> 5 -> 6 (left 均为空)
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点至多被找前驱指针遍历一次与主指针访问一次；空间复杂度：O(1)，仅使用常数个指针变量。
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

/**
 Do not return anything, modify root in-place instead.
 */
function flatten(root: TreeNode | null): void {
    while (root !== null) {
        // 存在左子树时寻找其最右节点 pre
        if (root.left !== null) {
            let pre = root.left;
            while (pre.right !== null) {
                pre = pre.right;
            }
            // 将当前右子树嫁接到 pre 的右子节点位置
            pre.right = root.right;
            // 左子树移至右侧并清空左指针
            root.right = root.left;
            root.left = null;
        }
        root = root.right;
    }
}
