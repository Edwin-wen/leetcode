// clang-format off
// ============================================================================
// 515. 在每个树行中找最大值 - 方法一：广度优先搜索（BFS）
//
// 【题目描述】
// 给定一棵二叉树的根节点 root ，请找出该二叉树中每一层的最大值。
//
// 示例1：
//
// [图示见题面]
//
// 输入: root = [1,3,2,5,3,null,9]
// 输出: [1,3,9]
//
// 示例2：
//
// 输入: root = [1,2,3]
// 输出: [1,3]
//
// 提示：
//
// - 二叉树的节点个数的范围是 [0,10^4]
//
// - -2^31 <= Node.val <= 2^31 - 1
//
// 【算法思路】
// 利用队列执行层序遍历，若根节点为空则直接返回空列表。
// 每轮记录当前层节点个数，逐一弹出并维护本层最大值 x，同时将非空左右子节点压入队列供下一层处理；每层结束将 x 追加到结果数组中。
//
// 【图示推演】
// 以 root = [1, 3, 2, 5, 3, null, 9] 为例：
// 第 0 层：[1] -> max = 1, ans = [1]
// 第 1 层：[3, 2] -> max = 3, ans = [1, 3]
// 第 2 层：[5, 3, 9] -> max = 9, ans = [1, 3, 9] -> 返回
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
    vector<int> largestValues(TreeNode* root) {
        vector<int> ans;
        if (!root) {
            return ans;
        }
        queue<TreeNode*> q{{root}};
        while (q.size()) {
            // 初始化当前层最大值为 INT_MIN，按当前队列长度逐层处理
            int x = INT_MIN;
            for (int i = q.size(); i; --i) {
                TreeNode* node = q.front();
                q.pop();
                // 用当前节点值更新本层最大值 x
                x = max(x, node->val);
                // 将非空左右子节点入队构成下一层
                if (node->left) {
                    q.push(node->left);
                }
                if (node->right) {
                    q.push(node->right);
                }
            }
            ans.push_back(x);
        }
        return ans;
    }
};
