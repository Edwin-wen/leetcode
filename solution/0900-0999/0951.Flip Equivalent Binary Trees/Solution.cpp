// clang-format off
// ============================================================================
// 951. 翻转等价二叉树 - 方法一：递归（深度优先搜索）
// 【算法思路】
// 两棵二叉树翻转等价，当且仅当根节点值相同，且它们的左右子树满足以下两种情况之一：
// 1）不翻转当前节点：root1.left 与 root2.left 翻转等价，且 root1.right 与 root2.right 翻转等价；
// 2）翻转当前节点：root1.left 与 root2.right 翻转等价，且 root1.right 与 root2.left 翻转等价。递归判断即可。
// 【图示推演】
// 例：root1 = [1, 2, 3]，root2 = [1, 3, 2]
// 根 1 == 1：检查「不翻转」(2 vs 3 失败) 或「翻转」(2 vs 2 且 3 vs 3 成功)
// 由于翻转分支返回 true，整体返回 true。
// 【复杂度分析】
// 时间复杂度：O(min(n1, n2))，因树中节点值唯一，每层最多只有一条分支的根节点值匹配。空间复杂度：O(min(h1, h2))，为递归栈深度。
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
    bool flipEquiv(TreeNode* root1, TreeNode* root2) {
        return dfs(root1, root2);
    }

    bool dfs(TreeNode* root1, TreeNode* root2) {
        // 两节点均为空或指向同一节点，直接等价
        if (root1 == root2 || (!root1 && !root2)) return true;
        // 仅一方为空或节点值不等，不可能翻转等价
        if (!root1 || !root2 || root1->val != root2->val) return false;
        // 递归判断「不翻转」或「翻转左右子树」两种情况是否成立
        return (dfs(root1->left, root2->left) && dfs(root1->right, root2->right)) || (dfs(root1->left, root2->right) && dfs(root1->right, root2->left));
    }
};