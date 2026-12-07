// clang-format off
// ============================================================================
// 144. 二叉树的前序遍历 - 方法一：递归遍历
//
// 【题目描述】
// 给你二叉树的根节点 root ，返回它节点值的 前序 遍历。
//
// 示例 1：
//
// 输入：root = [1,null,2,3]
//
// 输出：[1,2,3]
//
// 解释：
//
// [图示见题面]
//
// 示例 2：
//
// 输入：root = [1,2,3,4,5,null,8,null,null,6,7,9]
//
// 输出：[1,2,4,5,6,7,3,8,9]
//
// 解释：
//
// [图示见题面]
//
// 示例 3：
//
// 输入：root = []
//
// 输出：[]
//
// 示例 4：
//
// 输入：root = [1]
//
// 输出：[1]
//
// 提示：
//
// - 树中节点数目在范围 [0, 100] 内
//
// - -100 <= Node.val <= 100
//
// 进阶：递归算法很简单，你可以通过迭代算法完成吗？
//
// 【算法思路】
// 前序遍历的访问顺序为「根节点 -> 左子树 -> 右子树」。
// 利用递归定义：遇空节点直接返回；否则先将当前节点值加入结果列表，再依次递归遍历左、右子树。
//
// 【图示推演】
// 以 root = [1, null, 2, 3] 为例：
//     1
//      ╲
//       2
//      ╱
//     3
// dfs(1): 记录 1 -> dfs(null) 返回 -> dfs(2)
// dfs(2): 记录 2 -> dfs(3) -> dfs(null) 返回
// dfs(3): 记录 3 -> 左右均为空返回  => ans = [1, 2, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点恰好被访问一次。
// 空间复杂度：O(n)，递归调用栈深度最坏为树高 n（链状树）。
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
    vector<int> preorderTraversal(TreeNode* root) {
        vector<int> ans;
        function<void(TreeNode*)> dfs = [&](TreeNode* root) {
            // 递归基：遇到空节点直接回退
            if (!root) {
                return;
            }
            // 前序位置：先收集当前根节点值
            ans.push_back(root->val);
            // 随后依次递归遍历左子树与右子树
            dfs(root->left);
            dfs(root->right);
        };
        dfs(root);
        return ans;
    }
};