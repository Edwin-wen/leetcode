// clang-format off
// ============================================================================
// 1448. 统计二叉树中好节点的数目 - 方法二：显式栈迭代遍历
// 【题目描述】
// 给你一棵根为 root 的二叉树，请你返回二叉树中好节点的数目。
//
// 「好节点」X 定义为：从根到该节点 X 所经过的节点中，没有任何节点的值大于 X 的值。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,1,4,3,null,1,5]
// 输出：4
// 解释：图中蓝色节点为好节点。
// 根节点 (3) 永远是个好节点。
// 节点 4 -> (3,4) 是路径中的最大值。
// 节点 5 -> (3,4,5) 是路径中的最大值。
// 节点 3 -> (3,1,3) 是路径中的最大值。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [3,3,null,4,2]
// 输出：3
// 解释：节点 2 -> (3, 3, 2) 不是好节点，因为 "3" 比它大。
//
// 示例 3：
//
// 输入：root = [1]
// 输出：1
// 解释：根节点是好节点。
//
// 提示：
//
// - 二叉树中节点数目范围是 [1, 10^5] 。
//
// - 每个节点权值的范围是 [-10^4, 10^4] 。
//
// 【算法思路】
// 当二叉树退化为长度 10^5 的链时，递归可能栈溢出，因此使用显式栈模拟先序遍历。
// 栈中每个元素保存 (节点, 到达该节点前的路径最大值 mx)；弹出后若 mx <= node.val 则计数并更新 mx，再依次将右子节点、左子节点连同更新后的 mx 压栈。
// 【图示推演】
// root = [3, 1, 4, 3, null, 1, 5]
// 初始入栈 (3, -inf) -> 弹出 3: ans=1, mx=3, 压入 (4, 3), (1, 3)
// 弹出 (1, 3): 1<3, 压入 (3, 3) -> 弹出 (3, 3): ans=2
// 弹出 (4, 3): ans=3, mx=4, 压入 (5, 4), (1, 4) -> 最终 ans=4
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
    public int goodNodes(TreeNode root) {
        int ans = 0;
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<Integer> limits = new ArrayDeque<>();
        if (root != null) {
            // 使用双栈同步维护待访问节点及其路径最大值
            nodes.push(root);
            limits.push(-100000);
        }
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            int mx = limits.pop();
            // 当前节点值不小于 mx，计数并更新路径最大值
            if (mx <= node.val) {
                ++ans;
                mx = node.val;
            }
            // 将非空右、左子节点及更新后的 mx 压栈
            if (node.right != null) {
                nodes.push(node.right);
                limits.push(mx);
            }
            if (node.left != null) {
                nodes.push(node.left);
                limits.push(mx);
            }
        }
        return ans;
    }
}
