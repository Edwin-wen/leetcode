// clang-format off
// ============================================================================
// 114. 二叉树展开为链表 - 方法一：寻找前驱节点（O(1) 原地展开）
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
// clang-format on

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public void flatten(TreeNode root) {
        while (root != null) {
            // 若左子树非空，则需把左子树插入到根与原右子树之间
            if (root.left != null) {
                TreeNode pre = root.left;
                // 沿右指针找到左子树最右节点 pre
                while (pre.right != null) {
                    pre = pre.right;
                }

                // 将原右子树拼接到 pre 之后，并转移左子树至右侧
                pre.right = root.right;

                root.right = root.left;
                root.left = null;
            }
            root = root.right;
        }
    }
}