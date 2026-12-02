// clang-format off
// ============================================================================
// 563. 二叉树的坡度 - 方法一：递归（后序遍历）
//
// 【算法思路】
// 每个节点的坡度等于左右子树节点值之和的绝对值差，整棵树的坡度是所有节点坡度之和。
// 通过后序 DFS 自底向上返回子树节点总和，回溯时顺便把 |l - r| 累加到全局答案 ans 中。
//
// 【图示推演】
//       4 (|10-16|=6)     后序回溯过程:
//      ╱ ╲                node=3,5,7 -> 坡度 0, 返回和 3,5,7
//     2   9 (|0-7|=7)     node=2     -> |3-5|=2, 返回和 3+5+2=10
//    ╱ ╲   ╲              node=9     -> |0-7|=7, 返回和 0+7+9=16
//   3   5   7             node=4     -> |10-16|=6, 总坡度=2+7+6=15
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数（递归栈空间）。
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
    int findTilt(TreeNode* root) {
        int ans = 0;
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> int {
            // 空节点贡献的子树节点和与坡度均为 0
            if (!root) {
                return 0;
            }
            // 后序递归先求出左右子树的节点值总和
            int l = dfs(root->left), r = dfs(root->right);
            // 累加当前节点的坡度 |l - r|，并向上返回整棵子树的节点和
            ans += abs(l - r);
            return l + r + root->val;
        };
        dfs(root);
        return ans;
    }
};
