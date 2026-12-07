// clang-format off
// ============================================================================
// 530. 二叉搜索树的最小绝对差 - 方法一：递归中序遍历
//
// 【题目描述】
// 给你一个二叉搜索树的根节点 root ，返回 树中任意两不同节点值之间的最小差值 。
//
// 差值是一个正数，其数值等于两值之差的绝对值。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [4,2,6,1,3]
// 输出：1
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,0,48,null,null,12,49]
// 输出：1
//
// 提示：
//
// - 树中节点的数目范围是 [2, 10^4]
//
// - 0 <= Node.val <= 10^5
//
// 注意：本题与 783 https://leetcode.cn/problems/minimum-distance-between-bst-nodes/ 相同
//
// 【算法思路】
// 二叉搜索树 (BST) 的中序遍历结果是一个单调非递减的有序序列，因此任意两不同节点值的最小绝对差必然出现在中序遍历的相邻两节点之间。
// 在递归中序遍历过程中，维护前驱节点的值 pre（初始设为足够小的负无穷，保证第一个节点不会产生有效更新）以及全局最小差值 ans。
// 按「左子树 -> 当前节点 -> 右子树」访问：处理当前节点时计算 root.val - pre 更新 ans，随后更新 pre = root.val。
//
// 【图示推演】
// 示例：root = [4, 2, 6, 1, 3]，中序遍历顺序：1 -> 2 -> 3 -> 4 -> 6
// 访问 1: ans = min(inf, 1 - (-inf)), pre = 1
// 访问 2: ans = min(ans, 2 - 1) = 1, pre = 2
// 访问 3,4,6: 差值依次为 1, 1, 2 -> 最终返回 ans = 1
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点在中序遍历中恰好访问一次，n 为树中节点数。
// - 空间复杂度：O(n)，递归调用栈深度在树退化为链时达到 O(n)。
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
    int getMinimumDifference(TreeNode* root) {
        const int inf = 1 << 30;
        // pre 初始化为极小负值，避免第一个访问节点与 pre 作差影响最小值
        int ans = inf, pre = -inf;
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> void {
            if (!root) {
                return;
            }
            // 先递归遍历左子树以获得有序前驱
            dfs(root->left);
            // 利用 BST 中序递增性，用当前值与前驱之差更新最小绝对差并刷新 pre
            ans = min(ans, root->val - pre);
            pre = root->val;
            dfs(root->right);
        };
        dfs(root);
        return ans;
    }
};
