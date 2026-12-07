// clang-format off
// ============================================================================
// 99. 恢复二叉搜索树：中序遍历
//
// 【题目描述】
// 给你二叉搜索树的根节点 root ，该树中的 恰好 两个节点的值被错误地交换。请在不改变其结构的情况下，恢复这棵树 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,3,null,null,2]
// 输出：[3,1,null,null,2]
// 解释：3 不能是 1 的左孩子，因为 3 > 1 。交换 1 和 3 使二叉搜索树有效。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [3,1,4,null,null,2]
// 输出：[2,1,4,null,null,3]
// 解释：2 不能在 3 的右子树中，因为 2 < 3 。交换 2 和 3 使二叉搜索树有效。
//
// 提示：
//
// - 树上节点的数目在范围 [2, 1000] 内
//
// - -2^31 <= Node.val <= 2^31 - 1
//
// 进阶：使用 O(n) 空间复杂度的解法很容易实现。你能想出一个只使用 O(1) 空间的解决方案吗？
//
// 【算法思路】
// 正常 BST 的中序遍历序列应严格升序。当恰好有两个节点被错误交换时，中序序列中会出现 1 处或 2 处「前大后小」的逆序对（prev.val > root.val）：
// - 若被交换节点在中序中相邻，只会出现 1 处逆序对，两个错误节点正是该处的 prev 和 root；
// - 若不相邻，会出现 2 处逆序对，第一个错误节点是第一处逆序对的 prev（较大者），第二个错误节点是第二处逆序对的 root（较小者）。
// 因此中序遍历时用 first 仅记录首次逆序的 prev，用 second 持续更新为每次逆序的 root，遍历结束后交换 first 与 second 的节点值即可。
//
// 【图示推演】
// 示例 1（不相邻交换）：正确序列 [1, 2, 3, 4] 交换 1 和 4 -> [4, 2, 3, 1]
//   逆序1: 4 > 2 -> first = 4, second = 2
//   逆序2: 3 > 1 -> first 不变(4), second 更新为 1
//   交换 first(4) 与 second(1) -> 恢复 [1, 2, 3, 4]
// 示例 2（相邻交换）：[1, 3, 2] 仅 1 处逆序 3 > 2 -> first=3, second=2，交换即恢复
//
// 【复杂度分析】
// 时间复杂度：O(n)，完整中序遍历一次；空间复杂度：O(n)，递归调用栈空间。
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
    private TreeNode prev;
    private TreeNode first;
    private TreeNode second;

    public void recoverTree(TreeNode root) {
        dfs(root);
        int t = first.val;
        first.val = second.val;
        second.val = t;
    }

    private void dfs(TreeNode root) {
        if (root == null) {
            return;
        }
        dfs(root.left);
        // 若中序前驱值大于当前节点值，说明命中错误交换引发的逆序
        if (prev != null && prev.val > root.val) {
            // first 只记录第一次逆序时的 prev
            if (first == null) {
                first = prev;
            }
            // second 每次逆序均更新为 root，最终指向第二个错误节点
            second = root;
        }
        prev = root;
        dfs(root.right);
    }
}