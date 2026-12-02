// clang-format off
// ============================================================================
// 671. 二叉树中第二小的节点 - 方法一：DFS 遍历求严格次小值
//
// 【算法思路】
// 由题意「每个非叶子节点的值等于其两个子节点中的较小者」可知，整棵二叉树的最小节点值必然就是根节点 root.val。
// 因此问题等价于：在整棵二叉树的所有节点中，找出严格大于根节点值 root.val 的最小值；若所有节点的值都等于 root.val，则不存在第二小的值，返回 -1。
// 直接对二叉树执行 DFS 遍历，维护当前找到的候选次小值 ans（初值为 -1）：每当访问到满足 node.val > root.val 的节点时，用 node.val 更新 ans（若 ans == -1 则直接赋值，否则取 min(ans, node.val)）。
//
// 【图示推演】
// 示例：root = [2, 2, 5, null, null, 5, 7]，根节点最小值为 v = 2
// DFS 遍历全树节点值：[2, 2, 5, 5, 7]
// 跳过等于 2 的节点；遇到 5 (> 2) -> ans = 5
// 遇到 7 (> 2) -> ans = min(5, 7) = 5 -> 最终返回 5
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为树中节点数量，最多遍历整棵树所有节点一次。
// - 空间复杂度：O(n)，递归调用栈深度最坏为树高 O(n)。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution {
public:
    int ans = -1;

    int findSecondMinimumValue(TreeNode* root) {
        // 根节点值即为全局最小值，传入 DFS 作为比较基准
        dfs(root, root->val);
        return ans;
    }

    void dfs(TreeNode* root, int val) {
        // 递归遍历左右子树检查所有节点
        if (!root) return;
        dfs(root->left, val);
        dfs(root->right, val);
        // 在所有严格大于根节点值的节点中维护最小值 ans
        if (root->val > val) ans = ans == -1 ? root->val : min(ans, root->val);
    }
};