// clang-format off
// ============================================================================
// 617. 合并二叉树 - 方法一：递归
//
// 【题目描述】
// 给你两棵二叉树： root1 和 root2 。
//
// 想象一下，当你将其中一棵覆盖到另一棵之上时，两棵树上的一些节点将会重叠（而另一些不会）。你需要将这两棵树合并成一棵新二叉树。合并的规则是：如果两个节点重叠，那么将这两个节点的值相加作为合并后节点的新值；否则，不为 null 的节点将直接作为新二叉树的节点。
//
// 返回合并后的二叉树。
//
// 注意: 合并过程必须从两个树的根节点开始。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root1 = [1,3,2,5], root2 = [2,1,3,null,4,null,7]
// 输出：[3,4,5,5,4,null,7]
//
// 示例 2：
//
// 输入：root1 = [1], root2 = [1,2]
// 输出：[2,2]
//
// 提示：
//
// - 两棵树中的节点数目在范围 [0, 2000] 内
//
// - -10^4 <= Node.val <= 10^4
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
    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        // root1 为空则直接返回 root2
        if (root1 == null) {
            return root2;
        }
        // root2 为空则直接返回 root1
        if (root2 == null) {
            return root1;
        }
        // 两节点均非空，值相加构造合并节点
        TreeNode node = new TreeNode(root1.val + root2.val);
        // 递归生成合并后的左、右子树
        node.left = mergeTrees(root1.left, root2.left);
        node.right = mergeTrees(root1.right, root2.right);
        return node;
    }
}