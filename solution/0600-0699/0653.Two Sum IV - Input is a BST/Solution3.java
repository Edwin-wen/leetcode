// clang-format off
// ============================================================================
// 653. 两数之和 IV - 输入二叉搜索树 - 方法三：哈希表 + 显式栈
//
// 【题目描述】
// 给定一个二叉搜索树 root 和一个目标结果 k，如果二叉搜索树中存在两个元素且它们的和等于给定的目标结果，则返回 true。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: root = [5,3,6,2,4,null,7], k = 9
// 输出: true
//
// 示例 2：
//
// [图示见题面]
//
// 输入: root = [5,3,6,2,4,null,7], k = 28
// 输出: false
//
// 提示:
//
// - 二叉树的节点个数的范围是 [1, 10^4].
//
// - -10^4 <= Node.val <= 10^4
//
// - 题目数据保证，输入的 root 是一棵 有效 的二叉搜索树
//
// - -10^5 <= k <= 10^5
//
// 【算法思路】
// 使用显式栈模拟深度优先遍历（前序），在保持先根后左再右遍历顺序的同时避免递归栈溢出。
// 弹出栈顶节点 node 时，先查询 k - node.val 是否在哈希集合 vis 中，命中则返回 true；否则把 node.val 加入 vis，并按「先右孩子、后左孩子」的顺序将非空子节点压栈（利用后进先出使左孩子先被弹出）。
//
// 【图示推演】
// 示例：root = [5, 3, 6, 2, 4, null, 7], k = 9
// 初始 stk = [5]
// 弹出 5: vis={5}, 压右 6、左 3 -> stk=[6, 3]
// 弹出 3: 9-3=6 未命中, vis={5,3}, 压右 4、左 2 -> stk=[6, 4, 2]
// 弹出 2: vis={5,3,2}; 弹出 4: 9-4=5 命中 vis -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅进栈、出栈与查表一次。
// - 空间复杂度：O(n)，显式栈和哈希集合占用 O(n) 空间。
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
    public boolean findTarget(TreeNode root, int k) {
        Set<Integer> vis = new HashSet<>();
        Deque<TreeNode> stk = new ArrayDeque<>();
        if (root != null) {
            stk.push(root);
        }
        // 显式栈驱动深度优先搜索，规避递归爆栈风险
        while (!stk.isEmpty()) {
            TreeNode node = stk.pop();
            // 查表判断是否存在能与当前节点配对的值
            if (vis.contains(k - node.val)) {
                return true;
            }
            vis.add(node.val);
            // 右子节点先入栈、左子节点后入栈以保证左分支优先
            if (node.right != null) {
                stk.push(node.right);
            }
            if (node.left != null) {
                stk.push(node.left);
            }
        }
        return false;
    }
}
