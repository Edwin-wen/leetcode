// clang-format off
// ============================================================================
// 865. 具有所有最深节点的最小子树 - 方法一：递归（后序遍历）
// 【算法思路】
// 包含全树所有最深节点的最小子树，等价于所有最深叶子节点的最近公共祖先。
// 设计后序递归函数 dfs(root)，同时向上返回二元组 (包含当前子树最深节点的最小子树根, 当前子树最大深度)。
// 若左子树深度 ld > 右子树深度 rd，最深节点全在左子树，返回 (l, ld + 1)；若 ld < rd 则全在右子树，返回 (r, rd + 1)；若 ld == rd 说明左右两棵子树拥有相同最大深度，当前 root 即为最近公共祖先，返回 (root, ld + 1)。
//
// 【图示推演】
// 树: 3 ─> (5 ─> (6, 2 ─> (7, 4)), 1 ─> (0, 8))
// dfs(7)=(7,1), dfs(4)=(4,1) ─> dfs(2): ld=1==rd=1 ─> 返回 (2, 2)
// dfs(6)=(6,1) ─> dfs(5): ld=1 < rd=2 ─> 返回 (2, 3)
// dfs(1): 左右深度均为 1 ─> 返回 (1, 2)
// dfs(3): 左深 3 > 右深 2 ─> 返回 (2, 4), 最终答案节点 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，一次后序遍历访问每个节点一次。
// 空间复杂度：O(n)，递归栈空间最坏为树高 O(n)。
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
    public TreeNode subtreeWithAllDeepest(TreeNode root) {
        return dfs(root).getKey();
    }

    private Pair<TreeNode, Integer> dfs(TreeNode root) {
        if (root == null) {
            return new Pair<>(null, 0);
        }
        // 分别递归求取左右子树的 (候选根, 最大深度)
        var l = dfs(root.left);
        var r = dfs(root.right);
        int ld = l.getValue(), rd = r.getValue();
        // 左侧深度更大则答案在左子树，右侧更大则在右子树
        if (ld > rd) {
            return new Pair<>(l.getKey(), ld + 1);
        }
        if (ld < rd) {
            return new Pair<>(r.getKey(), rd + 1);
        }
        // 左右等深说明当前 root 同时包含两侧最深节点
        return new Pair<>(root, ld + 1);
    }
}
