// clang-format off
// ============================================================================
// 1028. 从先序遍历还原二叉树 - 方法一：栈模拟先序遍历
//
// 【算法思路】
// 先序遍历中，深度为 depth 的新节点其父节点必然是最近访问过的、深度为 depth - 1 的节点。用栈维护当前从根到最新节点的路径，栈大小恰好等于当前路径上节点的下一个深度。
// 从左到右解析连续的短横线数量作为 depth、连续数字作为节点值 num；若栈大小大于 depth 则不断弹栈直至栈顶为父节点，按先左后右挂载新节点后将其入栈，最终栈底即为根节点。
//
// 【图示推演】
// 示例：S = 「1-2--3--4-5」
// 解析 (d=0,v=1): 栈=[1]
// 解析 (d=1,v=2): 挂 1.left -> 栈=[1,2]
// 解析 (d=2,v=3): 挂 2.left -> 栈=[1,2,3]
// 解析 (d=2,v=4): 弹 3，挂 2.right -> 栈=[1,2,4]
// 解析 (d=1,v=5): 弹 4,2，挂 1.right -> 栈=[1,5]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为字符串长度，每个字符扫描一次，每个节点最多入栈出栈一次。
// - 空间复杂度：O(h)，其中 h 为二叉树高度，栈中最多同时保存 h + 1 个节点。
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
    public TreeNode recoverFromPreorder(String traversal) {
        Stack<TreeNode> stack = new Stack<>();
        int i = 0;

        while (i < traversal.length()) {
            int depth = 0;
            // 统计连续短横线个数，得到当前节点深度
            while (i < traversal.length() && traversal.charAt(i) == '-') {
                depth++;
                i++;
            }

            int num = 0;
            // 解析连续数字字符，得到当前节点值
            while (i < traversal.length() && Character.isDigit(traversal.charAt(i))) {
                num = num * 10 + (traversal.charAt(i) - '0');
                i++;
            }

            // Create the new node
            TreeNode newNode = new TreeNode(num);

            // 弹出深度不小于 depth 的节点，使栈顶恰好为父节点
            while (stack.size() > depth) {
                stack.pop();
            }
            if (!stack.isEmpty()) {
                // 优先挂载为栈顶父节点的左子节点，否则为右子节点
                if (stack.peek().left == null) {
                    stack.peek().left = newNode;
                } else {
                    stack.peek().right = newNode;
                }
            }

            stack.push(newNode);
        }
        return stack.isEmpty() ? null : stack.get(0);
    }
}
