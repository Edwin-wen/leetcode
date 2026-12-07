// clang-format off
// ============================================================================
// 998. 最大二叉树 II - 方法一：递归
// 【题目描述】
// 最大树 定义：一棵树，并满足：其中每个节点的值都大于其子树中的任何其他值。
//
// 给你最大树的根节点 root 和一个整数 val 。
//
// 就像 之前的问题 那样，给定的树是利用 Construct(a) 例程从列表 a（root = Construct(a)）递归地构建的：
//
// - 如果 a 为空，返回 null 。
//
// - 否则，令 a[i] 作为 a 的最大元素。创建一个值为 a[i] 的根节点 root 。
//
// - root 的左子树将被构建为 Construct([a[0], a[1], ..., a[i - 1]]) 。
//
// - root 的右子树将被构建为 Construct([a[i + 1], a[i + 2], ..., a[a.length - 1]]) 。
//
// - 返回 root 。
//
// 请注意，题目没有直接给出 a ，只是给出一个根节点 root = Construct(a) 。
//
// 假设 b 是 a 的副本，并在末尾附加值 val。题目数据保证 b 中的值互不相同。
//
// 返回 Construct(b) 。
//
// 示例 1：
//
// [图示见题面][图示见题面]
//
// 输入：root = [4,1,3,null,null,2], val = 5
// 输出：[5,4,null,1,3,null,null,2]
// 解释：a = [1,4,2,3], b = [1,4,2,3,5]
//
// 示例 2：
//
// [图示见题面][图示见题面]
//
// 输入：root = [5,2,4,null,1], val = 3
// 输出：[5,2,4,null,1,null,3]
// 解释：a = [2,1,5,4], b = [2,1,5,4,3]
//
// 示例 3：
//
// [图示见题面][图示见题面]
//
// 输入：root = [5,2,3,null,1], val = 4
// 输出：[5,2,4,null,1,3]
// 解释：a = [2,1,5,3], b = [2,1,5,3,4]
//
// 提示：
//
// - 树中节点数目在范围 [1, 100] 内
//
// - 1 <= Node.val <= 100
//
// - 树中的所有值 互不相同
//
// - 1 <= val <= 100
//
// 【算法思路】
// 新元素 val 追加在原数组末尾，因此它一定位于所有原元素的右侧。若当前子树为空或 val > root.val，则 val 成为新的子树根，原 root 整体作为其左子树。
// 否则 val 小于当前根节点，只能被插入到 root 的右子树中，递归更新 root.right = insertIntoMaxTree(root.right, val) 并返回 root。
// 【图示推演】
// 示例：root = [5, 2, 4, null, 1]（数组 [2,1,5,4]）, val = 3
//   root=5 > 3 -> 递归进入右子树 (4)
//   root=4 > 3 -> 递归进入右子树 (null)
//   root=null  -> 创建新节点 3 返回并挂在 4 的右孩子处
// 【复杂度分析】
// 时间复杂度：O(h)，h 为树高（最坏 O(n)）。空间复杂度：O(h)，递归调用栈开销。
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
    public TreeNode insertIntoMaxTree(TreeNode root, int val) {
        // 若当前节点为空或 val 更大，新节点作为根、原树作为左子树
        if (root == null || root.val < val) {
            return new TreeNode(val, root, null);
        }
        // 否则递归插入右子树
        root.right = insertIntoMaxTree(root.right, val);
        // 返回当前根节点
        return root;
    }
}