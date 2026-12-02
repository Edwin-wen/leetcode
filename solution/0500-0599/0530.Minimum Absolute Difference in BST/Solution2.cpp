// clang-format off
// ============================================================================
// 530. 二叉搜索树的最小绝对差 - 方法二：显式栈迭代中序遍历
//
// 【算法思路】
// 当节点数达 10^4 且树退化为单链时，递归中序遍历可能导致栈溢出；改用显式栈模拟状态机进行迭代中序遍历。
// 栈中每个元素保存 (node, state)：state == 0 表示首次访问，先压入 (node, 1) 再压入左孩子 (node.left, 0)；state == 1 表示左子树已完成遍历。
// 弹出 state == 1 的节点时，用当前节点值与前驱 pre 的差更新 ans，刷新 pre = node.val，再将右孩子 (node.right, 0) 压栈。
//
// 【图示推演】
// 示例：root = [4, 2, 6]，初始栈 [(4, 0)], pre = -inf
// 弹 (4,0) -> 压 (4,1), (2,0); 弹 (2,0) -> 压 (2,1), (null,0)
// 弹 (2,1) -> 更新 pre=2; 弹 (4,1) -> ans = 4-2 = 2, pre=4, 压 (6,0)
// 弹 (6,0) -> 压 (6,1); 弹 (6,1) -> ans = min(2, 6-4) = 2 -> 返回 2
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点最多入栈两次、出栈两次，n 为节点总数。
// - 空间复杂度：O(n)，显式栈最多同时存储 O(n) 个栈帧。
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
        int ans = inf, pre = -inf;
        // 显式栈存储 (节点指针, 状态)：0 为待展开左子树，1 为待访问当前节点
        vector<pair<TreeNode*, int>> stk{{root, 0}};
        while (!stk.empty()) {
            auto [node, state] = stk.back();
            stk.pop_back();
            if (!node) {
                continue;
            }
            // 首次访问先保留自身处理状态 1，再压入左孩子以便优先处理左子树
            if (state == 0) {
                stk.emplace_back(node, 1);
                stk.emplace_back(node->left, 0);
                continue;
            }
            // 左子树已访问完毕，用相邻差更新答案并推进 pre 后压入右孩子
            ans = min(ans, node->val - pre);
            pre = node->val;
            stk.emplace_back(node->right, 0);
        }
        return ans;
    }
};
