// clang-format off
// ============================================================================
// 1457. 二叉树中的伪回文路径 - 方法二：显式栈迭代 + 位运算状态压缩
// 【算法思路】
// 为避免树退化为长度为 10^5 的链导致递归栈溢出，使用显式栈模拟先序遍历。
// 栈中存储 (节点, 到达该节点前的奇偶掩码 mask)；弹出后异或更新 mask ^= 1 << node.val，若为叶子节点则用 mask & (mask - 1) == 0 判定并计数，否则将右、左子节点连同新掩码压栈。
// 【图示推演】
// root = [2, 3, 1, 3, 1, null, 1]
// 入栈 (2, 0) -> 弹出更新 mask=0b100 -> 压入 (1, 0b100), (3, 0b100)
// 到达叶子 3(路径 2-3-3): mask=0b100 -> 伪回文(+1)
// 到达叶子 1(路径 2-1-1): mask=0b100 -> 伪回文(+1) -> 返回 2
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数。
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
    public int pseudoPalindromicPaths(TreeNode root) {
        int ans = 0;
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<Integer> masks = new ArrayDeque<>();
        if (root != null) {
            nodes.push(root);
            masks.push(0);
        }
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            // 弹出节点与掩码并异或更新当前节点值的奇偶位
            int mask = masks.pop() ^ (1 << node.val);
            if (node.left == null && node.right == null) {
                // 叶子节点判断 mask & (mask - 1) == 0 是否成立
                if ((mask & (mask - 1)) == 0) {
                    ++ans;
                }
            } else {
                // 将非空右、左子节点及其新掩码压栈
                if (node.right != null) {
                    nodes.push(node.right);
                    masks.push(mask);
                }
                if (node.left != null) {
                    nodes.push(node.left);
                    masks.push(mask);
                }
            }
        }
        return ans;
    }
}
