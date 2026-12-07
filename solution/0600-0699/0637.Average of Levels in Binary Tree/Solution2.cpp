// clang-format off
// ============================================================================
// 637. 二叉树的层平均值 - 方法二：DFS
//
// 【题目描述】
// 给定一个非空二叉树的根节点 root , 以数组的形式返回每一层节点的平均值。与实际答案相差 10^-5 以内的答案可以被接受。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,9,20,null,null,15,7]
// 输出：[3.00000,14.50000,11.00000]
// 解释：第 0 层的平均值为 3,第 1 层的平均值为 14.5,第 2 层的平均值为 11 。
// 因此返回 [3, 14.5, 11] 。
//
// 示例 2:
//
// [图示见题面]
//
// 输入：root = [3,9,20,15,7]
// 输出：[3.00000,14.50000,11.00000]
//
// 提示：
//
// - 树中节点数量在 [1, 10^4] 范围内
//
// - -2^31 <= Node.val <= 2^31 - 1
//
// 【算法思路】
// 在深度优先遍历时携带当前深度 i，用数组 s 和 cnt 分别累计每一层的节点值总和与节点个数。
// 首次到达深度 i（即 len(s) == i）时追加新层条目，否则在对应下标处累加；遍历完成后逐层计算 s[i] / cnt[i] 即为各层平均值。
//
// 【图示推演】
// root = [3, 9, 20, null, null, 15, 7]
//   dfs(3,  0): s=[3],       cnt=[1]
//   dfs(9,  1): s=[3, 9],    cnt=[1, 1]
//   dfs(20, 1): s=[3, 29],   cnt=[1, 2]
//   dfs(15, 2) & dfs(7, 2): s=[3, 29, 22], cnt=[1, 2, 2]
// 逐层相除 => [3.0, 14.5, 11.0]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（最坏递归深度与层数组），其中 n 为二叉树节点数。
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

using ll = long long;

class Solution {
public:
    vector<ll> s;
    vector<int> cnt;

    vector<double> averageOfLevels(TreeNode* root) {
        dfs(root, 0);
        vector<double> ans(s.size());
        for (int i = 0; i < s.size(); ++i) {
            // DFS 统计完成后，逐层计算节点和与节点数之比
            ans[i] = (s[i] * 1.0 / cnt[i]);
        }
        return ans;
    }

    void dfs(TreeNode* root, int i) {
        if (!root) return;
        // 首次到达深度 i 时为该层新建总和与计数项
        if (s.size() == i) {
            s.push_back(root->val);
            cnt.push_back(1);
        } else {
            // 已访问过该深度时直接向第 i 层累加数值与数量
            s[i] += root->val;
            cnt[i]++;
        }
        dfs(root->left, i + 1);
        dfs(root->right, i + 1);
    }
};