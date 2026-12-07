// clang-format off
// ============================================================================
// 226. 翻转二叉树 - 方法一：递归
//
// 【题目描述】
// 给你一棵二叉树的根节点 root ，翻转这棵二叉树，并返回其根节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [4,2,7,1,3,6,9]
// 输出：[4,7,2,9,6,3,1]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [2,1,3]
// 输出：[2,3,1]
//
// 示例 3：
//
// 输入：root = []
// 输出：[]
//
// 提示：
//
// - 树中节点数目范围在 [0, 100] 内
//
// - -100 <= Node.val <= 100
//
// 【算法思路】
// 翻转一棵二叉树等价于互换每个节点的左右子树，且对其左右子树递归执行同样的镜像翻转。
// 若当前节点为空直接返回；否则先分别递归翻转左子树和右子树，再将翻转后的右子树赋给当前节点的左指针、翻转后的左子树赋给当前节点的右指针，最后返回当前根节点。
//
// 【图示推演】
// 以 root = [4, 2, 7, 1, 3, 6, 9] 为例：
//         4                     4
//        ╱ ╲      递归翻转      ╱ ╲
//       2   7    =========>    7   2
//      ╱ ╲ ╱ ╲                ╱ ╲ ╱ ╲
//     1  3 6  9              9  6 3  1
//   对节点 2 交换 1,3 得 [3,1]；对节点 7 交换 6,9 得 [9,6]；最后根节点 4 交换左右孩子。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点恰好被访问并交换一次。
// 空间复杂度：O(n)，递归调用栈深度取决于树高，最坏链状树时为 O(n)。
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
    public TreeNode invertTree(TreeNode root) {
        // 空子树直接返回 null
        if (root == null) {
            return null;
        }
        // 递归翻转左、右子树并暂存返回值
        TreeNode l = invertTree(root.left);
        TreeNode r = invertTree(root.right);
        // 交换当前节点的左右子树引用
        root.left = r;
        root.right = l;
        return root;
    }
}