// clang-format off
// ============================================================================
// 1080. 根到叶路径上的不足节点 - 方法一：后序遍历递归剪枝
// 【题目描述】
// 给你二叉树的根节点 root 和一个整数 limit ，请你同时删除树中所有 不足节点 ，并返回最终二叉树的根节点。
//
// 假如通过节点 node 的每种可能的 “根-叶” 路径上值的总和全都小于给定的 limit，则该节点被称之为 不足节点 ，需要被删除。
//
// 叶子节点，就是没有子节点的节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,-99,-99,7,8,9,-99,-99,12,13,-99,14], limit = 1
// 输出：[1,2,3,4,null,null,7,8,9,null,14]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [5,4,8,11,null,17,4,7,1,null,null,5,3], limit = 22
// 输出：[5,4,8,11,null,17,4,7,null,null,null,5]
//
// 示例 3：
//
// [图示见题面]
//
// 输入：root = [1,2,-3,-5,null,4,null], limit = -1
// 输出：[1,null,-3,4]
//
// 提示：
//
// - 树中节点数目在范围 [1, 5000] 内
//
// - -10^5 <= Node.val <= 10^5
//
// - -10^9 <= limit <= 10^9
//
// 【算法思路】
// 向下递归时不断将 limit 减去当前节点值 root.val，表示从当前节点继续走到叶子还需要的最小路径和。
// 到达叶子节点时，若剩余 limit > 0 说明该根到叶路径总和小于原 limit，返回空节点将其删除；否则保留该叶子。
// 对于非叶子节点，先递归剪枝左右子树；若剪枝后左右子树均为空，说明经过该节点的所有根到叶路径均不足，故删除自身返回空，否则保留。
// 【图示推演】
// 以树 1 -> (左2 -> 左-5), (右-3 -> 左4), limit = -1 为例：
//   根1: 剩余 limit = -1 - 1 = -2
//   左支 2 -> -5: 叶子剩余 limit = -2 - 2 - (-5) = 1 > 0 -> 删-5 -> 节点2左右皆空 -> 删2
//   右支 -3 -> 4: 叶子剩余 limit = -2 - (-3) - 4 = -3 <= 0 -> 保留4 -> 保留-3 -> 保留根1
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅访问一次；空间复杂度：O(h)，h 为树高，最坏情况退化为 O(n)。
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
    TreeNode* sufficientSubset(TreeNode* root, int limit) {
        if (!root) {
            return nullptr;
        }
        // 下行时从 limit 中扣除当前节点值，维护剩余所需路径和
        limit -= root->val;
        if (!root->left && !root->right) {
            // 叶子节点若剩余 limit > 0 说明路径和不足，返回空节点删除
            return limit > 0 ? nullptr : root;
        }
        root->left = sufficientSubset(root->left, limit);
        root->right = sufficientSubset(root->right, limit);
        // 非叶子节点若剪枝后左右子树皆空，则自身也为不足节点，予以删除
        return !root->left && !root->right ? nullptr : root;
    }
};