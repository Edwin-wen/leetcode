// clang-format off
// ============================================================================
// 3902. 二叉树的 Z 字形层级和 - 方法一：BFS
// 【题目描述】
// 给定一棵 二叉树 的根节点 root。
//
// 按 Z 字形模式逐层遍历树：
//
// - 在 奇数 层（下标从 1 开始）中，从左到右 遍历节点。
//
// - 在 偶数 层，从右到左 遍历节点。
//
// 在指定方向遍历某一层时，按顺序处理节点，并立即在第一个违反条件的节点前 停止：
//
// - 在 奇数 层：该节点没有 左 子节点。
//
// - 在 偶数 层：该节点没有 右 子节点。
//
// 只有在此停止条件之前的节点对层级和有贡献。
//
// 返回一个整数数组 ans，其中 ans[i] 是在第 i + 1 层处理的节点值之 和。
//
// 示例 1：
//
// 输入：root = [5,2,8,1,null,9,6]
//
// 输出：[5,8,0]
//
// 解释：
//
// [图示见题面]
//
// - 在第 1 层，从左往右处理节点。节点 5 被包含，因此 ans[0] = 5。
//
// - 在第 2 层，从右往左处理节点。节点 8 被包含，但节点 2 缺少一个右儿子，所以处理中断，因此 ans[1] = 8。
//
// - 在第 3 层，从左往右处理节点。第一个节点 1 缺少一个左儿子，因此没有节点被包含，因此 ans[2] = 0。
//
// - 因此，ans = [5, 8, 0]。
//
// 示例 2：
//
// 输入：root = [1,2,3,4,5,null,7]
//
// 输出：[1,5,0]
//
// 解释：
//
// [图示见题面]
//
// - 在第 1 层，从左往右处理节点。节点 1 被包含，因此 ans[0] = 1。
//
// - 在第 2 层，从右往左处理节点。节点 3 和 2 被包含，因为它们都有右儿子，因此 ans[1] = 3 + 2 = 5。
//
// - 在第 3 层，从左到右进行处理节点。第一个节点 4 没有左子节点，因此不包含任何节点，因此 ans[2] = 0。
//
// - 因此，ans = [1, 5, 0].
//
// 提示：
//
// - 树中的节点数范围为 [1, 10^5]。
//
// - -10^5 <= Node.val <= 10^5
//
// 【算法思路】
// 按层进行广度优先搜索（BFS），用队列 q 维护当前层节点，用布尔变量 left 标记当前层方向（奇数层从左到右，偶数层从右到左）。
// 每层先将所有节点的左右子节点依次收集到下一层队列 nq，再按 left 指示的方向扫描本层节点：检查对应方向的子节点是否存在，一旦缺失则立即停止累加，将本层和加入答案并翻转方向。
// 【图示推演】
// 以 root = [5,2,8,1,null,9,6] 为例：
// 第 1 层 (left=true) ：q=[5]       -> 检查 5.left=2 存在 -> s=5，ans=[5]
// 第 2 层 (left=false)：q=[2,8]     -> 从右到左：8.right=6(s=8)，2.right=null 中断 -> ans=[5,8]
// 第 3 层 (left=true) ：q=[1,9,6]   -> 从左到右：1.left=null 中断 -> s=0，ans=[5,8,0]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点入队并被扫描常数次。
// 空间复杂度：O(n)，队列 q 和 nq 最多存储一层的节点。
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
    public List<Long> zigzagLevelSum(TreeNode root) {
        List<Long> ans = new ArrayList<>();
        List<TreeNode> q = new ArrayList<>();
        q.add(root);
        // left 标记当前层是否从左到右遍历（奇数层为 true）
        boolean left = true;
        while (!q.isEmpty()) {
            List<TreeNode> nq = new ArrayList<>();
            // 先按从左到右顺序收集下一层所有非空子节点
            for (TreeNode node : q) {
                if (node.left != null) {
                    nq.add(node.left);
                }
                if (node.right != null) {
                    nq.add(node.right);
                }
            }
            int m = q.size();
            long s = 0;
            for (int i = 0; i < m; i++) {
                // 根据方向决定从左端还是右端取节点及待检查的子节点
                TreeNode node = left ? q.get(i) : q.get(m - i - 1);
                TreeNode child = left ? node.left : node.right;
                // 遇到缺少对应子节点的节点时立即中断本层累加
                if (child == null) {
                    break;
                }
                s += node.val;
            }
            ans.add(s);
            // 翻转下一层方向并推进到下一层队列
            left = !left;
            q = nq;
        }
        return ans;
    }
}
