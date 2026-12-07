// clang-format off
// ============================================================================
// 513. 找树左下角的值 - 方法二：深度优先搜索（DFS）
//
// 【题目描述】
// 给定一个二叉树的 根节点 root。
//
// 请找出该二叉树的 最底层 最左边 节点的值。
//
// 示例 1:
//
// [图示见题面]
//
// 输入：root = [2,1,3]
// 输出：1
// 解释：最后一行是 [1, 3]，因此最左边的值是 1。
//
// 示例 2:
//
// [图示见题面]
//
// 输入：[1,2,3,4,null,5,6,null,null,7]
// 输出：7
// 解释：最后一层只有节点 7。
//
// 提示:
//
// - 二叉树的节点个数的范围是 [1, 10^4]
//
// - -2^31 <= Node.val <= 2^31 - 1
//
// 【算法思路】
// 采用先左后右的遍历顺序递归整棵树，并携带当前深度 curr（根为 1）以及全局最大深度 mx。
// 由于同深度下最左侧节点总是最先被访问到，因此仅当 curr 严格大于 mx（首次抵达更深的一层）时更新 mx 与答案 ans。
//
// 【图示推演】
// 先左后右遍历 [2, 1, 3]：
// 访问 2 (curr=1)：1 > mx(0) -> mx=1, ans=2
// 访问 1 (curr=2)：2 > mx(1) -> mx=2, ans=1
// 访问 3 (curr=2)：2 == mx(2) 不更新 -> 最终返回 1
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(h)（递归栈深度，最坏 O(n)）。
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
    private int ans = 0;
    private int mx = 0;

    public int findBottomLeftValue(TreeNode root) {
        // 从根节点和深度 1 启动递归遍历
        dfs(root, 1);
        return ans;
    }

    private void dfs(TreeNode root, int curr) {
        if (root == null) {
            return;
        }
        // 先遍历左子树再遍历右子树
        dfs(root.left, curr + 1);
        dfs(root.right, curr + 1);
        // 只有抵达更深一层（mx < curr）时才更新最左值
        if (mx < curr) {
            mx = curr;
            ans = root.val;
        }
    }
}