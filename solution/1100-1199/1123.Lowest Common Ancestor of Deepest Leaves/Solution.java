// clang-format off
// ============================================================================
// 1123. 最深叶节点的最近公共祖先 - 方法一：DFS
// 【题目描述】
// 给你一个有根节点 root 的二叉树，返回它 最深的叶节点的最近公共祖先 。
//
// 回想一下：
//
// - 叶节点 是二叉树中没有子节点的节点
//
// - 树的根节点的 深度 为 0，如果某一节点的深度为 d，那它的子节点的深度就是 d+1
//
// - 如果我们假定 A 是一组节点 S 的 最近公共祖先，S 中的每个节点都在以 A 为根节点的子树中，且 A 的深度达到此条件下可能的最大值。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,5,1,6,2,0,8,null,null,7,4]
// 输出：[2,7,4]
// 解释：我们返回值为 2 的节点，在图中用黄色标记。
// 在图中用蓝色标记的是树的最深的节点。
// 注意，节点 6、0 和 8 也是叶节点，但是它们的深度是 2 ，而节点 7 和 4 的深度是 3 。
//
// 示例 2：
//
// 输入：root = [1]
// 输出：[1]
// 解释：根节点是树中最深的节点，它是它本身的最近公共祖先。
//
// 示例 3：
//
// 输入：root = [0,1,3,null,2]
// 输出：[2]
// 解释：树中最深的叶节点是 2 ，最近公共祖先是它自己。
//
// 提示：
//
// - 树中的节点数将在 [1, 1000] 的范围内。
//
// - 0 <= Node.val <= 1000
//
// - 每个节点的值都是 独一无二 的。
//
// 注意：本题与力扣 865 重复：https://leetcode.cn/problems/smallest-subtree-with-all-the-deepest-nodes/
//
// 【算法思路】
// 设计后序遍历函数 dfs(root)，返回二元组 (lca, depth)：分别表示以 root 为根的子树中最深叶节点的最近公共祖先，以及该子树的最大深度。
// 递归得到左右子树结果 (l, d1) 与 (r, d2)：若 d1 > d2 则最深叶全在左子树，返回 (l, d1+1)；若 d1 < d2 则全在右子树，返回 (r, d2+1)；若 d1 == d2 说明左右最深叶等深，当前节点 root 即为它们的最近公共祖先，返回 (root, d1+1)。
// 【图示推演】
// 示例：root = [3,5,1,6,2,0,8,null,null,7,4]
//         3
//       ╱   ╲
//      5     1
//     ╱ ╲   ╱ ╲
//    6   2 0   8
//       ╱ ╲
//      7   4
// dfs(2) -> 左右深度均 1 -> 返回 (2, 2); dfs(5) -> 右深(2)>左深(1) -> 返回 (2, 3)
// dfs(1) -> 左右深度均 1 -> 返回 (1, 2); dfs(3) -> 左深(3)>右深(2) -> 返回 (2, 4)
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点访问一次。
// 空间复杂度：O(n)，最坏情况下递归调用栈深度为 n。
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
    public TreeNode lcaDeepestLeaves(TreeNode root) {
        return dfs(root).getKey();
    }

    private Pair<TreeNode, Integer> dfs(TreeNode root) {
        if (root == null) {
            return new Pair<>(null, 0);
        }
        // 后序递归获取左右子树结果
        Pair<TreeNode, Integer> l = dfs(root.left);
        Pair<TreeNode, Integer> r = dfs(root.right);
        int d1 = l.getValue(), d2 = r.getValue();
        // 左子树更深，返回左子树 LCA 且深度加 1
        if (d1 > d2) {
            return new Pair<>(l.getKey(), d1 + 1);
        }
        // 右子树更深，返回右子树 LCA 且深度加 1
        if (d1 < d2) {
            return new Pair<>(r.getKey(), d2 + 1);
        }
        // 左右深度相等，当前节点即为 LCA
        return new Pair<>(root, d1 + 1);
    }
}