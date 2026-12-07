// clang-format off
// ============================================================================
// 94. 二叉树的中序遍历 - 方法一：递归遍历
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
// 二叉树的中序遍历定义为按照「左子树 -> 根节点 -> 右子树」的顺序访问所有节点。
// 使用递归函数 dfs(root)：若当前节点为空则直接返回；否则先递归遍历 root.left，再将 root.val 加入结果数组，最后递归遍历 root.right。
//
// 【图示推演】
// 示例：root = [1, null, 2, 3]
//     1
//      ╲
//       2
//      ╱
//     3
// 执行顺序：dfs(1) -> 左子树空 -> 记录 1 -> dfs(2) -> dfs(3) -> 左空记录 3 -> 右空 -> 返回记录 2 -> 右空
// 遍历结果：[1, 3, 2]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点恰好访问一次；空间复杂度：O(n)，取决于递归调用栈深度。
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
    private List<Integer> ans = new ArrayList<>();

    public List<Integer> inorderTraversal(TreeNode root) {
        dfs(root);
        return ans;
    }

    private void dfs(TreeNode root) {
        if (root == null) {
            return;
        }
        // 递归左子树
        dfs(root.left);
        // 将根节点值加入结果列表
        ans.add(root.val);
        // 递归右子树
        dfs(root.right);
    }
}