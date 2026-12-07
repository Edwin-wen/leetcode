// clang-format off
// ============================================================================
// 222. 完全二叉树的节点个数 - 方法二：二分查找（利用完全二叉树高度性质）
//
// 【题目描述】
// 给你一棵 完全二叉树 的根节点 root ，求出该树的节点个数。
//
// 完全二叉树 的定义如下：在完全二叉树中，除了最底层节点可能没填满外，其余每层节点数都达到最大值，并且最下面一层的节点都集中在该层最左边的若干位置。若最底层为第 h 层（从第 0 层开始），则该层包含 1~ 2^h 个节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5,6]
// 输出：6
//
// 示例 2：
//
// 输入：root = []
// 输出：0
//
// 示例 3：
//
// 输入：root = [1]
// 输出：1
//
// 提示：
//
// - 树中节点的数目范围是[0, 5 * 10^4]
//
// - 0 <= Node.val <= 5 * 10^4
//
// - 题目数据保证输入的树是 完全二叉树
//
// 进阶：遍历树来统计节点是一种时间复杂度为 O(n) 的简单解决方案。你可以设计一个更快的算法吗？
//
// 【算法思路】
// 完全二叉树除最底层外每层全满，且最底层节点集中在左侧。分别沿最左路径统计当前根的左子树高度 left 与右子树高度 right：
// 若 left == right，说明左子树必为满二叉树（最后一层已填满且落入右子树），左子树加根节点共 2^left 个节点，只需递归右子树；
// 若 left > right，说明右子树已退到底层且为少一层的满二叉树，右子树加根节点共 2^right 个节点，只需递归左子树。
//
// 【图示推演】
// 以 [1, 2, 3, 4, 5, 6] 为例：
//         1          left = depth(2) = 2 (路径 2->4)
//        ╱ ╲         right = depth(3) = 2 (路径 3->6)
//       2   3        left == right => 左子树满，贡献 1<<2 = 4，递归右子树(3)
//      ╱ ╲ ╱
//     4  5 6         对子树(3): left = depth(6) = 1, right = depth(null) = 0
//                    left > right => 右子树满(空)，贡献 1<<0 = 1，递归左子树(6)得 1
//   总节点数 = 4 + 1 + 1 = 6。
//
// 【复杂度分析】
// 时间复杂度：O((log n)^2)，每次递归沿最左链求高耗时 O(log n)，最多递归 O(log n) 层。
// 空间复杂度：O(log n)，递归调用栈的深度等于完全二叉树的高度。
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
    public int countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        // 分别获取左、右子树的最左深度
        int left = depth(root.left);
        int right = depth(root.right);
        if (left == right) {
            // left == right 时左子树已满，直接计算 2^left 并递归统计右子树
            return (1 << left) + countNodes(root.right);
        }
        // left > right 时右子树已满，直接计算 2^right 并递归统计左子树
        return (1 << right) + countNodes(root.left);
    }

    private int depth(TreeNode root) {
        int d = 0;
        // 利用完全二叉树性质，沿左孩子直达最底层即得子树高度
        for (; root != null; root = root.left) {
            ++d;
        }
        return d;
    }
}