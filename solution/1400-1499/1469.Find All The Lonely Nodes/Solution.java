// clang-format off
// ============================================================================
// 1469. 寻找所有的独生节点 - 方法一：DFS
// 【算法思路】
// 独生节点是其父节点的唯一子节点。在 DFS 遍历二叉树时，对每个非空且非叶子的节点检查其左右孩子。
// 若左孩子为空则右孩子为独生节点，若右孩子为空则左孩子为独生节点，将其值加入答案后继续递归遍历左右子树。
// 【图示推演】
// root = [1, 2, 3, null, 4]
// 访问 1: 左右孩子 2、3 均非空 -> 无独生节点
// 访问 2: 左空右为 4 -> 记录独生节点 4; 访问 4: 左右均空(叶子) -> 返回
// 访问 3: 左右均空(叶子) -> 返回; 最终返回 [4]
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为二叉树节点数。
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

    public List<Integer> getLonelyNodes(TreeNode root) {
        dfs(root);
        return ans;
    }

    private void dfs(TreeNode root) {
        // 空节点或叶子节点（left == right 均为 null）直接返回
        if (root == null || (root.left == root.right)) {
            return;
        }
        if (root.left == null) {
            // 左子节点为空时，右子节点必为独生节点
            ans.add(root.right.val);
        }
        if (root.right == null) {
            // 右子节点为空时，左子节点必为独生节点
            ans.add(root.left.val);
        }
        dfs(root.left);
        dfs(root.right);
    }
}
