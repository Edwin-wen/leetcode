// clang-format off
// ============================================================================
// 1372. 二叉树中的最长交错路径 - 方法二：显式栈
// 【算法思路】
// 节点数可达 5*10^4，链状树可能导致递归爆栈；由于 (l, r) 仅自顶向下传递，可用显式栈模拟前序遍历。
// 栈中保存三元组 (node, l, r)：弹出后用 max(l, r) 更新答案，再分别将 (node.right, 0, l + 1) 与 (node.left, r + 1, 0) 压栈。
// 【图示推演】
// 初始栈: [(root, 0, 0)]
// 弹出 (root,0,0) -> ans=0 -> 压入 (right,0,1), (left,1,0)
// 持续弹出并按交替方向更新 (l, r)，直至栈空
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为节点数。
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
    int longestZigZag(TreeNode* root) {
        int ans = 0;
        vector<tuple<TreeNode*, int, int>> stk{{root, 0, 0}};
        while (!stk.empty()) {
            auto [node, l, r] = stk.back();
            stk.pop_back();
            if (!node) {
                continue;
            }
            // 弹出节点后用 max(l, r) 更新最长交错路径
            ans = max(ans, max(l, r));
            // 压入右子节点，向右长度为 l+1
            stk.emplace_back(node->right, 0, l + 1);
            // 压入左子节点，向左长度为 r+1
            stk.emplace_back(node->left, r + 1, 0);
        }
        return ans;
    }
};
