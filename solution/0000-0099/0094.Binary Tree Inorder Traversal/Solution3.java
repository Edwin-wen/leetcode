// clang-format off
// ============================================================================
// 94. 二叉树的中序遍历 - 方法三：Morris 实现中序遍历
//
// 【题目描述】
// 给定一个二叉树的根节点 root ，返回 它的 中序 遍历 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,2,3]
// 输出：[1,3,2]
//
// 示例 2：
//
// 输入：root = []
// 输出：[]
//
// 示例 3：
//
// 输入：root = [1]
// 输出：[1]
//
// 提示：
//
// - 树中节点数目在范围 [0, 100] 内
//
// - -100 <= Node.val <= 100
//
// 进阶: 递归算法很简单，你可以通过迭代算法完成吗？
//
// 【算法思路】
// Morris 遍历利用二叉树中大量空闲的右指针（具体为当前节点左子树中最右节点 prev 的 right 指针）来记录回溯路径，从而在不使用栈的情况下实现 O(1) 额外空间中序遍历。
// 若 root 无左孩子，直接记录 root.val 并右移；若 root 有左孩子，先找到左子树的最右节点 prev：若 prev.right 为空，说明第一次来到 root，令 prev.right = root 建立临时线索后左移；若 prev.right == root，说明左子树已遍历完毕回到 root，记录 root.val、断开临时线索 prev.right = null 并转向 root.right。
//
// 【图示推演】
// 示例：root = [1, 2, 3]（1 的左子为 2，右子为 3）
// 1) root=1 有左子 2，找左子树最右节点 prev=2，建线索 2.right = 1，root 移至 2
// 2) root=2 无左子 -> 记录 [2]，沿线索回到 2.right = 1
// 3) root=1 再找 prev=2，发现 prev.right == 1 -> 记录 [2, 1]，拆线索 2.right = null，root 移至 3
// 4) root=3 无左子 -> 记录 [2, 1, 3]，结束
//
// 【复杂度分析】
// 时间复杂度：O(n)，每条边最多被向下和寻前驱各走过有限次；空间复杂度：O(1)，仅使用指针变量。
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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        while (root != null) {
            // 当前节点没有左子树，直接记录并走向右子树
            if (root.left == null) {
                ans.add(root.val);
                root = root.right;
            } else {
                TreeNode prev = root.left;
                // 定位左子树最右节点 prev，即 root 的中序前驱
                while (prev.right != null && prev.right != root) {
                    prev = prev.right;
                }
                if (prev.right == null) {
                    // 建立从前驱指回 root 的临时线索，然后下探左子树
                    prev.right = root;
                    root = root.left;
                } else {
                    ans.add(root.val);
                    // 线索已存在表明左子树已完成，记录 root 并断开线索转向右子树
                    prev.right = null;
                    root = root.right;
                }
            }
        }
        return ans;
    }
}