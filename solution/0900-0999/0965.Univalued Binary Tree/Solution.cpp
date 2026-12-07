// clang-format off
// ============================================================================
// 965. 单值二叉树 - 方法一：深度优先搜索（DFS）
// 【题目描述】
// 如果二叉树每个节点都具有相同的值，那么该二叉树就是单值二叉树。
//
// 只有给定的树是单值二叉树时，才返回 true；否则返回 false。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：[1,1,1,1,1,null,1]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：[2,2,2,5,2]
// 输出：false
//
// 提示：
//
// - 给定树的节点数范围是 [1, 100]。
//
// - 每个节点的值都是整数，范围为 [0, 99] 。
//
// 【算法思路】
// 单值二叉树要求所有节点的值都与根节点值 x 相同。
// 先记录根节点的值 x = root.val，再通过 DFS 遍历整棵树：若当前节点为空则返回 true；否则检查当前节点值是否等于 x，并递归检验左右子树是否均为单值二叉树。
// 【图示推演】
// 例：root = [2, 2, 2, 5, 2]，记录 x = 2
// 访问根 2 == 2 -> 左子 2 == 2 -> 左孙 5 != 2（返回 false）
// 逻辑与短路向上返回 false。
// 【复杂度分析】
// 时间复杂度：O(n)，最多访问每个节点一次。空间复杂度：O(h)，h 为二叉树高度（递归栈空间）。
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
    bool isUnivalTree(TreeNode* root) {
        // 记录根节点的值作为基准目标值 x
        int x = root->val;
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> bool {
            // 空节点视为满足单值条件
            if (!root) {
                return true;
            }
            // 校验当前节点值等于 x 且左右子树均满足单值条件
            return root->val == x && dfs(root->left) && dfs(root->right);
        };
        return dfs(root);
    }
};
