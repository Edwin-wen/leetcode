// clang-format off
// ============================================================================
// 1644. 二叉树的最近公共祖先 II - 方法一：后序遍历递归
// 【算法思路】
// 与普通 LCA 不同，本题中 p 或 q 可能不存在于树中，因此不能在遇到 p 或 q 时提前返回，必须完整遍历整棵树确认两者均存在。
// 设计后序遍历函数 dfs(root, p, q)，返回以 root 为根的子树是否包含 p 或 q。
// 在当前节点处：若左右子树均包含目标（l && r），或一侧子树包含目标且当前节点本身是另一目标，则当前节点即为最近公共祖先，记录到外部变量 ans 中。
// 【图示推演】
// 树: 3 -> (5 -> (6, 2 -> (7, 4)), 1 -> (0, 8)), p = 5, q = 4
// 后序遍历节点 4: 返回 true
// 后序遍历节点 2: r=true, l=false -> 返回 true
// 后序遍历节点 5: r=true 且 root==p -> 命中条件, ans = 5, 返回 true
// 最终返回 ans = 5（若 q 不在树中，则两条件均不触发，ans 保持 null）
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点访问一次。
// 空间复杂度：O(n)，最坏情况下递归栈深度为树高 n。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode(int x) : val(x), left(NULL), right(NULL) {}
 * };
 */
class Solution {
public:
    TreeNode* lowestCommonAncestor(TreeNode* root, TreeNode* p, TreeNode* q) {
        dfs(root, p, q);
        return ans;
    }

private:
    TreeNode* ans = nullptr;

    bool dfs(TreeNode* root, TreeNode* p, TreeNode* q) {
        if (!root) {
            return false;
        }
        bool l = dfs(root->left, p, q);
        bool r = dfs(root->right, p, q);
        // 左右子树分别包含 p 和 q，当前节点为最近公共祖先
        if (l && r) {
            ans = root;
        }
        // 当前节点是 p 或 q 之一，且其子树包含另一个目标节点
        if ((l || r) && (root->val == p->val || root->val == q->val)) {
            ans = root;
        }
        // 向上汇报当前子树是否包含 p 或 q
        return l || r || root->val == p->val || root->val == q->val;
    }
};