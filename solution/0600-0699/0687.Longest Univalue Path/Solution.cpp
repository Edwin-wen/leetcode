// clang-format off
// ============================================================================
// 687. 最长同值路径 - 方法一：树形 DFS
//
// 【题目描述】
// 给定一个二叉树的 root ，返回 最长的路径的长度 ，这个路径中的 每个节点具有相同值 。 这条路径可以经过也可以不经过根节点。
//
// 两个节点之间的路径长度 由它们之间的边数表示。
//
// 示例 1:
//
// [图示见题面]
//
// 输入：root = [5,4,5,1,1,5]
// 输出：2
//
// 示例 2:
//
// [图示见题面]
//
// 输入：root = [1,4,5,4,4,5]
// 输出：2
//
// 提示:
//
// - 树的节点数的范围是 [0, 10^4]
//
// - -1000 <= Node.val <= 1000
//
// - 树的深度将不超过 1000
//
// 【算法思路】
// 同值路径既可以是一条从祖先到后代的直链，也可以在某个节点 root 处「左支 + 根 + 右支」拐弯拼接，路径长度按边数统计。
// 设计递归函数 dfs(root)，返回以 root 为上端点、只能向左右其中一侧向下延伸的最长同值路径边数。
// 先递归求得左、右子树各自向下延伸的最长同值边数 l 和 r：若左孩子存在且值等于 root.val，则左分支可接上当前边，令 l = l + 1，否则清零；右分支同理处理 r。
// 以 root 为拐点的完整同值路径长度为 l + r，用其更新全局最大值 ans；而 root 能继续向上提供给父节点的只能是单侧最长边数 max(l, r)。
//
// 【图示推演】
// 示例：root = [5, 4, 5, 1, 1, 5]
//         5(A)
//        ╱    ╲
//      4       5(B)
//     ╱ ╲        ╲
//    1   1        5(C)
// 1) 叶节点 1、1、5(C) 返回 0
// 2) 节点 4：左右孩子值均为 1 != 4 -> l=0, r=0，返回 0
// 3) 节点 5(B)：右孩子 5(C) 同值 -> l=0, r=0+1=1，ans=max(0, 1)=1，返回 1
// 4) 根 5(A)：左 4!=5 -> l=0；右 5(B)==5 -> r=1+1=2，ans=max(1, 0+2)=2
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅在 DFS 中被访问一次，n 为节点总数。
// - 空间复杂度：O(n)，递归栈深度最坏为树的高度 O(n)。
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
    int longestUnivaluePath(TreeNode* root) {
        int ans = 0;
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> int {
            if (!root) {
                return 0;
            }
            // 递归计算左右子树向下延伸的最长同值路径边数
            int l = dfs(root->left);
            int r = dfs(root->right);
            // 判断左、右子节点是否与当前节点同值，决定是否接续该边
            l = root->left && root->left->val == root->val ? l + 1 : 0;
            r = root->right && root->right->val == root->val ? r + 1 : 0;
            // 用经过当前节点的左右拼接路径 l + r 更新答案
            ans = max(ans, l + r);
            // 向父节点返回单侧最长同值边数 max(l, r)
            return max(l, r);
        };
        dfs(root);
        return ans;
    }
};
