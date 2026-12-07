// clang-format off
// ============================================================================
// 144. 二叉树的前序遍历 - 方法二：栈实现非递归遍历
//
// 【题目描述】
// 给你二叉树的根节点 root ，返回它节点值的 前序 遍历。
//
// 示例 1：
//
// 输入：root = [1,null,2,3]
//
// 输出：[1,2,3]
//
// 解释：
//
// [图示见题面]
//
// 示例 2：
//
// 输入：root = [1,2,3,4,5,null,8,null,null,6,7,9]
//
// 输出：[1,2,4,5,6,7,3,8,9]
//
// 解释：
//
// [图示见题面]
//
// 示例 3：
//
// 输入：root = []
//
// 输出：[]
//
// 示例 4：
//
// 输入：root = [1]
//
// 输出：[1]
//
// 提示：
//
// - 树中节点数目在范围 [0, 100] 内
//
// - -100 <= Node.val <= 100
//
// 进阶：递归算法很简单，你可以通过迭代算法完成吗？
//
// 【算法思路】
// 用显式栈模拟系统递归调用，保持「根 -> 左 -> 右」的出栈处理顺序。
// 每次从栈顶弹出节点并记录其值后，由于栈具有后进先出（LIFO）性质，
// 必须先将右孩子入栈、再将左孩子入栈，才能保证下一轮优先弹出左孩子。
//
// 【图示推演】
// 以 root = [1, 2, 3, 4, 5] 为例（1 的左为 2、右为 3，2 的左为 4、右为 5）：
// 初始: stk = [1],       ans = []
// 弹出 1: ans=[1],       先压右 3 再压左 2 -> stk = [3, 2]
// 弹出 2: ans=[1,2],     先压右 5 再压左 4 -> stk = [3, 5, 4]
// 依次弹出 4, 5, 3 -> ans = [1, 2, 4, 5, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈和出栈各一次。
// 空间复杂度：O(n)，栈中最多同时存放 O(n) 个节点。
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
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if (root == null) {
            return ans;
        }
        Deque<TreeNode> stk = new ArrayDeque<>();
        stk.push(root);
        while (!stk.isEmpty()) {
            // 弹出栈顶节点并将值写入答案列表
            TreeNode node = stk.pop();
            ans.add(node.val);
            // 右子树先入栈，使其在左子树之后被处理
            if (node.right != null) {
                stk.push(node.right);
            }
            // 左子树后入栈，满足「根-左-右」访问顺序
            if (node.left != null) {
                stk.push(node.left);
            }
        }
        return ans;
    }
}