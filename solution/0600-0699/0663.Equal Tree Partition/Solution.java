// clang-format off
// ============================================================================
// 663. 均匀树划分 - 方法一：后序遍历求子树和
//
// 【题目描述】
// 给你一棵二叉树的根节点 root，如果你可以通过去掉原始树上的一条边将树分成两棵节点值之和相等的子树，则返回 true。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [5,10,10,null,null,2,3]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,2,10,null,null,2,20]
// 输出：false
// 解释：在树上移除一条边无法将树分成两棵节点值之和相等的子树。
//
// 提示：
//
// - 树中节点数目在 [1, 10^4] 范围内。
//
// - -10^5 <= Node.val <= 10^5
//
// 【算法思路】
// 如果删去树中的一条边可以将原树分成节点值之和相等的两部分，设整棵树的节点值总和为 s，那么这两部分的节点和必须各为 s / 2（因此若 s 为奇数，必然无解）。
// 通过一次后序遍历求出以每个节点为根的子树之和，并依次记录在列表 seen 中；由于整棵树的根节点最后才完成递归返回，seen 的最后一个元素恰好就是整棵树的总和 s。
// 关键细节：当 s == 0 时，整棵树总和也等于 s / 2 = 0，但不能在整棵树根上方「砍掉」一条不存在的边，因此必须先弹出 seen 末尾代表整棵树的总和 s，再判断剩余真子树的和中是否存在 s / 2。
//
// 【图示推演】
// 示例：root = [5, 10, 10, null, null, 2, 3]
// 后序收集子树和：10(左) -> 2 -> 3 -> 15(右子树 10+2+3) -> 30(整树 5+10+15)
// seen = [10, 2, 3, 15, 30], 总和 s = 30 (偶数, s/2 = 15)
// 弹出末尾 30 得 seen = [10, 2, 3, 15]，其中包含 15 -> 切断右子树边即可，返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为二叉树节点数，后序遍历与线性查找均耗时 O(n)。
// - 空间复杂度：O(n)，列表 seen 存储 n 个子树和，递归栈深度最坏为 O(n)。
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
    private List<Integer> seen;

    public boolean checkEqualTree(TreeNode root) {
        seen = new ArrayList<>();
        int s = sum(root);
        // 总和为奇数则无解（注意负数取模也可能非零，故用 != 0）
        if (s % 2 != 0) {
            return false;
        }
        // 移除列表末尾的整树和，避免 s == 0 时产生误判
        seen.remove(seen.size() - 1);
        // 判断是否存在某棵真子树之和等于 s / 2
        return seen.contains(s / 2);
    }

    private int sum(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int l = sum(root.left);
        int r = sum(root.right);
        int s = l + r + root.val;
        seen.add(s);
        return s;
    }
}