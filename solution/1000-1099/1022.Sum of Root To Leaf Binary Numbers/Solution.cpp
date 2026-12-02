// clang-format off
// ============================================================================
// 1022. 从根到叶的二进制数之和 - 方法一：递归
//
// 【算法思路】
// 每条从根节点到叶节点的路径对应一个从高位到低位的二进制数。沿着树向下递归时，把父节点传下的路径前缀值 x 左移一位并或上当前节点值 root.val，即 x = (x << 1) | root.val。
// 若当前节点为空，说明不存在有效路径，返回 0。
// 若当前节点左右子树皆为空（即叶节点），直接返回累计好的二进制数 x；否则递归返回左右子树的路径和之和。
//
// 【图示推演】
// 以 root = [1, 0, 1, 0, 1, 0, 1] 为例：
//         1 (x=1)
//       ╱         ╲
//     0 (10=2)    1 (11=3)
//    ╱   ╲       ╱   ╲
//   0(4)  1(5)  0(6)  1(7)
// 叶子总和 = 4 + 5 + 6 + 7 = 22。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点恰好访问一次。
// 空间复杂度：O(n)，最坏情况（链状树）递归调用栈深度为 n。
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
    int sumRootToLeaf(TreeNode* root) {
        auto dfs = [&](this auto&& dfs, TreeNode* root, int x) -> int {
            // 空节点不构成根到叶路径，返回 0
            if (!root) {
                return 0;
            }
            // 将路径前缀值左移一位并接上当前节点比特值
            x = x << 1 | root->val;
            // 左右孩子同为空指针时必为叶节点，返回该路径二进制值
            if (root->left == root->right) {
                return x;
            }
            // 非叶节点递归汇总左右子树的所有路径和
            return dfs(root->left, x) + dfs(root->right, x);
        };
        return dfs(root, 0);
    }
};
