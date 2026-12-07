// clang-format off
// ============================================================================
// 889. 从前序与后序遍历序列构造二叉树 - 方法二：递归（起点与长度表示）
//
// 【题目描述】
// 给定两个整数数组，preorder 和 postorder ，其中 preorder 是一个具有 无重复 值的二叉树的前序遍历，postorder 是同一棵树的后序遍历，重构并返回二叉树。
//
// 如果存在多个答案，您可以返回其中 任何 一个。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：preorder = [1,2,4,5,3,6,7], postorder = [4,5,2,6,7,3,1]
// 输出：[1,2,3,4,5,6,7]
//
// 示例 2:
//
// 输入: preorder = [1], postorder = [1]
// 输出: [1]
//
// 提示：
//
// - 1 <= preorder.length <= 30
//
// - 1 <= preorder[i] <= preorder.length
//
// - preorder 中所有值都 不同
//
// - postorder.length == preorder.length
//
// - 1 <= postorder[i] <= postorder.length
//
// - postorder 中所有值都 不同
//
// - 保证 preorder 和 postorder 是同一棵二叉树的前序遍历和后序遍历
//
// 【算法思路】
// 与方法一核心分治思想相同，但改用三参数 dfs(i, j, n) 表示从前序下标 i、后序下标 j 开始的长度为 n 的子树区间。
// 同样先预处理后序遍历中各节点值的下标映射；若 n == 0 返回空结点，若 n == 1 直接返回单结点。
// 当 n > 1 时，以 preorder[i + 1] 作为左子树根结点，在后序中查得其位置 k，算出左子树大小 m = k - j + 1，右子树长度为 n - m - 1。
//
// 【图示推演】
// 以 preorder = [1, 2, 4, 5, 3, 6, 7], postorder = [4, 5, 2, 6, 7, 3, 1] 为例，初始 dfs(0, 0, 7)：
// 根 = preorder[0] = 1，左子根 = preorder[1] = 2（在 postorder 下标 k = 2）
// 左子树长度 m = 2 - 0 + 1 = 3  ==> 左子树 dfs(1, 0, 3)
// 右子树长度 7 - 3 - 1 = 3      ==> 右子树 dfs(4, 3, 3)
//         1
//       ╱   ╲
//      2     3
//     ╱ ╲   ╱ ╲
//    4   5 6   7
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树结点总数。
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
    private Map<Integer, Integer> pos = new HashMap<>();
    private int[] preorder;

    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        this.preorder = preorder;
        // 建立后序遍历值到索引的映射表
        for (int i = 0; i < postorder.length; ++i) {
            pos.put(postorder[i], i);
        }
        return dfs(0, 0, preorder.length);
    }

    private TreeNode dfs(int i, int j, int n) {
        // 结点个数非正时返回 null
        if (n <= 0) {
            return null;
        }
        // 当前区间第一个前序元素即为根结点
        TreeNode root = new TreeNode(preorder[i]);
        if (n == 1) {
            return root;
        }
        // 计算左子根在后序的位置 k 及左子树结点数 m
        int k = pos.get(preorder[i + 1]);
        int m = k - j + 1;
        // 传入各自起点和结点数递归构造左右子树
        root.left = dfs(i + 1, j, m);
        root.right = dfs(i + m + 1, k + 1, n - m - 1);
        return root;
    }
}