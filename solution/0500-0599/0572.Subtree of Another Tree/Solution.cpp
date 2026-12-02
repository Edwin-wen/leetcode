// clang-format off
// ============================================================================
// 572. 另一棵树的子树 - 方法一：DFS 递归匹配
//
// 【算法思路】
// 设计辅助函数 same(p, q) 判断两棵二叉树结构和节点值是否完全相同。
// 在主函数 isSubtree 中遍历 root 的每个节点，只要以当前节点为根的子树与 subRoot 相同，或其左、右子树包含 subRoot 即返回 true。
//
// 【图示推演】
//       3               4
//      ╱ ╲             ╱ ╲
//     4   5    与     1   2   -> 在 root=3 处 same(3,4)=false
//    ╱ ╲                       递归左子树 root=4 -> same(4,4)=true 返回 true
//   1   2
//
// 【复杂度分析】
// 时间复杂度 O(n * m)，空间复杂度 O(max(n, m))（递归栈空间），其中 n、m 分别为两棵树的节点数。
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
    bool isSubtree(TreeNode* root, TreeNode* subRoot) {
        // 主树为空时不可能包含非空子树 subRoot
        if (!root) {
            return false;
        }
        // 先校验当前根是否匹配，否则递归检查左、右子树
        return same(root, subRoot) || isSubtree(root->left, subRoot) || isSubtree(root->right, subRoot);
    }

    bool same(TreeNode* p, TreeNode* q) {
        if (!p || !q) {
            return p == q;
        }
        // 递归比对两棵树当前节点值及左右子树是否完全一致
        return p->val == q->val && same(p->left, q->left) && same(p->right, q->right);
    }
};
