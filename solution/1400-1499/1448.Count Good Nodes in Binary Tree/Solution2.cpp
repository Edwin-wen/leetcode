// clang-format off
// ============================================================================
// 1448. 统计二叉树中好节点的数目 - 方法二：显式栈迭代遍历
// 【算法思路】
// 当二叉树退化为长度 10^5 的链时，递归可能栈溢出，因此使用显式栈模拟先序遍历。
// 栈中每个元素保存 (节点, 到达该节点前的路径最大值 mx)；弹出后若 mx <= node.val 则计数并更新 mx，再依次将右子节点、左子节点连同更新后的 mx 压栈。
// 【图示推演】
// root = [3, 1, 4, 3, null, 1, 5]
// 初始入栈 (3, -inf) -> 弹出 3: ans=1, mx=3, 压入 (4, 3), (1, 3)
// 弹出 (1, 3): 1<3, 压入 (3, 3) -> 弹出 (3, 3): ans=2
// 弹出 (4, 3): ans=3, mx=4, 压入 (5, 4), (1, 4) -> 最终 ans=4
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数。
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
    int goodNodes(TreeNode* root) {
        int ans = 0;
        vector<pair<TreeNode*, int>> stk;
        // 根节点与初始路径最大值入栈
        stk.emplace_back(root, -1000000);
        while (!stk.empty()) {
            auto [node, mx] = stk.back();
            stk.pop_back();
            if (!node) {
                continue;
            }
            // 若当前节点值不小于路径最大值 mx，计数并更新 mx
            if (mx <= node->val) {
                ++ans;
                mx = node->val;
            }
            // 先压右子节点再压左子节点，保持先序遍历顺序
            stk.emplace_back(node->right, mx);
            stk.emplace_back(node->left, mx);
        }
        return ans;
    }
};
