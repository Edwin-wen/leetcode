// clang-format off
// ============================================================================
// 106. 从中序与后序遍历序列构造二叉树 - 方法一：哈希表 + 分治递归
//
// 【算法思路】
// 中序遍历的顺序为「左子树 -> 根 -> 右子树」，后序遍历为「左子树 -> 右子树 -> 根」。
// 1. 因节点值互不相同，先用哈希表 d 记录中序遍历每个值对应的下标；
// 2. 递归函数 dfs(i, j, n) 表示以 inorder[i..i+n-1] 和 postorder[j..j+n-1] 构造长度为 n 的子树：
//    - 后序区间末元素 v = postorder[j + n - 1] 为当前子树根节点，查表得其在中序中的位置 k = d[v]；
//    - 左子树节点数为 left_len = k - i，右子树节点数为 n - 1 - left_len；
//    - 递归构造左子树 dfs(i, j, k - i) 与右子树 dfs(k + 1, j + k - i, n - k + i - 1)。
//
// 【图示推演】
// 以 inorder = [9, 3, 15, 20, 7], postorder = [9, 15, 7, 20, 3] 为例：
// 根 v = postorder[4] = 3，在中序下标 k = 1：
//   inorder:   [9] | [3] | [15, 20, 7]   (左长 k-i = 1，右长 5-1-1 = 3)
//   postorder: [9] | [15, 7, 20] | [3]
//               ╱            ╲
//          左子树 [9]     右子树 [15,7,20] -> 根 20，左 15，右 7
//
// 【复杂度分析】
// 时间复杂度：O(n)，哈希映射与递归构建每个节点均为 O(1)；空间复杂度：O(n)，哈希表与递归栈开销。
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
    private Map<Integer, Integer> d = new HashMap<>();
    private int[] postorder;

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        this.postorder = postorder;
        int n = inorder.length;
        // 预处理中序值到数组下标的映射
        for (int i = 0; i < n; ++i) {
            d.put(inorder[i], i);
        }
        return dfs(0, 0, n);
    }

    private TreeNode dfs(int i, int j, int n) {
        if (n <= 0) {
            return null;
        }
        // 后序子区间末尾元素 postorder[j + n - 1] 为根节点
        int v = postorder[j + n - 1];
        int k = d.get(v);
        // 左子树节点数为 k - i，对应后序前 k - i 个元素
        TreeNode l = dfs(i, j, k - i);
        // 右子树起始于中序 k + 1、后序 j + k - i
        TreeNode r = dfs(k + 1, j + k - i, n - k + i - 1);
        return new TreeNode(v, l, r);
    }
}