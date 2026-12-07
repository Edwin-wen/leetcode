// clang-format off
// ============================================================================
// 199. 二叉树的右视图 - 方法二：DFS（根 -> 右 -> 左）
//
// 【题目描述】
// 给定一个二叉树的 根节点 root，想象自己站在它的右侧，按照从顶部到底部的顺序，返回从右侧所能看到的节点值。
//
// 示例 1：
//
// 输入：root = [1,2,3,null,5,null,4]
//
// 输出：[1,3,4]
//
// 解释：
//
// [图示见题面]
//
// 示例 2：
//
// 输入：root = [1,2,3,4,null,null,null,5]
//
// 输出：[1,3,4,5]
//
// 解释：
//
// [图示见题面]
//
// 示例 3：
//
// 输入：root = [1,null,3]
//
// 输出：[1,3]
//
// 示例 4：
//
// 输入：root = []
//
// 输出：[]
//
// 提示:
//
// - 二叉树的节点个数的范围是 [0,100]
//
// - -100 <= Node.val <= 100
//
// 【算法思路】
// 采用「根 -> 右子树 -> 左子树」的先右后左深度优先遍历，并携带当前深度 depth（根节点 depth = 0）。
// 由于同一深度的节点总是右半侧先于左半侧被访问，当且仅当首次抵达深度 depth 时（此时恰好满足 ans.size() == depth），当前节点必为该层最右节点。
// 此时将其值加入 ans，同一深度后续访问到的左侧节点因 ans.size() > depth 而自动跳过。
//
// 【图示推演】
// 示例：root = [1, 2, 3, null, 5, null, 4]
// 访问 1 (d=0): len=0 == 0 -> ans=[1]
//   先右访问 3 (d=1): len=1 == 1 -> ans=[1, 3]
//     先右访问 4 (d=2): len=2 == 2 -> ans=[1, 3, 4]
//   回溯再左访问 2 (d=1): len=3 != 1（跳过）-> 访问 5 (d=2): len=3 != 2（跳过）
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅访问一次（n 为节点数）。
// - 空间复杂度：O(h)，递归调用栈深度等于树高 h，最坏退化为链时为 O(n)。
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

    public List<Integer> rightSideView(TreeNode root) {
        dfs(root, 0);
        return ans;
    }

    private void dfs(TreeNode root, int depth) {
        if (root == null) {
            return;
        }
        // 深度等于结果列表长度表明是该层第一次被访问，直接录入答案
        if (ans.size() == depth) {
            ans.add(root.val);
        }
        // 优先遍历右子树以最先触达每层最右节点
        dfs(root.right, depth + 1);
        // 随后遍历左子树处理更深层次露出的节点
        dfs(root.left, depth + 1);
    }
}
