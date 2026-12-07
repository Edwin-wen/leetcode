// clang-format off
// ============================================================================
// 872. 叶子相似的树 - 方法一：深度优先搜索（DFS）
//
// 【题目描述】
// 请考虑一棵二叉树上所有的叶子，这些叶子的值按从左到右的顺序排列形成一个 叶值序列 。
//
// [图示见题面]
//
// 举个例子，如上图所示，给定一棵叶值序列为 (6, 7, 4, 9, 8) 的树。
//
// 如果有两棵二叉树的叶值序列是相同，那么我们就认为它们是 叶相似 的。
//
// 如果给定的两个根结点分别为 root1 和 root2 的树是叶相似的，则返回 true；否则返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root1 = [3,5,1,6,2,9,8,null,null,7,4], root2 = [3,5,1,6,7,4,2,null,null,null,null,null,null,9,8]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root1 = [1,2,3], root2 = [1,3,2]
// 输出：false
//
// 提示：
//
// - 给定的两棵树结点数在 [1, 200] 范围内
//
// - 给定的两棵树上的值在 [0, 200] 范围内
//
// 【算法思路】
// 一棵树的叶值序列是按从左到右顺序排列的所有叶子节点值。对二叉树进行先左后右的深度优先搜索（DFS），即可天然按从左到右的顺序访问全部叶子。
// 分别对 root1 和 root2 执行 DFS，当某节点左右子节点均为空（即 root.left == root.right）时将其值加入列表，最后比较两个叶值序列是否完全相等。
//
// 【图示推演】
// 示例：root1 = [1, 2, 3], root2 = [1, 3, 2]
//     1              1
//    ╱ ╲            ╱ ╲
//   2   3          3   2
// DFS(root1) -> 叶值序列 l1 = [2, 3]
// DFS(root2) -> 叶值序列 l2 = [3, 2]
// l1 != l2 -> 返回 false
//
// 【复杂度分析】
// - 时间复杂度：O(n1 + n2)，其中 n1、n2 分别为两棵树的节点数，每个节点访问一次。
// - 空间复杂度：O(n1 + n2)，用于存储叶值序列及 DFS 递归栈。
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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();
        // 分别 DFS 收集两棵树的叶值序列
        dfs(root1, l1);
        dfs(root2, l2);
        return l1.equals(l2);
    }

    private void dfs(TreeNode root, List<Integer> nums) {
        // 左右子树引用相等即同时为 null，判定为叶子节点
        if (root.left == root.right) {
            nums.add(root.val);
            return;
        }
        // 先左后右递归，保证叶子按从左到右顺序加入列表
        if (root.left != null) {
            dfs(root.left, nums);
        }
        if (root.right != null) {
            dfs(root.right, nums);
        }
    }
}
