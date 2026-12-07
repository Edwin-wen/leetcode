// clang-format off
// ============================================================================
// 889. 从前序与后序遍历序列构造二叉树 - 方法二：递归（起点与长度表示）
//
// 【题目描述】
// 给定两个整数数组，preorder 和 postorder ，其中 preorder 是一个具有 无重复 值的二叉树的前序遍历，postorder 是同一棵树的后序遍历，重构并返回二叉树。
//
// 如果存在多个答案，您可以返回其中 任何 一个。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：preorder = [1,2,4,5,3,6,7], postorder = [4,5,2,6,7,3,1]
// 输出：[1,2,3,4,5,6,7]
//
// 示例 2:
//
// 输入: preorder = [1], postorder = [1]
// 输出: [1]
//
// 提示：
//
// - 1 <= preorder.length <= 30
//
// - 1 <= preorder[i] <= preorder.length
//
// - preorder 中所有值都 不同
//
// - postorder.length == preorder.length
//
// - 1 <= postorder[i] <= postorder.length
//
// - postorder 中所有值都 不同
//
// - 保证 preorder 和 postorder 是同一棵二叉树的前序遍历和后序遍历
//
// 【算法思路】
// 与方法一核心分治思想相同，但改用三参数 dfs(i, j, n) 表示从前序下标 i、后序下标 j 开始的长度为 n 的子树区间。
// 同样先预处理后序遍历中各节点值的下标映射；若 n == 0 返回空结点，若 n == 1 直接返回单结点。
// 当 n > 1 时，以 preorder[i + 1] 作为左子树根结点，在后序中查得其位置 k，算出左子树大小 m = k - j + 1，右子树长度为 n - m - 1。
//
// 【图示推演】
// 以 preorder = [1, 2, 4, 5, 3, 6, 7], postorder = [4, 5, 2, 6, 7, 3, 1] 为例，初始 dfs(0, 0, 7)：
// 根 = preorder[0] = 1，左子根 = preorder[1] = 2（在 postorder 下标 k = 2）
// 左子树长度 m = 2 - 0 + 1 = 3  ==> 左子树 dfs(1, 0, 3)
// 右子树长度 7 - 3 - 1 = 3      ==> 右子树 dfs(4, 3, 3)
//         1
//       ╱   ╲
//      2     3
//     ╱ ╲   ╱ ╲
//    4   5 6   7
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树结点总数。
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
    TreeNode* constructFromPrePost(vector<int>& preorder, vector<int>& postorder) {
        unordered_map<int, int> pos;
        int n = postorder.size();
        for (int i = 0; i < n; ++i) {
            pos[postorder[i]] = i;
        // 哈希表记录每个结点在后序遍历中的下标
        }
        function<TreeNode*(int, int, int)> dfs = [&](int i, int j, int n) -> TreeNode* {
            // 结点数为 0 时返回空指针
            if (n <= 0) {
                return nullptr;
            }
            // 创建当前子树根结点 preorder[i]
            TreeNode* root = new TreeNode(preorder[i]);
            if (n == 1) {
                return root;
            }
            int k = pos[preorder[i + 1]];
            int m = k - j + 1;
            // 根据左子根在后序的位置 k 算出左子树长度 m
            root->left = dfs(i + 1, j, m);
            root->right = dfs(i + m + 1, k + 1, n - m - 1);
            // 分别以起点与长度递归构建左子树（长 m）和右子树（长 n - m - 1）
            return root;
        };
        return dfs(0, 0, n);
    }
};