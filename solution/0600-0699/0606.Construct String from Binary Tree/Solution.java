// clang-format off
// ============================================================================
// 606. 根据二叉树创建字符串 - 方法一：递归前序遍历
//
// 【算法思路】
// 按前序遍历构造带括号的字符串，根据左右子树的空缺情况分四类处理：
// 1. 空节点返回空串；2. 叶子节点只返回节点值；3. 仅右子树为空时，只需用括号包裹左子树；4. 否则无论左子树是否为空，均先写括号包左子树，再写括号包右子树（左空右非空时自然保留 ()）。
//
// 【图示推演】
// 示例 root = [1, 2, 3, null, 4]:
//       1
//      ╱ ╲
//     2   3
//      ╲
//       4
//   dfs(4) = 「4」
//   dfs(2) = 「2() (4)」 -> 「2()(4)」 (左空右非空保留空括号)
//   dfs(3) = 「3」
//   dfs(1) = 「1(2()(4))(3)」
//
// 【复杂度分析】
// 时间复杂度 O(n)（若每次拼接产生新串最坏 O(n^2)，使用可变缓冲写入为 O(n)），空间复杂度 O(n)，其中 n 为节点数。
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
    public String tree2str(TreeNode root) {
        // 空节点返回空串
        if (root == null) {
            return "";
        }
        // 左右均空时直接返回节点值字符串
        if (root.left == null && root.right == null) {
            return root.val + "";
        }
        // 仅右子树为空时只需输出左子树括号
        if (root.right == null) {
            return root.val + "(" + tree2str(root.left) + ")";
        }
        // 存在右子树时左右均加括号，左空时生成 () 占位
        return root.val + "(" + tree2str(root.left) + ")(" + tree2str(root.right) + ")";
    }
}