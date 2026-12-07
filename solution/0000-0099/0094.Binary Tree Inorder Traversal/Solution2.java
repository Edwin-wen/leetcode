// clang-format off
// ============================================================================
// 94. 二叉树的中序遍历 - 方法二：栈实现非递归遍历
//
// 【题目描述】
// 给定一个二叉树的根节点 root ，返回 它的 中序 遍历 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,2,3]
// 输出：[1,3,2]
//
// 示例 2：
//
// 输入：root = []
// 输出：[]
//
// 示例 3：
//
// 输入：root = [1]
// 输出：[1]
//
// 提示：
//
// - 树中节点数目在范围 [0, 100] 内
//
// - -100 <= Node.val <= 100
//
// 进阶: 递归算法很简单，你可以通过迭代算法完成吗？
//
// 【算法思路】
// 用显式栈 stk 模拟系统递归栈：只要当前节点 root 非空或栈不为空，就不断循环。
// 当 root 非空时，将 root 压栈并一路向左下探（root = root.left）；当 root 为空时，说明左子树已访问完毕，弹出栈顶节点记录其值，并将指针转向其右子树（root = root.right）。
//
// 【图示推演】
// 示例：root = [1, null, 2, 3]
// 1) root=1 非空 -> 压栈 [1], root=1.left(null)
// 2) root 空    -> 弹栈 1, 记录 [1], root=1.right(2)
// 3) root=2 非空 -> 压栈 [2], root=2.left(3)
// 4) root=3 非空 -> 压栈 [2,3], root=3.left(null)
// 5) root 空    -> 弹栈 3, 记录 [1,3], root=3.right(null)
// 6) root 空    -> 弹栈 2, 记录 [1,3,2], root=2.right(null)，循环结束
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈和出栈各一次；空间复杂度：O(n)，显式栈空间开销。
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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        Deque<TreeNode> stk = new ArrayDeque<>();
        while (root != null || !stk.isEmpty()) {
            if (root != null) {
                // 左链节点依次入栈，模拟左子树递归过程
                stk.push(root);
                root = root.left;
            } else {
                // 左子树遍历完毕后出栈访问栈顶节点
                root = stk.pop();
                ans.add(root.val);
                // 切换指针到右子树继续相同过程
                root = root.right;
            }
        }
        return ans;
    }
}