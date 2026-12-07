// clang-format off
// ============================================================================
// 113. 路径总和 II - 方法一：DFS + 回溯
//
// 【题目描述】
// 给你二叉树的根节点 root 和一个整数目标和 targetSum ，找出所有 从根节点到叶子节点 路径总和等于给定目标和的路径。
//
// 叶子节点 是指没有子节点的节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
// 输出：[[5,4,11,2],[5,8,4,5]]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,2,3], targetSum = 5
// 输出：[]
//
// 示例 3：
//
// 输入：root = [1,2], targetSum = 0
// 输出：[]
//
// 提示：
//
// - 树中节点总数在范围 [0, 5000] 内
//
// - -1000
//
// - -1000
//
// 【算法思路】
// 需要找出所有从根节点到叶子节点且总和等于 targetSum 的完整路径，采用深度优先搜索配合回溯：
// 1. 维护当前路径缓冲区 t 和当前剩余目标和 s（或累加和）；
// 2. 访问非空节点时，将节点值加入路径 t 并更新和；
// 3. 若当前节点为叶子节点且剩余目标和恰为 0（或累加和等于 targetSum），将路径 t 的一份深拷贝加入答案 ans；
// 4. 递归探索左右子树后，在返回前从路径末尾弹出当前节点（回溯恢复现场），供兄弟分支复用同一缓冲区。
//
// 【图示推演】
// 以 root = [5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1], targetSum = 22 为例：
// 向下推进：t=[5, 4, 11, 7] (和27!=22) -> 回溯弹出 7
//           t=[5, 4, 11, 2] (叶子且和=22) -> 拷贝 [5, 4, 11, 2] 入 ans -> 逐级弹出回溯
// 另一分支：t=[5, 8, 4, 5]  (叶子且和=22) -> 拷贝 [5, 8, 4, 5] 入 ans
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，最坏情况下满足条件的叶子路径可达 O(n) 条，每条路径拷贝耗费 O(n)；空间复杂度：O(n)，路径数组与递归栈深度均不超过 n。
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
    private List<List<Integer>> ans = new ArrayList<>();
    private List<Integer> t = new ArrayList<>();

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        dfs(root, targetSum);
        return ans;
    }

    private void dfs(TreeNode root, int s) {
        if (root == null) {
            return;
        }
        // 扣减剩余和并将当前节点入路径列表 t
        s -= root.val;
        t.add(root.val);
        // 命中叶子路径条件时，新建 ArrayList 拷贝当前路径
        if (root.left == null && root.right == null && s == 0) {
            ans.add(new ArrayList<>(t));
        }
        dfs(root.left, s);
        dfs(root.right, s);
        // 回溯移除当前节点，恢复路径现场
        t.remove(t.size() - 1);
    }
}