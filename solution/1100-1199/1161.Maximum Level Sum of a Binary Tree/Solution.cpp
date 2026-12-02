// clang-format off
// ============================================================================
// 1161. 最大层内元素和 - 方法一：BFS
// 【算法思路】
// 使用队列按层进行广度优先搜索（BFS），每轮取出当前层全部节点并累加其节点值得到该层元素和 s，同时将子节点加入队列。
// 维护全局最大层和 mx 与对应层号 ans；仅当 s 严格大于 mx 时才更新，从而在多层并列最大时自动保留最小层号。
// 【图示推演】
// 以 root = [1, 7, 0, 7, -8, null, null] 为例：
//   第 1 层: [1]      -> s = 1,  mx = 1, ans = 1
//   第 2 层: [7, 0]   -> s = 7,  mx = 7, ans = 2
//   第 3 层: [7, -8]  -> s = -1, mx = 7, ans = 2
// 最终返回最大层和对应的最小层号 ans = 2。
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入队出队各一次；空间复杂度：O(n)，队列最多存储一层节点。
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
    int maxLevelSum(TreeNode* root) {
        queue<TreeNode*> q{{root}};
        int mx = INT_MIN;
        int ans = 0;
        int i = 0;
        while (!q.empty()) {
            ++i;
            int s = 0;
            // 固定当前层节点数，逐个出队并累加本层元素和
            for (int n = q.size(); n; --n) {
                root = q.front();
                q.pop();
                s += root->val;
                if (root->left) {
                    q.push(root->left);
                }
                // 将下一层非空左右子节点入队
                if (root->right) {
                    q.push(root->right);
                }
            }
            // 严格大于时更新最大层和与最小层号
            if (mx < s) {
                mx = s;
                ans = i;
            }
        }
        return ans;
    }
};
