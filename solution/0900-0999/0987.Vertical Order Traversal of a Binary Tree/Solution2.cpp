// clang-format off
// ============================================================================
// 987. 二叉树的垂序遍历 - 方法二：BFS + 排序
// 【算法思路】
// 使用广度优先搜索遍历二叉树，同时用双端队列 columnsValues 动态维护从最左列 leftmostCol 到最右列 rightmostCol 的各列节点列表。
// 每当遇到新列时在双端队列头部或尾部扩展空桶，通过下标 col - leftmostCol 实现 O(1) 定位并存入 (row, val)；遍历结束后对每列按 (row, val) 排序并提取节点值。
// 【图示推演】
// 示例：root = [3, 9, 20, null, null, 15, 7]
//   BFS 入队：(3,0,0) -> (9,1,-1) 左扩桶, (20,1,1) 右扩桶 -> (15,2,0), (7,2,2) 右扩桶
//   各列桶 (row,val)：col=-1:[(1,9)], col=0:[(0,3),(2,15)], col=1:[(1,20)], col=2:[(2,7)]
//   每列排序并提取值：[[9], [3, 15], [20], [7]]
// 【复杂度分析】
// 时间复杂度：O(n log n)，最坏情况下所有节点集中在少数列中排序耗时 O(n log n)。空间复杂度：O(n)。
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
        // Each tuple format: {tree node, row, column}.
        deque<tuple<TreeNode*, int, int>> queue = {{root, 0, 0}};

        // Each tuple format: {row, value}.
        deque<vector<tuple<int, int>>> columnsValues = {{}};

        int leftmostCol = 0, rightmostCol = 0;

        while (!queue.empty()) {
            auto [node, row, column] = queue.front();
            queue.pop_front();

            // 列号小于当前最左列时，在双端队列头部扩展新桶
            if (column < leftmostCol) {
                leftmostCol = column;
                columnsValues.push_front({});
            }

            // 列号大于当前最右列时，在双端队列尾部扩展新桶
            if (column > rightmostCol) {
                rightmostCol = column;
                columnsValues.push_back({});
            }

            // 通过偏移量 column - leftmostCol 定位对应列桶
            columnsValues[column - leftmostCol].push_back({row, node->val});

            if (node->left != nullptr)
                queue.push_back({node->left, row + 1, column - 1});

            if (node->right != nullptr)
                queue.push_back({node->right, row + 1, column + 1});
        }

        vector<vector<int>> verticalTraversal = {};

        for (auto columnValues : columnsValues) { // Need to sort so no const.
            verticalTraversal.push_back({});

            // 对单列内的 (行, 值) 排序以满足同行按值升序要求
            sort(columnValues.begin(), columnValues.end());
            for (const auto& [row, value] : columnValues)
                verticalTraversal.back().push_back(value);
        }

        return verticalTraversal;
    }
};