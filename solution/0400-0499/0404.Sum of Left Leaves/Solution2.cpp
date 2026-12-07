// clang-format off
// ============================================================================
// 404. 左叶子之和 - 方法二：栈（迭代 DFS）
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
// 使用显式栈模拟方法一的深度优先遍历，避免树过深导致系统递归栈溢出。
// 将根节点入栈后循环弹出节点：若左孩子为叶子则直接将左孩子的值计入 ans，否则将左孩子入栈；若右孩子存在则直接入栈继续探测。
//
// 【图示推演】
// 以 root = [3, 9, 20, null, null, 15, 7] 为例：
//   初始栈: [3], ans = 0
//   弹出 3: 左孩子 9 为叶子 -> ans += 9; 右孩子 20 入栈 -> 栈: [20]
//   弹出 20: 左孩子 15 为叶子 -> ans += 15; 右孩子 7 入栈 -> 栈: [7]
//   弹出 7: 无左右孩子 -> 栈空，返回 ans = 24
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点最多入栈和出栈一次。
// 空间复杂度：O(n)，显式栈最多同时存储 O(n) 个节点。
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
        int ans = 0;
        // 初始化显式栈并压入根节点
        stack<TreeNode*> stk{{root}};
        while (!stk.empty()) {
            root = stk.top(), stk.pop();
            if (root->left) {
                // 左孩子为叶子节点时直接将其值计入答案
                if (!root->left->left && !root->left->right) {
                    ans += root->left->val;
                } else {
                    // 左孩子非叶子则入栈待后续展开
                    stk.push(root->left);
                }
            }
            if (root->right) {
                // 右孩子存在时直接入栈以搜索其子树中的左叶子
                stk.push(root->right);
            }
        }
        return ans;
    }
};
