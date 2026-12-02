// clang-format off
// ============================================================================
// 298. 二叉树最长连续序列 - 方法一：自底向上后序 DFS
//
// 【算法思路】
// 题目要求的连续序列必须沿着「父 -> 子」方向逐层递增 1。
// 定义递归函数 dfs(root) 返回「以节点 root 为起点向下延伸的最长连续序列长度」。
// 先递归获取左、右子树各自的起始长度，默认接上当前节点加 1 得 l 和 r；随后检查：若左孩子非空但 left.val - root.val != 1，说明无法从左孩子延续，将 l 重置为 1；同理对右孩子检查并重置 r。
// 取 t = max(l, r) 更新全局最大值 ans，并将 t 返回给父节点。
//
// 【图示推演】
// 示例：root = [1, null, 3, 2, 4, null, null, null, 5]
//      1
//       ╲
//        3
//       ╱ ╲
//      2   4
//           ╲
//            5
// dfs(5) = 1 -> dfs(4): 5-4==1 -> r=2, ans=2
// dfs(2) = 1 -> dfs(3): 2-3!=1(l=1), 4-3==1(r=3) -> t=3, ans=3
// dfs(1): 3-1!=1 -> r=1 -> 最终 ans = 3
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅在 DFS 中访问一次，n 为二叉树节点数。
// - 空间复杂度：O(n)，递归栈空间取决于树高，最坏链状树为 O(n)。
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
    int longestConsecutive(TreeNode* root) {
        int ans = 0;
        function<int(TreeNode*)> dfs = [&](TreeNode* root) {
            if (!root) {
                return 0;
            }
            // 分别假设左右子树均可接续当前节点，初值为子树结果加 1
            int l = dfs(root->left) + 1;
            int r = dfs(root->right) + 1;
            // 若子节点存在但值不是恰好大 1，则不能延续，重设为单节点长度 1
            if (root->left && root->left->val - root->val != 1) {
                l = 1;
            }
            if (root->right && root->right->val - root->val != 1) {
                r = 1;
            }
            // 以当前节点为起点的最长连续长度更新全局答案并返回
            int t = max(l, r);
            ans = max(ans, t);
            return t;
        };
        dfs(root);
        return ans;
    }
};