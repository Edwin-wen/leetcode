// clang-format off
// ============================================================================
// 98. 验证二叉搜索树：中序遍历递归
//
// 【算法思路】
// 有效二叉搜索树的中序遍历结果必然是严格单调递增序列，这比单独校验「左孩子 < 根 < 右孩子」更加充分且等价于全局子树值域约束。
// 在递归中序遍历过程中维护全局/闭包变量 prev 记录上一个访问到的节点（或节点值）：先递归检验左子树，若左子树非法直接返回 false；再判断当前节点值是否严格大于 prev，若满足 prev >= cur 则违反严格递增性质返回 false；最后更新 prev 并递归右子树。
//
// 【图示推演】
// 示例：root = [5, 1, 4, null, null, 3, 6]
// 中序遍历顺序：1 -> 5 -> 3 -> 4 -> 6
// 1) 访问 1: prev=null -> 更新 prev=1
// 2) 访问 5: 1 < 5 合法 -> 更新 prev=5
// 3) 访问 3: prev(5) >= 3，破坏严格递增性质！立即返回 false
//
// 【复杂度分析】
// 时间复杂度：O(n)，最坏遍历全部 n 个节点；空间复杂度：O(n)，取决于递归调用栈深度。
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
    bool isValidBST(TreeNode* root) {
        TreeNode* prev = nullptr;
        function<bool(TreeNode*)> dfs = [&](TreeNode* root) {
            if (!root) {
                return true;
            // 先递归验证左子树，若左子树不合法直接短路返回 false
            }
            if (!dfs(root->left)) {
                return false;
            // 中序遍历必须严格递增，若 prev->val >= root->val 则违反 BST 定义
            }
            if (prev && prev->val >= root->val) {
                return false;
            }
            // 更新前驱指针 prev 为当前节点，再继续检验右子树
            prev = root;
            return dfs(root->right);
        };
        return dfs(root);
    }
};