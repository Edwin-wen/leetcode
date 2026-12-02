// clang-format off
// ============================================================================
// 971. 翻转二叉树以匹配先序遍历 - 方法一：DFS 贪心匹配
//
// 【算法思路】
// 二叉树节点值互不相同且与 voyage 构成 1..n 的排列，因此先序遍历中每个位置的期望值唯一确定。
// 使用全局下标 i 同步推进先序遍历：访问当前节点 root 时，若 root.val != voyage[i]，则无论如何翻转均无法匹配，标记失败返回 [-1]。
// 否则 i 自增 1；此时若左子树存在且左孩子值不等于下一期望值 voyage[i]，则必须翻转当前节点（记录 root.val），先递归右子树再递归左子树；否则按常规「先左后右」递归。
//
// 【图示推演】
// 以 root = [1, 2, 3], voyage = [1, 3, 2] 为例：
//   1. 访问节点 1：与 voyage[0]=1 匹配，i 增至 1。
//   2. 左孩子 2 != voyage[1]=3，触发翻转：ans.push(1)。
//   3. 先遍历右子树（节点 3 == voyage[1]，i->2），再遍历左子树（节点 2 == voyage[2]，i->3）。
//   匹配成功，返回 [1]。
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为树节点数。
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
    vector<int> flipMatchVoyage(TreeNode* root, vector<int>& voyage) {
        bool ok = true;
        int i = 0;
        vector<int> ans;
        function<void(TreeNode*)> dfs = [&](TreeNode* root) {
            if (!root || !ok) {
                return;
            }
            // 当前节点值与先序序列期望值不一致，无法通过翻转修复，标记失败
            if (root->val != voyage[i]) {
                ok = false;
                return;
            }
            ++i;
            // 若左孩子存在且不匹配下一个期望值，只能翻转当前节点并先走右子树
            if (!root->left || root->left->val == voyage[i]) {
                dfs(root->left);
                dfs(root->right);
            } else {
                // 记录被翻转节点的值，按右、左顺序继续先序校验
                ans.push_back(root->val);
                dfs(root->right);
                dfs(root->left);
            }
        };
        dfs(root);
        // 若中途匹配失败则返回 [-1]，否则返回翻转节点列表
        return ok ? ans : vector<int>{-1};
    }
};