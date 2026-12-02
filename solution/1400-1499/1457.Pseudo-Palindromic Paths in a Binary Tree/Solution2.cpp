// clang-format off
// ============================================================================
// 1457. 二叉树中的伪回文路径 - 方法二：显式栈迭代 + 位运算状态压缩
// 【算法思路】
// 为避免树退化为长度为 10^5 的链导致递归栈溢出，使用显式栈模拟先序遍历。
// 栈中存储 (节点, 到达该节点前的奇偶掩码 mask)；弹出后异或更新 mask ^= 1 << node.val，若为叶子节点则用 mask & (mask - 1) == 0 判定并计数，否则将右、左子节点连同新掩码压栈。
// 【图示推演】
// root = [2, 3, 1, 3, 1, null, 1]
// 入栈 (2, 0) -> 弹出更新 mask=0b100 -> 压入 (1, 0b100), (3, 0b100)
// 到达叶子 3(路径 2-3-3): mask=0b100 -> 伪回文(+1)
// 到达叶子 1(路径 2-1-1): mask=0b100 -> 伪回文(+1) -> 返回 2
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
    int pseudoPalindromicPaths(TreeNode* root) {
        int ans = 0;
        vector<pair<TreeNode*, int>> stk;
        stk.emplace_back(root, 0);
        while (!stk.empty()) {
            auto [node, mask] = stk.back();
            stk.pop_back();
            if (!node) {
                continue;
            }
            // 异或更新当前路径的奇偶状态掩码
            mask ^= 1 << node->val;
            if (!node->left && !node->right) {
                // 叶子节点判断奇数次数字是否至多 1 个并累加
                ans += (mask & (mask - 1)) == 0;
            } else {
                // 非叶子节点先压右子节点再压左子节点
                stk.emplace_back(node->right, mask);
                stk.emplace_back(node->left, mask);
            }
        }
        return ans;
    }
};
