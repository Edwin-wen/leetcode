// clang-format off
// ============================================================================
// 145. 二叉树的后序遍历 - 方法二：栈实现后序遍历
//
// 【题目描述】
// 给你一棵二叉树的根节点 root ，返回其节点值的 后序遍历 。
//
// 示例 1：
//
// 输入：root = [1,null,2,3]
//
// 输出：[3,2,1]
//
// 解释：
//
// [图示见题面]
//
// 示例 2：
//
// 输入：root = [1,2,3,4,5,null,8,null,null,6,7,9]
//
// 输出：[4,6,7,5,2,9,8,3,1]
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
// - 树中节点的数目在范围 [0, 100] 内
//
// - -100 <= Node.val <= 100
//
// 进阶：递归算法很简单，你可以通过迭代算法完成吗？
//
// 【算法思路】
// 后序遍历顺序是「左 -> 右 -> 根」，将其完全反转恰好得到「根 -> 右 -> 左」。
// 「根 -> 右 -> 左」与前序遍历对称，只需用栈先弹出并记录根，再「先压左孩子、后压右孩子」；
// 最后将收集到的序列整体反转（或直接头插到链表首部），即可得到正确的后序遍历结果。
//
// 【图示推演】
// 以 root = [1, null, 2, 3] 为例：
// 1. stk=[1] -> 弹出 1, ans=[1], 压右 2 -> stk=[2]
// 2. 弹出 2  -> ans=[1,2], 压左 3      -> stk=[3]
// 3. 弹出 3  -> ans=[1,2,3], stk 空
// 4. 反转 ans => [3, 2, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点出入栈各一次，反转耗时 O(n)。
// 空间复杂度：O(n)，显式栈最多保存 O(n) 个节点。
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
    public List<Integer> postorderTraversal(TreeNode root) {
        LinkedList<Integer> ans = new LinkedList<>();
        if (root == null) {
            return ans;
        }
        Deque<TreeNode> stk = new ArrayDeque<>();
        stk.push(root);
        while (!stk.isEmpty()) {
            TreeNode node = stk.pop();
            // 使用 addFirst 头插法直接逆序写入，省去末尾反转步骤
            ans.addFirst(node.val);
            // 先压左子再压右子，出栈顺序为「根-右-左」
            if (node.left != null) {
                stk.push(node.left);
            }
            // 右子节点后进先出，配合头插法使最终链表呈「左-右-根」
            if (node.right != null) {
                stk.push(node.right);
            }
        }
        return ans;
    }
}