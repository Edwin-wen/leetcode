// clang-format off
// ============================================================================
// 1430. 判断给定的序列是否是二叉树从根到叶的路径 - 方法一：DFS
// 【题目描述】
// 给定一个二叉树，我们称从根节点到任意叶节点的任意路径中的节点值所构成的序列为该二叉树的一个 “有效序列” 。检查一个给定的序列是否是给定二叉树的一个 “有效序列” 。
//
// 我们以整数数组 arr 的形式给出这个序列。从根节点到任意叶节点的任意路径中的节点值所构成的序列都是这个二叉树的 “有效序列” 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [0,1,0,0,1,0,null,null,1,0,0], arr = [0,1,0,1]
// 输出：true
// 解释：
// 路径 0 -> 1 -> 0 -> 1 是一个“有效序列”（图中的绿色节点）。
// 其他的“有效序列”是：
// 0 -> 1 -> 1 -> 0
// 0 -> 0 -> 0
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [0,1,0,0,1,0,null,null,1,0,0], arr = [0,0,1]
// 输出：false
// 解释：路径 0 -> 0 -> 1 不存在，所以这不是一个“序列”。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：root = [0,1,0,0,1,0,null,null,1,0,0], arr = [0,1,1]
// 输出：false
// 解释：路径 0 -> 1 -> 1 是一个序列，但不是一个“有效序列”（译者注：因为序列的终点不是叶节点）。
//
// 提示：
//
// - 1 <= arr.length <= 5000
//
// - 0 <= arr[i] <= 9
//
// - 每个节点的值的取值范围是 [0 - 9]
//
// 【算法思路】
// 设计递归函数 dfs(root, u)，表示当前位于节点 root，且正在匹配序列 arr[u] 时，是否存在从当前节点出发到达某个叶子节点的路径与 arr[u..] 完全一致。
// 递归边界与剪枝：若当前节点为空，或其值不等于 arr[u]，则当前路径不匹配，直接返回 false。
// 若已匹配到序列末尾 (u == arr.length - 1)，则必须同时满足当前节点为叶子节点（左右孩子均为空）才返回 true；否则继续向左右子树递归匹配 u + 1。
// 【图示推演】
// root = [0, 1, 0, 0, 1, ...], arr = [0, 1, 0, 1]
// dfs(0, u=0): 值匹配 -> 查左 dfs(1, u=1)
// dfs(1, u=1): 值匹配 -> 查左 dfs(0, u=2)
// dfs(0, u=2): 值匹配 -> 查右 dfs(1, u=3)
// dfs(1, u=3): 值匹配且 u==3 为末位，且为叶子节点 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，最坏情况下遍历二叉树所有节点（且受限于 arr 长度）。
// 空间复杂度：O(h)，h 为二叉树高度（递归调用栈深度，最坏 O(n)）。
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
    private int[] arr;

    public boolean isValidSequence(TreeNode root, int[] arr) {
        this.arr = arr;
        return dfs(root, 0);
    }

    private boolean dfs(TreeNode root, int u) {
        // 节点为空或与当前序列元素不等时立即返回 false
        if (root == null || root.val != arr[u]) {
            return false;
        }
        // 到达序列末尾，仅当当前节点为叶子节点时返回 true
        if (u == arr.length - 1) {
            return root.left == null && root.right == null;
        }
        // 递归向左右子树继续匹配下一个位置
        return dfs(root.left, u + 1) || dfs(root.right, u + 1);
    }
}