// clang-format off
// ============================================================================
// 606. 根据二叉树创建字符串 - 方法一：递归前序遍历
//
// 【算法思路】
// 按前序遍历构造带括号的字符串，根据左右子树的空缺情况分四类处理：
// 1. 空节点返回空串；2. 叶子节点只返回节点值；3. 仅右子树为空时，只需用括号包裹左子树；4. 否则无论左子树是否为空，均先写括号包左子树，再写括号包右子树（左空右非空时自然保留 ()）。
//
// 【图示推演】
// 示例 root = [1, 2, 3, null, 4]:
//       1
//      ╱ ╲
//     2   3
//      ╲
//       4
//   dfs(4) = 「4」
//   dfs(2) = 「2() (4)」 -> 「2()(4)」 (左空右非空保留空括号)
//   dfs(3) = 「3」
//   dfs(1) = 「1(2()(4))(3)」
//
// 【复杂度分析】
// 时间复杂度 O(n)（若每次拼接产生新串最坏 O(n^2)，使用可变缓冲写入为 O(n)），空间复杂度 O(n)，其中 n 为节点数。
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
    string tree2str(TreeNode* root) {
        // 空节点返回空字符串
        if (!root) return "";
        // 叶子节点省略所有子括号，直接返回节点值
        if (!root->left && !root->right) return to_string(root->val);
        // 仅存在左子树时，只用括号包裹左子树，省略右侧空括号
        if (!root->right) return to_string(root->val) + "(" + tree2str(root->left) + ")";
        // 存在右子树时左右子树均加括号，左空时自动保留 ()
        return to_string(root->val) + "(" + tree2str(root->left) + ")(" + tree2str(root->right) + ")";
    }
};