// clang-format off
// ============================================================================
// 230. 二叉搜索树中第 K 小的元素 - 方法一：中序遍历
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历序列天然严格递增，因此中序遍历访问到的第 k 个节点即为整棵树第 k 小的元素。
// 使用显式栈模拟中序遍历：不断向左下压栈直至为空，每次弹栈访问节点时将 k 减 1，一旦 k == 0 立刻返回当前节点值，从而无需遍历完后续节点。
//
// 【图示推演】
// 以 BST root = [5, 3, 6, 2, 4, null, null, 1], k = 3 为例：
//   压左链入栈: [5, 3, 2, 1]
//   弹出 1 -> k=2 (右空)
//   弹出 2 -> k=1 (右空)
//   弹出 3 -> k=0 => 命中！直接返回 3（节点 4、5、6 无需访问）。
//
// 【复杂度分析】
// 时间复杂度：O(H + k)，其中 H 为树高（平衡时 O(log n)，最坏退化为 O(n)），先沿左链下探 H 步再弹出 k 个节点。
// 空间复杂度：O(H)，显式栈最多保存从根到叶路径上的 H 个节点。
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
    public int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> stk = new ArrayDeque<>();
        while (root != null || !stk.isEmpty()) {
            if (root != null) {
                // 沿左子链持续压栈，定位当前未访问区域的最左端
                stk.push(root);
                root = root.left;
            } else {
                root = stk.pop();
                // 出栈即对应中序访问顺序，第 k 次出栈即为第 k 小元素
                if (--k == 0) {
                    return root.val;
                }
                // 转向右子树继续模拟中序遍历
                root = root.right;
            }
        }
        return 0;
    }
}