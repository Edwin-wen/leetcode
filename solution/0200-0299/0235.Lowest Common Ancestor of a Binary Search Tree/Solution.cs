// ============================================================================
// 235. 二叉搜索树的最近公共祖先 - 方法一：迭代
//
// 【算法思路】
// 利用二叉搜索树（BST）左子树值小于根、右子树值大于根的有序性，可以沿着树从根直接向下定位最近公共祖先（LCA）。
// 在当前节点 root 处：若 root.val 严格小于 p 和 q 的较小值，说明 p、q 均位于右子树，令 root = root.right；若 root.val 严格大于 p 和 q 的较大值，说明 p、q 均位于左子树，令 root = root.left；否则说明 p、q 分居两侧（或其中一个正是 root 本身），当前 root 即为分岔点即 LCA。
//
// 【图示推演】
// 以 BST root=[6,2,8,0,4,7,9,null,null,3,5]，查找 p=2, q=4 为例：
//         6
//        ╱ ╲
//       2   8     1. root=6 > max(2,4)=4 => 往左走 root=2
//      ╱ ╲        2. root=2 既不小于 min(2,4) 也不大于 max(2,4)
//     0   4       => 停止！p 与 q 在此处分岔/重合，返回 2。
//        ╱ ╲
//       3   5
//
// 【复杂度分析】
// 时间复杂度：O(H)，其中 H 为树高（最坏链状树时为 O(n)，平衡时为 O(log n)），每步严格向下一层。
// 空间复杂度：O(1)，纯迭代指针移动，无需递归栈。
// ============================================================================

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     public int val;
 *     public TreeNode left;
 *     public TreeNode right;
 *     public TreeNode(int x) { val = x; }
 * }
 */

public class Solution {
    public TreeNode LowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        while (true) {
            // 当前节点小于 p、q 的最小值时，公共祖先必在右子树
            if (root.val < Math.Min(p.val, q.val)) {
                root = root.right;
            // 当前节点大于 p、q 的最大值时，公共祖先必在左子树
            } else if (root.val > Math.Max(p.val, q.val)) {
                root = root.left;
            } else {
                // 无法继续向同侧下沉，当前 root 即为最近公共祖先
                return root;
            }
        }
    }
}
