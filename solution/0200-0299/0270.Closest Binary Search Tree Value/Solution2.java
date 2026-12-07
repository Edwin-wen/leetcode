// clang-format off
// ============================================================================
// 270. 最接近的二叉搜索树值 - 方法二：BST 定向迭代
//
// 【题目描述】
// 给你二叉搜索树的根节点 root 和一个目标值 target ，请在该二叉搜索树中找到最接近目标值 target 的数值。如果有多个答案，返回最小的那个。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [4,2,5,1,3], target = 3.714286
// 输出：4
//
// 示例 2：
//
// 输入：root = [1], target = 4.428571
// 输出：1
//
// 提示：
//
// - 树中节点的数目在范围 [1, 10^4] 内
//
// - 0 <= Node.val <= 10^9
//
// - -10^9 <= target <= 10^9
//
// 【算法思路】
// 沿二叉搜索树根到叶子的单条搜索路径天然是尾递归结构，可以直接改写为 while 循环迭代。
// 从根节点出发，循环内更新与 target 差值更小（或差值相等且节点值更小）的候选 ans，并根据 target < root.val 决定向 root.left 或 root.right 移动，将空间复杂度降至 O(1)。
//
// 【图示推演】
// 以 root = [4, 2, 5, 1, 3], target = 3.714286 为例：
//   初始 ans=4, diff=+inf, root=4
//   步 1 (root=4): |4-3.714|=0.286 -> ans=4, diff=0.286; 3.714 < 4 => root=2
//   步 2 (root=2): |2-3.714|=1.714 -> 不更新; 3.714 >= 2 => root=3
//   步 3 (root=3): |3-3.714|=0.714 -> 不更新; 3.714 >= 3 => root=null 退出 => 返回 4
//
// 【复杂度分析】
// 时间复杂度：O(h)，仅沿一条从根向下的路径搜索，h 为树高。
// 空间复杂度：O(1)，无需递归栈。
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
    // 初始化候选答案及最小绝对差
    public int closestValue(TreeNode root, double target) {
        int ans = root.val;
        double diff = Double.MAX_VALUE;
        while (root != null) {
            // 计算当前节点与 target 的绝对差并在更优或并列更小时更新
            double nxt = Math.abs(root.val - target);
            if (nxt < diff || (nxt == diff && root.val < ans)) {
                diff = nxt;
                ans = root.val;
            }
            // 利用 BST 性质直接跳转到目标可能存在的子树
            root = target < root.val ? root.left : root.right;
        }
        return ans;
    }
}