// clang-format off
// ============================================================================
// 2641. 二叉树的堂兄弟节点 II - 方法二：层序遍历（BFS）
// 【题目描述】
// 给你一棵二叉树的根 root ，请你将每个节点的值替换成该节点的所有 堂兄弟节点值的和 。
//
// 如果两个节点在树中有相同的深度且它们的父节点不同，那么它们互为 堂兄弟 。
//
// 请你返回修改值之后，树的根 root 。
//
// 注意，一个节点的深度指的是从树根节点到这个节点经过的边数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [5,4,9,1,10,null,7]
// 输出：[0,0,0,7,7,null,11]
// 解释：上图展示了初始的二叉树和修改每个节点的值之后的二叉树。
// - 值为 5 的节点没有堂兄弟，所以值修改为 0 。
// - 值为 4 的节点没有堂兄弟，所以值修改为 0 。
// - 值为 9 的节点没有堂兄弟，所以值修改为 0 。
// - 值为 1 的节点有一个堂兄弟，值为 7 ，所以值修改为 7 。
// - 值为 10 的节点有一个堂兄弟，值为 7 ，所以值修改为 7 。
// - 值为 7 的节点有两个堂兄弟，值分别为 1 和 10 ，所以值修改为 11 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [3,1,2]
// 输出：[0,0,0]
// 解释：上图展示了初始的二叉树和修改每个节点的值之后的二叉树。
// - 值为 3 的节点没有堂兄弟，所以值修改为 0 。
// - 值为 1 的节点没有堂兄弟，所以值修改为 0 。
// - 值为 2 的节点没有堂兄弟，所以值修改为 0 。
//
// 提示：
//
// - 树中节点数目的范围是 [1, 10^5] 。
//
// - 1 <= Node.val <= 10^4
//
// 【算法思路】
// 按层进行 BFS：根节点没有堂兄弟，先将 root.val 置 0 并入队。
// 每轮遍历当前层队列 q 时，先扫描一遍收集下一层所有节点并累加下一层总和 s；再扫描一遍当前层节点，计算每个父节点的左右孩子之和 sub，将其孩子的值更新为 s - sub。
// 【图示推演】
// 以 root = [5, 4, 9, 1, 10, null, 7] 为例：
//   初始: root.val=0, q=[5]
//   第1轮: 下一层 t=[4, 9], s=13 → 节点5的 sub=13 → 4→0, 9→0
//   第2轮: 下一层 t=[1, 10, 7], s=18 → 节点4的 sub=11 → 1→7, 10→7；节点9的 sub=7 → 7→11
// 【复杂度分析】
// 时间复杂度：O(n)，n 为二叉树节点数，每个节点入队出队一次且仅访问常数次。
// 空间复杂度：O(n)，队列最多同时存储二叉树最宽一层的节点。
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
    public TreeNode replaceValueInTree(TreeNode root) {
        // 根节点无堂兄弟，先置 0 并初始化队列
        root.val = 0;
        List<TreeNode> q = List.of(root);
        while (!q.isEmpty()) {
            List<TreeNode> t = new ArrayList<>();
            int s = 0;
            // 收集下一层所有节点，同时累加下一层节点值总和 s
            for (TreeNode node : q) {
                if (node.left != null) {
                    t.add(node.left);
                    s += node.left.val;
                }
                if (node.right != null) {
                    t.add(node.right);
                    s += node.right.val;
                }
            }
            for (TreeNode node : q) {
                // 计算每个父节点的左右孩子之和 sub，将孩子值更新为 s - sub
                int sub = (node.left == null ? 0 : node.left.val)
                    + (node.right == null ? 0 : node.right.val);
                if (node.left != null) {
                    node.left.val = s - sub;
                }
                if (node.right != null) {
                    node.right.val = s - sub;
                }
            }
            q = t;
        }
        return root;
    }
}