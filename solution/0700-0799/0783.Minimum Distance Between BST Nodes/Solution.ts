// ============================================================================
// 783. 二叉搜索树节点最小距离 - 方法一：中序遍历
//
// 【题目描述】
// 给你一个二叉搜索树的根节点 root ，返回 树中任意两不同节点值之间的最小差值 。
//
// 差值是一个正数，其数值等于两值之差的绝对值。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [4,2,6,1,3]
// 输出：1
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,0,48,null,null,12,49]
// 输出：1
//
// 提示：
//
// - 树中节点的数目范围是 [2, 100]
//
// - 0 <= Node.val <= 10^5
//
// 注意：本题与 530：https://leetcode.cn/problems/minimum-absolute-difference-in-bst/ 相同
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历序列是严格单调递增的，因此任意两节点值的最小绝对差必然出现在中序遍历的某两个相邻节点之间。
// 在递归中序遍历过程中维护前驱节点的值 pre（初始置为极小值 -inf）与当前最小差值 ans（初始置为极大值 inf）。
// 每次访问当前节点时，先递归左子树，然后用 root.val - pre 更新 ans 并更新 pre = root.val，最后递归右子树。
//
// 【图示推演】
// 示例：root = [4, 2, 6, 1, 3]
// 中序访问顺序：1 -> 2 -> 3 -> 4 -> 6
// 访问 1: pre=-inf -> pre=1
// 访问 2: ans=min(inf, 2-1)=1, pre=2
// 访问 3: ans=min(1, 3-2)=1, pre=3
// 访问 4: ans=min(1, 4-3)=1, pre=4 -> 最终返回 1
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为二叉搜索树节点总数，每个节点访问一次。
// - 空间复杂度：O(h)，递归栈深度为树高 h，最坏退化为链表时为 O(n)。
// ============================================================================

/**
 * Definition for a binary tree node.
 * class TreeNode {
 *     val: number
 *     left: TreeNode | null
 *     right: TreeNode | null
 *     constructor(val?: number, left?: TreeNode | null, right?: TreeNode | null) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.left = (left===undefined ? null : left)
 *         this.right = (right===undefined ? null : right)
 *     }
 * }
 */

function minDiffInBST(root: TreeNode | null): number {
    // 用 Infinity/-Infinity 初始化最小差值 ans 与前驱值 pre
    let [ans, pre] = [Infinity, -Infinity];
    const dfs = (root: TreeNode | null) => {
        if (!root) {
            return;
        }
        // 先递归左子树以获取更小节点
        dfs(root.left);
        // 更新当前节点与 pre 差值并刷新 pre，随后遍历右子树
        ans = Math.min(ans, root.val - pre);
        pre = root.val;
        dfs(root.right);
    };
    dfs(root);
    return ans;
}
