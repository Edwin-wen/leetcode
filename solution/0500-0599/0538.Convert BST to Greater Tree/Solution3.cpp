// clang-format off
// ============================================================================
// 538. 把二叉搜索树转换为累加树 - 方法三：显式栈反中序遍历
//
// 【题目描述】
// 给出二叉 搜索 树的根节点 root，该树的节点值各不相同，请你将其转换为累加树（Greater Sum Tree），将其转换为一个更大的树，使得原始二叉搜索树中的每个节点值都变为原本值加上原本二叉搜索树中所有比该节点值大的节点值的总和。
//
// 提醒一下，二叉搜索树满足下列约束条件：
//
// - 节点的左子树仅包含键 小于 节点键的节点。
//
// - 节点的右子树仅包含键 大于 节点键的节点。
//
// - 左右子树也必须是二叉搜索树。
//
// 注意：本题和 1038: https://leetcode.cn/problems/binary-search-tree-to-greater-sum-tree/ 相同
//
// 示例 1：
//
// [图示见题面]
//
// 输入：[4,1,6,0,2,5,7,null,null,null,3,null,null,null,8]
// 输出：[30,36,21,36,35,26,15,null,null,null,33,null,null,null,8]
//
// 示例 2：
//
// 输入：root = [0,null,1]
// 输出：[1,null,1]
//
// 示例 3：
//
// 输入：root = [1,0,2]
// 输出：[3,3,2]
//
// 示例 4：
//
// 输入：root = [3,2,4,1]
// 输出：[7,9,4,10]
//
// 提示：
//
// - 树中的节点数介于 0 和 10^4^ 之间。
//
// - 每个节点的值介于 -10^4 和 10^4 之间。
//
// - 树中的所有值 互不相同 。
//
// - 给定的树为二叉搜索树。
//
// 【算法思路】
// 当树退化为长度为 10^4 的右侧单链时，递归反中序遍历存在栈溢出风险；改用显式栈模拟「右-根-左」遍历顺序。
// 栈中存储 (node, state)：state == 0 表示首次访问，先压入 (node, 1) 再压入右孩子 (node.right, 0)，确保右子树先被处理；
// 当弹出 state == 1 的节点时，右子树中所有更大值均已累加进 s，此时更新 s += node.val、写回 node.val = s，再压入左孩子 (node.left, 0)。
//
// 【图示推演】
// 示例：root = [1, 0, 2]，初始栈 [(1, 0)], s = 0
// 弹 (1,0) -> 压 (1,1), (2,0); 弹 (2,0) -> 压 (2,1)
// 弹 (2,1) -> s=2, 2.val=2; 弹 (1,1) -> s=3, 1.val=3, 压 (0,0)
// 弹 (0,0) -> 压 (0,1); 弹 (0,1) -> s=3, 0.val=3 -> 返回原树根
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点至多入栈和出栈各两次。
// - 空间复杂度：O(n)，显式栈最多同时保存 O(n) 个节点状态帧。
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
    TreeNode* convertBST(TreeNode* root) {
        int s = 0;
        // 显式栈保存 (节点, 状态)，0 为待访问右子树，1 为待累加写回
        vector<pair<TreeNode*, int>> stk{{root, 0}};
        while (!stk.empty()) {
            auto [node, state] = stk.back();
            stk.pop_back();
            if (!node) {
                continue;
            }
            // 首次出栈时将自身标为 1 重新入栈，再压入右孩子使其优先处理
            if (state == 0) {
                stk.emplace_back(node, 1);
                stk.emplace_back(node->right, 0);
                continue;
            }
            // 右子树已处理完毕，累加当前值并写回，随后压入左孩子
            s += node->val;
            node->val = s;
            stk.emplace_back(node->left, 0);
        }
        return root;
    }
};
