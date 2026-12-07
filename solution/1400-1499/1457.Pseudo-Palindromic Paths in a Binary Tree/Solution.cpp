// clang-format off
// ============================================================================
// 1457. 二叉树中的伪回文路径 - 方法一：DFS + 位运算状态压缩
// 【题目描述】
// 给你一棵二叉树，每个节点的值为 1 到 9 。我们称二叉树中的一条路径是 「伪回文」的，当它满足：路径经过的所有节点值的排列中，存在一个回文序列。
//
// 请你返回从根到叶子节点的所有路径中 伪回文 路径的数目。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [2,3,1,3,1,null,1]
// 输出：2
// 解释：上图为给定的二叉树。总共有 3 条从根到叶子的路径：红色路径 [2,3,3] ，绿色路径 [2,1,1] 和路径 [2,3,1] 。
// 在这些路径中，只有红色和绿色的路径是伪回文路径，因为红色路径 [2,3,3] 存在回文排列 [3,2,3] ，绿色路径 [2,1,1] 存在回文排列 [1,2,1] 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [2,1,1,1,3,null,null,null,null,null,1]
// 输出：1
// 解释：上图为给定二叉树。总共有 3 条从根到叶子的路径：绿色路径 [2,1,1] ，路径 [2,1,3,1] 和路径 [2,1] 。
// 这些路径中只有绿色路径是伪回文路径，因为 [2,1,1] 存在回文排列 [1,2,1] 。
//
// 示例 3：
//
// 输入：root = [9]
// 输出：1
//
// 提示：
//
// - 给定二叉树的节点数目在范围 [1, 10^5] 内
//
// - 1 <= Node.val <= 9
//
// 【算法思路】
// 一条路径能重排为回文，当且仅当路径上出现次数为奇数的数字至多有 1 个。
// 由于节点值仅在 1..9 之间，用 10 位二进制整数 mask 的第 v 位记录数字 v 出现次数的奇偶性（异或 1 << v）。
// DFS 到达叶子节点时，判断 mask & (mask - 1) == 0（即二进制中至多 1 个 1）即可 O(1) 判定是否为伪回文路径。
// 【图示推演】
// 路径 [2, 3, 3]：mask 变化 0 -> (1<<2) -> (1<<2)^(1<<3) -> (1<<2)
// 到达叶子：mask = 0b100, mask & (mask - 1) = 0 -> 伪回文(+1)
// 路径 [2, 3, 1]：mask = (1<<2)^(1<<3)^(1<<1) = 0b1110, mask & (mask - 1) != 0 -> 非伪回文
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(h)（最坏 O(n)），其中 n 为节点数，h 为树高。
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
    int pseudoPalindromicPaths(TreeNode* root) {
        function<int(TreeNode*, int)> dfs = [&](TreeNode* root, int mask) {
            if (!root) {
                return 0;
            }
            // 翻转数字 root->val 对应的奇偶状态位
            mask ^= 1 << root->val;
            if (!root->left && !root->right) {
                // 到达叶子节点，判断 mask 中 1 的个数是否不超过 1
                return (mask & (mask - 1)) == 0 ? 1 : 0;
            }
            // 累加左右子树的伪回文路径数
            return dfs(root->left, mask) + dfs(root->right, mask);
        };
        return dfs(root, 0);
    }
};
