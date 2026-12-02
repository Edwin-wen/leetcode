// clang-format off
// ============================================================================
// 987. 二叉树的垂序遍历 - 方法一：DFS + 排序
// 【算法思路】
// 通过深度优先搜索遍历整棵二叉树，记录每个节点的 (col, row, val) 三元组，其中左子节点坐标为 (row + 1, col - 1)，右子节点为 (row + 1, col + 1)。
// 收集完毕后按 (col, row, val) 三关键字升序排序，再顺序扫描将相同列号的节点值归入同一列表即可。
// 【图示推演】
// 示例：root = [3, 9, 20, null, null, 15, 7]
//   坐标收集：3:(0,0), 9:(1,-1), 20:(1,1), 15:(2,0), 7:(2,2)
//   按 (col,row,val) 排序：(-1,1,9), (0,0,3), (0,2,15), (1,1,20), (2,2,7)
//   按 col 分组输出：[[9], [3, 15], [20], [7]]
// 【复杂度分析】
// 时间复杂度：O(n log n)，瓶颈在于对 n 个节点三元组进行排序。空间复杂度：O(n)。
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
    vector<vector<int>> verticalTraversal(TreeNode* root) {
        vector<tuple<int, int, int>> nodes;
        function<void(TreeNode*, int, int)> dfs = [&](TreeNode* root, int i, int j) {
            if (!root) {
                return;
            }
            // 以 (列, 行, 值) 三元组形式记录当前节点
            nodes.emplace_back(j, i, root->val);
            dfs(root->left, i + 1, j - 1);
            dfs(root->right, i + 1, j + 1);
        };
        dfs(root, 0, 0);
        // 按列号、行号、节点值依次升序排序
        sort(nodes.begin(), nodes.end());
        vector<vector<int>> ans;
        int prev = -2000;
        for (auto [j, _, val] : nodes) {
            // 遇到新列时在答案中开辟新的列表
            if (j != prev) {
                prev = j;
                ans.emplace_back();
            }
            ans.back().push_back(val);
        }
        return ans;
    }
};