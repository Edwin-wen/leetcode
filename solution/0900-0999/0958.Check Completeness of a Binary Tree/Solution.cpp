// clang-format off
// ============================================================================
// 958. 二叉树的完全性检验 - 方法一：层序遍历（BFS）
// 【算法思路】
// 完全二叉树按层序遍历（包含空子节点）展开时，所有非空节点必然连续出现在前半段，一旦遇到第一个空节点，队列中剩余的所有元素都必须是空节点。
// 使用队列进行 BFS，不断弹出非空节点并将其左右孩子（无论是否为空）入队；当队首首次出现空节点时停止扩展，随后检查队列中剩余元素是否全为空。
// 【图示推演】
// 例：root = [1, 2, 3, 4, 5, null, 7]
// 层序出队：1 -> 2 -> 3 -> 4 -> 5 -> null（首次遇到空节点，停止扩展）
// 此时队列剩余：[7, null, null, null, null]，包含非空节点 7
// 因此不是完全二叉树，返回 false。
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点及其空孩子最多入队出队一次。空间复杂度：O(n)，为队列空间。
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
    bool isCompleteTree(TreeNode* root) {
        queue<TreeNode*> q{{root}};
        // 遇到首个空节点前，按层序将左右子节点全部入队
        while (q.front()) {
            root = q.front();
            q.pop();
            q.push(root->left);
            q.push(root->right);
        }
        // 弹出队列中连续的空节点
        while (!q.empty() && !q.front()) q.pop();
        // 若队列已空说明空节点之后无非空节点，即为完全二叉树
        return q.empty();
    }
};