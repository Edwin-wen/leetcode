// clang-format off
// ============================================================================
// 1315. 祖父节点值为偶数的节点和 - 方法一：DFS
// 【题目描述】
// 给你一棵二叉树，请你返回满足以下条件的所有节点的值之和：
//
// - 该节点的祖父节点的值为偶数。（一个节点的祖父节点是指该节点的父节点的父节点。）
//
// 如果不存在祖父节点值为偶数的节点，那么返回 0 。
//
// 示例：
//
// [图示见题面]
//
// 输入：root = [6,7,8,2,7,1,3,9,null,1,4,null,null,null,5]
// 输出：18
// 解释：图中红色节点的祖父节点的值为偶数，蓝色节点为这些红色节点的祖父节点。
//
// 提示：
//
// - 树中节点的数目在 1 到 10^4 之间。
//
// - 每个节点的值在 1 到 100 之间。
//
// 【算法思路】
// 自顶向下深度优先搜索，定义 dfs(root, x) 返回以 root 为根且其父节点值为 x 的子树中，所有祖父节点值为偶数的节点值之和。
// 若 x 为偶数，则 root 的左右孩子恰好满足「祖父节点值为偶数」，将其值累加到答案中；同时把 root.val 作为父节点值继续递归左右子树，根节点初始传入奇数 1 占位。
// 【图示推演】
// 示例局部树：6(偶) -> 7(奇) -> 2, 7
// dfs(6, x=1): x 为奇，不加 6 的孩子；递归 dfs(7, 6) 和 dfs(8, 6)
// dfs(7, x=6): x=6 为偶 -> 累加 7 的孩子 2 和 7 (ans += 9)
//              继续传递父值 7 给子树 dfs(2, 7) 与 dfs(7, 7)
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点恰好被访问一次。
// 空间复杂度：O(n)，最坏情况下树退化为链，递归栈深度为 n。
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
    int sumEvenGrandparent(TreeNode* root) {
        function<int(TreeNode*, int)> dfs = [&](TreeNode* root, int x) {
            if (!root) {
                return 0;
            }
            // 递归计算左右子树结果，并将当前节点值作为子节点的父值传递
            int ans = dfs(root->left, root->val) + dfs(root->right, root->val);
            // 若当前节点的父节点值 x 为偶数，则当前节点的孩子满足祖父为偶数
            if (x % 2 == 0) {
                if (root->left) {
                    ans += root->left->val;
                }
                if (root->right) {
                    ans += root->right->val;
                }
            }
            return ans;
        };
        // 根节点没有父节点，传入奇数 1 占位
        return dfs(root, 1);
    }
};