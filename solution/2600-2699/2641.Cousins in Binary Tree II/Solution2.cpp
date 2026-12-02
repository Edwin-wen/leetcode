// clang-format off
// ============================================================================
// 2641. 二叉树的堂兄弟节点 II - 方法二：层序遍历（BFS）
// 【算法思路】
// 按层进行 BFS：根节点没有堂兄弟，先将 root.val 置 0 并入队。
// 每轮遍历当前层队列 q 时，先扫描一遍收集下一层所有节点并累加下一层总和 s；再扫描一遍当前层节点，计算每个父节点的左右孩子之和 sub，将其孩子的值更新为 s - sub。
// 【图示推演】
// 以 root = [5, 4, 9, 1, 10, null, 7] 为例：
//   初始: root.val=0, q=[5]
//   第1轮: 下一层 t=[4, 9], s=13 → 节点5的 sub=13 → 4→0, 9→0
//   第2轮: 下一层 t=[1, 10, 7], s=18 → 节点4的 sub=11 → 1→7, 10→7；节点9的 sub=7 → 7→11
// 【复杂度分析】
// 时间复杂度：O(n)，n 为二叉树节点数，每个节点入队出队一次且仅访问常数次。
// 空间复杂度：O(n)，队列最多同时存储二叉树最宽一层的节点。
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
    TreeNode* replaceValueInTree(TreeNode* root) {
        // 根节点无堂兄弟，直接置 0 并作为第 0 层入队
        root->val = 0;
        vector<TreeNode*> q = {root};
        while (!q.empty()) {
            vector<TreeNode*> t;
            int s = 0;
            // 第一遍遍历当前层：收集下一层节点并计算下一层节点值总和 s
            for (TreeNode* node : q) {
                if (node->left) {
                    t.emplace_back(node->left);
                    s += node->left->val;
                }
                if (node->right) {
                    t.emplace_back(node->right);
                    s += node->right->val;
                }
            }
            for (TreeNode* node : q) {
                // 第二遍遍历当前层：计算亲兄弟之和 sub，并更新子节点为 s - sub
                int sub = (node->left ? node->left->val : 0) + (node->right ? node->right->val : 0);
                if (node->left) {
                    node->left->val = s - sub;
                }
                if (node->right) {
                    node->right->val = s - sub;
                }
            }
            q = move(t);
        }
        return root;
    }
};