// clang-format off
// ============================================================================
// 501. 二叉搜索树中的众数 - 方法二：显式栈中序遍历
//
// 【题目描述】
// 给你一个含重复值的二叉搜索树（BST）的根节点 root ，找出并返回 BST 中的所有 众数（即，出现频率最高的元素）。
//
// 如果树中有不止一个众数，可以按 任意顺序 返回。
//
// 假定 BST 满足如下定义：
//
// - 结点左子树中所含节点的值 小于等于 当前节点的值
//
// - 结点右子树中所含节点的值 大于等于 当前节点的值
//
// - 左子树和右子树都是二叉搜索树
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,2,2]
// 输出：[2]
//
// 示例 2：
//
// 输入：root = [0]
// 输出：[0]
//
// 提示：
//
// - 树中节点的数目在范围 [1, 10^4] 内
//
// - -10^5 <= Node.val <= 10^5
//
// 进阶：你可以不使用额外的空间吗？（假设由递归产生的隐式调用栈的开销不被计算在内）
//
// 【算法思路】
// 在链表形态的深树上递归可能引发栈溢出，因此改用显式栈模拟状态机（0 表示待展开左子树，1 表示待处理当前节点并展开右子树）完成中序遍历。
// 当节点以状态 1 弹栈时按非降序列更新连续计数 cnt 与最大频次 mx，并在出现更大频次时重置结果集、相等时追加当前节点值。
//
// 【图示推演】
// 显式栈帧 (node, state)：
// 弹出 (node, 0) -> 压入 (node, 1) 与 (node->left, 0)（先左后己）
// 弹出 (node, 1) -> 更新 prev / cnt / mx / ans -> 再压入 (node->right, 0)
// 栈空时中序遍历结束，ans 即全部众数
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)。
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
    vector<int> findMode(TreeNode* root) {
        bool has = false;
        int prev = 0, mx = 0, cnt = 0;
        vector<int> ans;
        vector<pair<TreeNode*, int>> stk{{root, 0}};
        while (!stk.empty()) {
            auto [node, state] = stk.back();
            stk.pop_back();
            if (!node) {
                continue;
            }
            // 状态 0：重新压回待访问标记 1，并先压入左子节点
            if (state == 0) {
                stk.emplace_back(node, 1);
                stk.emplace_back(node->left, 0);
                continue;
            }
            // 状态 1：在中序位置统计连续相同节点值的频次
            cnt = has && prev == node->val ? cnt + 1 : 1;
            // 依据 cnt 与 mx 的大小关系更新众数集合与历史最大频次
            if (cnt > mx) {
                ans.clear();
                ans.push_back(node->val);
                mx = cnt;
            } else if (cnt == mx) {
                ans.push_back(node->val);
            }
            prev = node->val;
            has = true;
            stk.emplace_back(node->right, 0);
        }
        return ans;
    }
};
