// clang-format off
// ============================================================================
// 1372. 二叉树中的最长交错路径 - 方法二：显式栈
// 【算法思路】
// 节点数可达 5*10^4，链状树可能导致递归爆栈；由于 (l, r) 仅自顶向下传递，可用显式栈模拟前序遍历。
// 栈中保存三元组 (node, l, r)：弹出后用 max(l, r) 更新答案，再分别将 (node.right, 0, l + 1) 与 (node.left, r + 1, 0) 压栈。
// 【图示推演】
// 初始栈: [(root, 0, 0)]
// 弹出 (root,0,0) -> ans=0 -> 压入 (right,0,1), (left,1,0)
// 持续弹出并按交替方向更新 (l, r)，直至栈空
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为节点数。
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
        int l;
        int r;

        Frame(TreeNode node, int l, int r) {
            this.node = node;
            this.l = l;
            this.r = r;
        }
    }

    public int longestZigZag(TreeNode root) {
        int ans = 0;
        Deque<Frame> stk = new ArrayDeque<>();
        if (root != null) {
            stk.push(new Frame(root, 0, 0));
        }
        while (!stk.isEmpty()) {
            Frame cur = stk.pop();
            // 用当前帧的 l、r 更新最大交错路径
            ans = Math.max(ans, Math.max(cur.l, cur.r));
            if (cur.node.right != null) {
                // 右孩子入栈，向右交错长度变为 l+1
                stk.push(new Frame(cur.node.right, 0, cur.l + 1));
            }
            if (cur.node.left != null) {
                // 左孩子入栈，向左交错长度变为 r+1
                stk.push(new Frame(cur.node.left, cur.r + 1, 0));
            }
        }
        return ans;
    }
}
