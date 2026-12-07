// clang-format off
// ============================================================================
// 1372. 二叉树中的最长交错路径 - 方法二：显式栈
// 【题目描述】
// 给你一棵以 root 为根的二叉树，二叉树中的交错路径定义如下：
//
// - 选择二叉树中 任意 节点和一个方向（左或者右）。
//
// - 如果前进方向为右，那么移动到当前节点的的右子节点，否则移动到它的左子节点。
//
// - 改变前进方向：左变右或者右变左。
//
// - 重复第二步和第三步，直到你在树中无法继续移动。
//
// 交错路径的长度定义为：访问过的节点数目 - 1（单个节点的路径长度为 0 ）。
//
// 请你返回给定树中最长 交错路径 的长度。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,1,1,1,null,null,1,1,null,1,null,null,null,1,null,1]
// 输出：3
// 解释：蓝色节点为树中最长交错路径（右 -> 左 -> 右）。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,1,1,null,1,null,null,1,1,null,1]
// 输出：4
// 解释：蓝色节点为树中最长交错路径（左 -> 右 -> 左 -> 右）。
//
// 示例 3：
//
// 输入：root = [1]
// 输出：0
//
// 提示：
//
// - 每棵树最多有 50000 个节点。
//
// - 每个节点的值在 [1, 100] 之间。
//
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
