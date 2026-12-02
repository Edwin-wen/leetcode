// clang-format off
// ============================================================================
// 1973. 值等于子节点值之和的节点数量 - 方法二：显式栈迭代后序遍历
//
// 【算法思路】
// 1. 当树退化为深度达 10^5 的长链时，递归可能栈溢出；同时子树和最大可达 10^10，需用 64 位整数存储。
// 2. 使用显式栈存储 (node, state)：state=0 表示首次访问，先压入 (node, 1) 完成标记，再依次压入右、左子节点。
// 3. 弹出 state=1 时，左右子树和已计算完毕并存于哈希表 sub 中；判断 l + r == node.val 更新答案，再写入 sub[node] = node.val + l + r。
//
// 【图示推演】
// 栈状态流转（节点 3，左 2 右 1）：
//   弹出 (3,0) -> 压入 (3,1), (1,0), (2,0)
//   依次处理 2 和 1，写入 sub[2]=2, sub[1]=1
//   弹出 (3,1) -> l=2, r=1, l+r==3 (ans++) -> sub[3]=6
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈、出栈各两次。
// 空间复杂度：O(n)，用于存储显式栈与子树和哈希表 sub。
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
    int equalToDescendants(TreeNode* root) {
        int ans = 0;
        unordered_map<TreeNode*, long long> sub;
        vector<pair<TreeNode*, int>> stk;
        if (root) {
            stk.emplace_back(root, 0);
        }
        while (!stk.empty()) {
            auto [node, state] = stk.back();
            stk.pop_back();
            // 首次访问：压入完成标记 1 及右、左子节点以实现后序遍历
            if (state == 0) {
                stk.emplace_back(node, 1);
                if (node->right) {
                    stk.emplace_back(node->right, 0);
                }
                if (node->left) {
                    stk.emplace_back(node->left, 0);
                }
                continue;
            }
            // 左右子树均已汇总，从哈希表读取子树和
            long long l = node->left ? sub[node->left] : 0;
            long long r = node->right ? sub[node->right] : 0;
            // 比较子孙和与当前节点值并记录整棵子树和
            ans += l + r == node->val;
            sub[node] = node->val + l + r;
        }
        return ans;
    }
};
