// clang-format off
// ============================================================================
// 606. 根据二叉树创建字符串 - 方法二：显式栈前序遍历
//
// 【题目描述】
// 给定二叉树的根节点 root，你的任务是按照一组特定的格式规则创建该树的字符串表示。该表示应基于二叉树的前序遍历，并且必须遵循以下规则：
//
// -
//
// 节点表示：树中的每个节点都应使用其整数值表示。
//
// -
//
// 子节点的括号表示：如果一个节点至少有一个子节点（左子节点或右子节点），则其子节点应使用括号表示。具体来说：
//
// - 如果一个节点存在左子节点，则应将左子节点的表示放在括号中，并紧跟在当前节点的值之后。
//
// - 如果一个节点存在右子节点，则也应将右子节点的表示放在括号中。右子节点对应的括号应位于左子节点对应括号之后。
//
// -
//
// 省略空括号：最终的树字符串表示中，应省略所有空括号对（即 ()），但有一种特殊情况除外：当一个节点存在右子节点但不存在左子节点时，必须保留一对空括号，以表示左子节点缺失。这样可以保证字符串表示与原二叉树结构之间的一一对应关系。
//
// 总而言之，当一个节点只有左子节点或者没有任何子节点时，应省略空括号对。但是，当一个节点只有右子节点而没有左子节点时，必须在右子节点的表示之前添加一对空括号，以准确表示树的结构。
//
// 示例 1：
//
// [图示见题面]
//
// 输入： root = [1,2,3,4]
// 输出： "1(2(4))(3)"
// 解释： 原本需要表示为 "1(2(4)())(3()())"，但需要省略所有空括号对。因此最终得到 "1(2(4))(3)"。
//
// 示例 2：
//
// [图示见题面]
//
// 输入： root = [1,2,3,null,4]
// 输出： "1(2()(4))(3)"
// 解释： 与第一个示例基本相同，不同之处在于 2 后面的 () 是必须保留的，因为它表示节点 2 不存在左子节点，但存在右子节点。
//
// 提示：
//
// - 树中节点的数量范围为 [1, 10^4]。
//
// - -1000 <= Node.val <= 1000
//
// 【算法思路】
// 为避免深树递归栈溢出与反复拼接子串，使用显式栈配合状态机 (node, state) 模拟前序输出到单一字符串缓冲区：
// state=0 首次访问节点并写入值，若非叶子则写左括号并压入 (node, 1) 与左子节点；state=1 表示左子树结束，补右括号，若有右子树则再写左括号并压入 (node, 2) 与右子节点；state=2 补右子树闭括号。
//
// 【图示推演】
// 以 2 -> (null, 4) 为例:
//   弹出 (2, 0): 写入 「2(」, 压入 (2, 1), (null, 0)
//   弹出 (null, 0): 跳过
//   弹出 (2, 1): 写入 「)」 -> 形成 「2()」; 右子非空写入 「(」, 压入 (2, 2), (4, 0)
//   弹出 (4, 0): 叶子写入 「4」
//   弹出 (2, 2): 写入 「)」 -> 最终 「2()(4)」
//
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
    private static class Frame {
        TreeNode node;
        int state;

        Frame(TreeNode node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    public String tree2str(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        Deque<Frame> stk = new ArrayDeque<>();
        // 将根节点以初始状态 0 压入显式栈
        stk.push(new Frame(root, 0));
        while (!stk.isEmpty()) {
            Frame cur = stk.pop();
            TreeNode node = cur.node;
            // state=0：写入当前节点值，非叶子则开启左括号并压入左子
            if (cur.state == 0) {
                if (node == null) {
                    continue;
                }
                sb.append(node.val);
                // 叶子节点直接结束，不输出任何括号
                if (node.left == null && node.right == null) {
                    continue;
                }
                sb.append('(');
                stk.push(new Frame(node, 1));
                if (node.left != null) {
                    stk.push(new Frame(node.left, 0));
                }
                continue;
            }
            // state=1：闭合左子树括号，右子非空时再开启右子树遍历
            if (cur.state == 1) {
                sb.append(')');
                if (node.right != null) {
                    sb.append('(');
                    stk.push(new Frame(node, 2));
                    stk.push(new Frame(node.right, 0));
                }
                continue;
            }
            // state=2：右子树处理结束，追加闭合右括号
            sb.append(')');
        }
        return sb.toString();
    }
}
