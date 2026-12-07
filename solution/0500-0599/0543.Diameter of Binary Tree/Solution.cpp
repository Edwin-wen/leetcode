// clang-format off
// ============================================================================
// 543. 二叉树的直径 - 方法一：深度优先搜索 (DFS)
//
// 【题目描述】
// 给你一棵二叉树的根节点，返回该树的 直径 。
//
// 二叉树的 直径 是指树中任意两个节点之间最长路径的 长度 。这条路径可能经过也可能不经过根节点 root 。
//
// 两节点之间路径的 长度 由它们之间边数表示。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5]
// 输出：3
// 解释：3 ，取路径 [4,2,1,3] 或 [5,2,1,3] 的长度。
//
// 示例 2：
//
// 输入：root = [1,2]
// 输出：1
//
// 提示：
//
// - 树中节点数目在范围 [1, 10^4] 内
//
// - -100 <= Node.val <= 100
//
// 【算法思路】
// 二叉树中任意一条简单路径都可以看作「以某个节点为最高拐点，向下分别延伸至左子树和右子树某节点」的路径。
// 因此经过节点 root 的最长路径边数，恰好等于其左子树最大深度 l 与右子树最大深度 r 之和（l + r）。
// 设计递归函数 dfs(root) 返回以 root 为根的子树最大深度（空节点返回 0，否则返回 1 + max(l, r)）；在回溯计算深度的同时，顺便用 l + r 更新全局最大直径 ans。
//
// 【图示推演】
// 示例：root = [1, 2, 3, 4, 5]（4、5 为 2 的左右子，3 为 1 的右子）
// 节点 4、5、3：左右深度均为 0 -> ans=0，返回深度 1
// 节点 2：l=1, r=1 -> ans = max(0, 1+1) = 2，返回深度 1 + max(1, 1) = 2
// 节点 1：l=2, r=1 -> ans = max(2, 2+1) = 3，返回深度 3 -> 最终直径 ans = 3
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅被访问一次，n 为二叉树节点数。
// - 空间复杂度：O(n)，递归栈深度最坏情况下等于树高 O(n)。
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
    int diameterOfBinaryTree(TreeNode* root) {
        int ans = 0;
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> int {
            if (!root) {
                return 0;
            }
            // 分别递归求取左、右子树的最大深度
            int l = dfs(root->left);
            int r = dfs(root->right);
            // 用经过当前节点的路径长度 l + r 刷新全局直径最大值
            ans = max(ans, l + r);
            // 返回当前子树深度 1 + max(l, r) 供上层节点计算
            return 1 + max(l, r);
        };
        dfs(root);
        return ans;
    }
};
