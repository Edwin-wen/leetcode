// clang-format off
// ============================================================================
// 623. 在二叉树中增加一行 - 方法一：DFS
//
// 【题目描述】
// 给定一个二叉树的根 root 和两个整数 val 和 depth ，在给定的深度 depth 处添加一个值为 val 的节点行。
//
// 注意，根节点 root 位于深度 1 。
//
// 加法规则如下:
//
// - 给定整数 depth，对于深度为 depth - 1 的每个非空树节点 cur ，创建两个值为 val 的树节点作为 cur 的左子树根和右子树根。
//
// - cur 原来的左子树应该是新的左子树根的左子树。
//
// - cur 原来的右子树应该是新的右子树根的右子树。
//
// - 如果 depth == 1 意味着 depth - 1 根本没有深度，那么创建一个树节点，值 val 作为整个原始树的新根，而原始树就是新根的左子树。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: root = [4,2,6,3,1,5], val = 1, depth = 2
// 输出: [4,1,1,2,null,null,6,3,1,5]
//
// 示例 2:
//
// [图示见题面]
//
// 输入: root = [4,2,null,3,1], val = 1, depth = 3
// 输出: [4,2,null,1,1,3,null,null,1]
//
// 提示:
//
// - 节点数在 [1, 10^4] 范围内
//
// - 树的深度在 [1, 10^4]范围内
//
// - -100 <= Node.val <= 100
//
// - -10^5 <= val <= 10^5
//
// - 1 <= depth <= the depth of tree + 1
//
// 【算法思路】
// 先处理特殊情况 depth == 1：新建值为 val 的节点作为新根，原树 root 作为其左子树。
// 当 depth > 1 时，从根节点（深度 1）开始深度优先遍历，当到达深度 depth - 1 的节点 cur 时，创建两个值为 val 的新节点分别承接 cur 原来的左、右子树，并挂回 cur 的左右指针，随后剪枝返回。
//
// 【图示推演】
// root = [4, 2, 6, 3, 1, 5], val = 1, depth = 2
//   根节点 4 处于深度 1 == depth - 1:
//     原左子树 2 -> 新左节点(1).left = 2
//     原右子树 6 -> 新右节点(1).right = 6
//     4.left = 新左(1), 4.right = 新右(1)
//   结果树第 2 层新增 [1, 1]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（最坏递归栈深度），其中 n 为二叉树节点数。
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
    private int val;
    private int depth;

    public TreeNode addOneRow(TreeNode root, int val, int depth) {
        // depth == 1 时新建树根，原 root 成为其左子节点
        if (depth == 1) {
            return new TreeNode(val, root, null);
        }
        this.val = val;
        this.depth = depth;
        dfs(root, 1);
        return root;
    }

    private void dfs(TreeNode root, int d) {
        if (root == null) {
            return;
        }
        // 到达插入层的上一层 depth - 1，挂接新节点
        if (d == depth - 1) {
            TreeNode l = new TreeNode(val, root.left, null);
            TreeNode r = new TreeNode(val, null, root.right);
            // 把新建的左右节点写回当前节点
            root.left = l;
            root.right = r;
            return;
        }
        // 深度未达目标时继续递归左右子节点
        dfs(root.left, d + 1);
        dfs(root.right, d + 1);
    }
}