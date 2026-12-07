// clang-format off
// ============================================================================
// 404. 左叶子之和 - 方法一：递归
//
// 【题目描述】
// 给定二叉树的根节点 root ，返回所有左叶子之和。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: root = [3,9,20,null,null,15,7]
// 输出: 24
// 解释: 在这个二叉树中，有两个左叶子，分别是 9 和 15，所以返回 24
//
// 示例 2:
//
// 输入: root = [1]
// 输出: 0
//
// 提示:
//
// - 节点数在 [1, 1000] 范围内
//
// - -1000 <= Node.val <= 1000
//
// 【算法思路】
// 左叶子是指「某个节点的左子节点，且该左子节点没有任何孩子」。
// 递归处理当前节点 root：右子树一定继续递归求和；对于左子节点 root.left，若其左右指针均为空则直接累加 root.left.val，否则递归计算左子树。
// 空节点返回 0，自顶向下一次遍历完成所有左叶子的识别与累加。
//
// 【图示推演】
// 以 root = [3, 9, 20, null, null, 15, 7] 为例：
//         3
//        ╱ ╲
//       9   20
//          ╱  ╲
//         15   7
//   - 节点 3：左孩子 9 无左右子 -> 计入 9；递归右子树 20
//   - 节点 20：左孩子 15 无左右子 -> 计入 15；右孩子 7 非左孩子且无子 -> 0
//   - 总和 = 9 + 15 = 24
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被访问一次。
// 空间复杂度：O(n)，最坏情况二叉树退化为链，递归栈深度为 O(n)。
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
    int sumOfLeftLeaves(TreeNode* root) {
        if (!root) {
            return 0;
        }
        // 递归统计右子树内的左叶子之和
        int ans = sumOfLeftLeaves(root->right);
        if (root->left) {
            // 若左孩子无左右子节点，即为左叶子，直接累加其值
            if (!root->left->left && !root->left->right) {
                ans += root->left->val;
            } else {
                // 左孩子非叶子时继续递归探测左子树
                ans += sumOfLeftLeaves(root->left);
            }
        }
        return ans;
    }
};
