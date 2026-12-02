// clang-format off
// ============================================================================
// 662. 二叉树最大宽度 - 方法一：BFS 层序遍历（堆式编号）
//
// 【算法思路】
// 将二叉树看作满二叉树进行堆式编号：根节点编号为 1，若某节点编号为 i，则其左子节点编号为 2i（即 i << 1），右子节点编号为 2i + 1（即 i << 1 | 1）。
// 使用队列按层进行广度优先遍历，队列中同时保存节点指针与其对应的编号。到达每一层时，当前队列首尾恰好分别是该层最左与最右的非空节点，因此该层宽度为「队尾编号 - 队首编号 + 1」，用于更新全局最大宽度 ans。
// 注意当树较深时编号可能呈指数增长溢出 32 位整数，可在入队下一层子节点时对编号减去当前层首个节点的基准偏移（如 C++ 实现），或在动态精度类型中直接计算。
//
// 【图示推演】
// 示例：root = [1, 3, 2, 5, 3, null, 9]
// 第 1 层：[(1, id=1)] -> 宽度 = 1 - 1 + 1 = 1
// 第 2 层：[(3, id=2), (2, id=3)] -> 宽度 = 3 - 2 + 1 = 2
// 第 3 层：[(5, id=4), (3, id=5), (9, id=7)] -> 宽度 = 7 - 4 + 1 = 4
// 全局最大宽度为 4
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点至多入队和出队各一次。
// - 空间复杂度：O(n)，队列在最宽层最多存储 O(n) 个节点。
//
// 【语言实现说明】
// 入队下一层时将子编号减去 2*i（i 为本层队首编号），把每层编号归零化以防止 32 位有符号整数溢出。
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
    int widthOfBinaryTree(TreeNode* root) {
        queue<pair<TreeNode*, int>> q;
        q.push({root, 1});
        int ans = 0;
        while (!q.empty()) {
            // 当前层宽度等于队尾最右节点编号减去队首最左节点编号再加 1
            ans = max(ans, q.back().second - q.front().second + 1);
            int i = q.front().second;
            for (int n = q.size(); n; --n) {
                auto p = q.front();
                q.pop();
                root = p.first;
                int j = p.second;
                // 减去本层首节点派生基准 (i << 1)，等效归零重编号以防 int 溢出
                if (root->left) q.push({root->left, (j << 1) - (i << 1)});
                // 右子节点编号为 j << 1 | 1，同样扣除基准偏移量
                if (root->right) q.push({root->right, (j << 1 | 1) - (i << 1)});
            }
        }
        return ans;
    }
};