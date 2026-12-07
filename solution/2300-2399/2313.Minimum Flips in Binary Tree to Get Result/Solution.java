// clang-format off
// ============================================================================
// 2313. 二叉树中得到结果所需的最少翻转次数 - 方法一：树形 DP + 分情况讨论
// 【题目描述】
// 给定二叉树的根 root，具有以下属性:
//
// - 叶节点 的值为 0 或 1，分别表示 false 和 true。
//
// - 非叶节点的值为 2、3、4、5，分别表示布尔运算 OR, AND, XOR, NOT。
//
// 您还将得到一个布尔型 result，这是 root 节点的期望 评价 结果。
//
// 对节点的评价计算如下:
//
// - 如果节点是叶节点，则评价是节点的 值，即 true 或 false.
//
// - 否则, 将其值的布尔运算应用于子节点的 评价，该节点的 评价 即为布尔运算后的结果。
//
// 在一个操作中，您可以 翻转 一个叶节点，这将导致一个 false 节点变为 true 节点，一个 true 节点变为 false 节点。
//
// 返回需要执行的最小操作数，以使 root 的评价得到 result。可以证明，总有办法达到 result。
//
// 叶节点 是没有子节点的节点。
//
// 注意: NOT 节点只有左孩子或只有右孩子，但其他非叶节点同时拥有左孩子和右孩子。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: root = [3,5,4,2,null,1,1,1,0], result = true
// 输出: 2
// 解释:
// 可以证明，至少需要翻转 2 个节点才能使树的 root 评价为 true。上面的图显示了实现这一目标的一种方法。
//
// 示例 2:
//
// 输入: root = [0], result = false
// 输出: 0
// 解释:
// 树的 root 的评价已经为 false，所以 0 个节点必须翻转。
//
// 提示:
//
// - 树中的节点数在 [1, 10^5] 范围内。
//
// - 0 <= Node.val <= 5
//
// - OR, AND, XOR 节点有 2 个子节点。
//
// - NOT 只有一个 1 子节点。
//
// - 叶节点的值为 0 或 1.
//
// - 非叶节点的值为2, 3, 4, 5.
//
// 【算法思路】
// 定义 dfs(root) 返回二元组 (a, b)，分别表示使以 root 为根的子树求值为 false(0) 与 true(1) 所需的最少叶子翻转次数。
// 空节点返回 (+inf, +inf)（方便 NOT 节点仅有一侧子节点时直接取 min）；叶节点 x ∈ {0,1} 返回 (x, x^1)。
// 对于内部运算节点（2=OR, 3=AND, 4=XOR, 5=NOT），先递归求左右子树的二元组，再按真值表组合得到当前节点的 (a, b)。
// 【图示推演】
// 示例: OR(2) 节点，左叶 1 -> (1, 0)，右叶 0 -> (0, 1)
//   使 OR 为 false: 需左右均为 false => a = l0 + r0 = 1 + 0 = 1
//   使 OR 为 true : 至少一侧为 true  => b = min(1+1, 0+0, 0+1) = 0
// 自底向上合并至根节点，按 result 取 a(false) 或 b(true)
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被后序遍历访问一次。
// 空间复杂度：O(h)，h 为二叉树高度，最坏 O(n) 为递归栈空间。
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
    public int minimumFlips(TreeNode root, boolean result) {
        return dfs(root)[result ? 1 : 0];
    }

    private int[] dfs(TreeNode root) {
        if (root == null) {
            return new int[] {1 << 30, 1 << 30};
        }
        int x = root.val;
        if (x < 2) {
            // 叶节点：变成 0 需 x 次，变成 1 需 x^1 次
            return new int[] {x, x ^ 1};
        }
        var l = dfs(root.left);
        var r = dfs(root.right);
        int a = 0, b = 0;
        if (x == 2) {
            // OR(2) 节点按真值表合并左右子树代价
            a = l[0] + r[0];
            b = Math.min(l[0] + r[1], Math.min(l[1] + r[0], l[1] + r[1]));
        } else if (x == 3) {
            // AND(3) 节点按真值表合并左右子树代价
            a = Math.min(l[0] + r[0], Math.min(l[0] + r[1], l[1] + r[0]));
            b = l[1] + r[1];
        } else if (x == 4) {
            a = Math.min(l[0] + r[0], l[1] + r[1]);
            b = Math.min(l[0] + r[1], l[1] + r[0]);
        } else {
            // NOT(5) 节点利用空侧 +inf 直接取非空子树反向代价
            a = Math.min(l[1], r[1]);
            b = Math.min(l[0], r[0]);
        }
        return new int[] {a, b};
    }
}