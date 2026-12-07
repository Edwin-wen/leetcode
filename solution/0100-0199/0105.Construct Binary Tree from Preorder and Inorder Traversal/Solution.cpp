// clang-format off
// ============================================================================
// 105. 从前序与中序遍历序列构造二叉树 - 方法一：哈希表 + 分治递归
//
// 【题目描述】
// 给定两个整数数组 preorder 和 inorder ，其中 preorder 是二叉树的先序遍历， inorder 是同一棵树的中序遍历，请构造二叉树并返回其根节点。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
// 输出: [3,9,20,null,null,15,7]
//
// 示例 2:
//
// 输入: preorder = [-1], inorder = [-1]
// 输出: [-1]
//
// 提示:
//
// - 1 <= preorder.length <= 3000
//
// - inorder.length == preorder.length
//
// - -3000 <= preorder[i], inorder[i] <= 3000
//
// - preorder 和 inorder 均 无重复 元素
//
// - inorder 均出现在 preorder
//
// - preorder 保证 为二叉树的前序遍历序列
//
// - inorder 保证 为二叉树的中序遍历序列
//
// 【算法思路】
// 前序遍历的顺序为「根 -> 左子树 -> 右子树」，中序遍历为「左子树 -> 根 -> 右子树」。
// 1. 题目保证节点值互不相同，先用哈希表 d 预处理中序序列中每个值对应的下标，实现 O(1) 定位根节点；
// 2. 设计递归函数 dfs(i, j, n)，表示以 preorder[i..i+n-1] 和 inorder[j..j+n-1] 构造长度为 n 的子树：
//    - 取当前前序首元素 v = preorder[i] 作为根，查表得其在中序中的下标 k = d[v]；
//    - 左子树节点数为 left_len = k - j，右子树节点数为 n - 1 - left_len；
//    - 递归构造左子树 dfs(i + 1, j, k - j) 与右子树 dfs(i + 1 + k - j, k + 1, n - 1 - (k - j))。
//
// 【图示推演】
// 以 preorder = [3, 9, 20, 15, 7], inorder = [9, 3, 15, 20, 7] 为例：
// 根节点 v = preorder[0] = 3，在中序下标 k = 1：
//   preorder: [3] | [9] | [20, 15, 7]   (左长 k-j = 1，右长 5-1-1 = 3)
//   inorder:  [9] | [3] | [15, 20, 7]
//              ╱           ╲
//         左子树 [9]     右子树 [20,15,7] -> 根 20，左 15，右 7
//
// 【复杂度分析】
// 时间复杂度：O(n)，哈希表预处理与每个节点构造均为常数时间；空间复杂度：O(n)，哈希表及递归栈空间。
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
    TreeNode* buildTree(vector<int>& preorder, vector<int>& inorder) {
        int n = preorder.size();
        unordered_map<int, int> d;
        // 预处理中序值到下标的映射，避免每次递归线性扫描
        for (int i = 0; i < n; ++i) {
            d[inorder[i]] = i;
        }
        function<TreeNode*(int, int, int)> dfs = [&](int i, int j, int n) -> TreeNode* {
            // 区间长度 n <= 0 说明子树为空
            if (n <= 0) {
                return nullptr;
            }
            int v = preorder[i];
            // 定位当前根在中序中的下标 k，左子树长度为 k - j
            int k = d[v];
            TreeNode* l = dfs(i + 1, j, k - j);
            // 按左右子树节点数切分前序与中序区间并递归构造
            TreeNode* r = dfs(i + 1 + k - j, k + 1, n - 1 - (k - j));
            return new TreeNode(v, l, r);
        };
        return dfs(0, 0, n);
    }
};