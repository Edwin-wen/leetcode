// clang-format off
// ============================================================================
// 606. 根据二叉树创建字符串 - 方法二：显式栈前序遍历
//
// 【算法思路】
// 为避免深树递归栈溢出与反复拼接子串，使用显式栈配合状态机 (node, state) 模拟前序输出到单一字符串缓冲区：
// state=0 首次访问节点并写入值，若非叶子则写左括号并压入 (node, 1) 与左子节点；state=1 表示左子树结束，补右括号，若有右子树则再写左括号并压入 (node, 2) 与右子节点；state=2 补右子树闭括号。
//
// 【图示推演】
// 以 2 -> (null, 4) 为例:
//   弹出 (2, 0): 写入 「2(」, 压入 (2, 1), (null, 0)
//   弹出 (null, 0): 跳过
//   弹出 (2, 1): 写入 「)」 -> 形成 「2()」; 右子非空写入 「(」, 压入 (2, 2), (4, 0)
//   弹出 (4, 0): 叶子写入 「4」
//   弹出 (2, 2): 写入 「)」 -> 最终 「2()(4)」
//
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
    string tree2str(TreeNode* root) {
        string res;
        // 初始化显式栈，压入根节点及初始状态 0
        vector<pair<TreeNode*, int>> stk{{root, 0}};
        while (!stk.empty()) {
            auto [node, state] = stk.back();
            stk.pop_back();
            // state=0：首次访问节点，写入节点值并展开左子树
            if (state == 0) {
                if (!node) {
                    continue;
                }
                res += to_string(node->val);
                // 叶子节点无需输出括号，直接结束当前节点
                if (!node->left && !node->right) {
                    continue;
                }
                res.push_back('(');
                stk.emplace_back(node, 1);
                stk.emplace_back(node->left, 0);
                continue;
            }
            // state=1：左子树已闭合，若存在右子树则开启右子树括号
            if (state == 1) {
                res.push_back(')');
                if (node->right) {
                    res.push_back('(');
                    stk.emplace_back(node, 2);
                    stk.emplace_back(node->right, 0);
                }
                continue;
            }
            // state=2：右子树遍历完毕，补全闭合右括号
            res.push_back(')');
        }
        return res;
    }
};
