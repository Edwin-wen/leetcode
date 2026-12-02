// clang-format off
// ============================================================================
// 129. 求根节点到叶节点数字之和 - 方法一：DFS
//
// 【算法思路】
// 从根节点向下遍历每条路径时，每向下走一层就把已有路径前缀数字乘 10 并加上当前节点值，即 s = s * 10 + root.val。
// 定义 dfs(root, s) 返回以当前节点为起点、已携带前缀数值 s 时，该子树内所有根到叶路径代表的数字总和。
// 若节点为空返回 0；若当前节点为叶子节点（左右子树均为空），则直接返回完整数字 s；否则递归累加左右子树的返回值。
//
// 【图示推演】
// 示例：root = [4, 9, 0, 5, 1]
//         4 (s=4)
//        ╱ ╲
//   (49) 9   0 (s=40, 叶子 -> 返回 40)
//      ╱ ╲
//    5     1
// (495)   (491)
// 总和 = (495 + 491) + 40 = 1026
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅被访问一次，n 为节点总数。
// - 空间复杂度：O(h)，h 为二叉树高度（递归栈开销），最坏 O(n)。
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
    int sumNumbers(TreeNode* root) {
        function<int(TreeNode*, int)> dfs = [&](TreeNode* root, int s) -> int {
            if (!root) return 0;
            // 沿路径向下累积十进制数值 s * 10 + val
            s = s * 10 + root->val;
            // 仅在无左右子节点的真正叶子处结算并返回数字
            if (!root->left && !root->right) return s;
            // 递归合并左右子树贡献的路径数字之和
            return dfs(root->left, s) + dfs(root->right, s);
        };
        return dfs(root, 0);
    }
};