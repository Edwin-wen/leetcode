// clang-format off
// ============================================================================
// 623. 在二叉树中增加一行 - 方法二：BFS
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
// 同样先特判 depth == 1 创建新根节点。
// 当 depth > 1 时，使用队列按层进行广度优先遍历，记录当前层数 i；当推进至第 depth - 1 层时，对该层每个节点将其原左、右子树分别挂到新建的 val 节点之下，再更新该节点的左右指针。
//
// 【图示推演】
// root = [4, 2, null, 3, 1], val = 1, depth = 3
//   第 1 层入队: [4]
//   第 2 层出队 4, 入队: [2]
//   第 2 层 == depth - 1: 为节点 2 创建新左(1)->left=3 与新右(1)->right=null
//   (注: 节点 2 原右空也会生成值为 1 的右子节点)
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（队列最多容纳一层的节点数），其中 n 为二叉树节点数。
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
    public TreeNode addOneRow(TreeNode root, int val, int depth) {
        // 特判在根节点之上新增一行的情况
        if (depth == 1) {
            return new TreeNode(val, root, null);
        }
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        int i = 0;
        while (!q.isEmpty()) {
            ++i;
            // 按当前层节点数循环出队，实现逐层推进
            for (int k = q.size(); k > 0; --k) {
                TreeNode node = q.pollFirst();
                if (node.left != null) {
                    q.offer(node.left);
                }
                if (node.right != null) {
                    q.offer(node.right);
                }
                // 处于第 depth - 1 层时为当前节点接上新的左右节点
                if (i == depth - 1) {
                    node.left = new TreeNode(val, node.left, null);
                    node.right = new TreeNode(val, null, node.right);
                }
            }
        }
        return root;
    }
}