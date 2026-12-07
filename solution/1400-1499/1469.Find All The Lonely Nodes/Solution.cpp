// clang-format off
// ============================================================================
// 1469. 寻找所有的独生节点 - 方法一：DFS
// 【题目描述】
// 二叉树中，如果一个节点是其父节点的唯一子节点，则称这样的节点为 “独生节点” 。二叉树的根节点不会是独生节点，因为它没有父节点。
//
// 给定一棵二叉树的根节点 root ，返回树中 所有的独生节点的值所构成的数组 。数组的顺序 不限 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,null,4]
// 输出：[4]
// 解释：浅蓝色的节点是唯一的独生节点。
// 节点 1 是根节点，不是独生的。
// 节点 2 和 3 有共同的父节点，所以它们都不是独生的。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [7,1,4,6,null,5,3,null,null,null,null,null,2]
// 输出：[6,2]
// 输出：浅蓝色的节点是独生节点。
// 请谨记，顺序是不限的。 [2,6] 也是一种可接受的答案。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：root = [11,99,88,77,null,null,66,55,null,null,44,33,null,null,22]
// 输出：[77,55,33,66,44,22]
// 解释：节点 99 和 88 有共同的父节点，节点 11 是根节点。
// 其他所有节点都是独生节点。
//
// 提示：
//
// - tree 中节点个数的取值范围是 [1, 1000]。
//
// - 1 <= Node.val <= 10^6
//
// 【算法思路】
// 独生节点是其父节点的唯一子节点。在 DFS 遍历二叉树时，对每个非空且非叶子的节点检查其左右孩子。
// 若左孩子为空则右孩子为独生节点，若右孩子为空则左孩子为独生节点，将其值加入答案后继续递归遍历左右子树。
// 【图示推演】
// root = [1, 2, 3, null, 4]
// 访问 1: 左右孩子 2、3 均非空 -> 无独生节点
// 访问 2: 左空右为 4 -> 记录独生节点 4; 访问 4: 左右均空(叶子) -> 返回
// 访问 3: 左右均空(叶子) -> 返回; 最终返回 [4]
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为二叉树节点数。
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
    vector<int> getLonelyNodes(TreeNode* root) {
        vector<int> ans;
        auto dfs = [&](this auto&& dfs, TreeNode* root) {
            // 空节点或叶子节点（左右均为空）直接返回
            if (!root || (root->left == root->right)) {
                return;
            }
            if (!root->left) {
                // 仅有右子节点时，右子节点为独生节点
                ans.push_back(root->right->val);
            }
            if (!root->right) {
                // 仅有左子节点时，左子节点为独生节点
                ans.push_back(root->left->val);
            }
            dfs(root->left);
            dfs(root->right);
        };
        dfs(root);
        return ans;
    }
};
