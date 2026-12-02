// clang-format off
// ============================================================================
// 314. 二叉树的垂直遍历 - 方法一：DFS 记录深度与列偏移 + 排序
//
// 【算法思路】
// 设根节点处于水平列偏移 offset = 0、深度 depth = 0。递归时，左孩子转移为 (depth + 1, offset - 1)，右孩子转移为 (depth + 1, offset + 1)。
// 用有序映射（或字典后对列键排序）按 offset 分桶收集所有节点的 (depth, val) 二元组。
// 由于先序 DFS 总是先访问左子树再访问右子树，同列同深度的节点已天然满足从左到右的相对顺序；只需对每个列桶内部按 depth 升序（稳定）排序，再提取节点值即可。
//
// 【图示推演】
// 示例：root = [3, 9, 20, null, null, 15, 7]
//      3 (d=0, off=0)
//     ╱ ╲
//    9   20 (d=1, off=-1, +1)
//       ╱  ╲
//      15   7 (d=2, off=0, +2)
// 分桶并按深度排序：-1:[9], 0:[3,15], 1:[20], 2:[7]
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，DFS 遍历 O(n)，按列键及列内按深度排序总计不超过 O(n log n)。
// - 空间复杂度：O(n)，哈希表与递归调用栈共占用线性空间。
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
using pii = pair<int, int>;

class Solution {
public:
    map<int, vector<pii>> d;

    vector<vector<int>> verticalOrder(TreeNode* root) {
        dfs(root, 0, 0);
        vector<vector<int>> ans;
        for (auto& [_, v] : d) {
            // 对同一列内的节点按深度 depth 从小到大排序
            sort(v.begin(), v.end(), [&](pii& a, pii& b) {
                return a.first < b.first;
            });
            vector<int> t;
            for (auto& x : v) {
                t.push_back(x.second);
            }
            ans.push_back(t);
        }
        return ans;
    }

    void dfs(TreeNode* root, int depth, int offset) {
        if (!root) return;
        // 将当前节点按列偏移 offset 归入对应桶，记录 (depth, val)
        d[offset].push_back({depth, root->val});
        // 左子树列偏移减 1，右子树列偏移加 1
        dfs(root->left, depth + 1, offset - 1);
        dfs(root->right, depth + 1, offset + 1);
    }
};