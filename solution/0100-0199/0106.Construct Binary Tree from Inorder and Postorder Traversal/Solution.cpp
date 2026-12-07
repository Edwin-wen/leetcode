// clang-format off
// ============================================================================
// 106. 从中序与后序遍历序列构造二叉树 - 方法一：哈希表 + 分治递归
//
// 【题目描述】
// 给定两个整数数组 inorder 和 postorder ，其中 inorder 是二叉树的中序遍历， postorder 是同一棵树的后序遍历，请你构造并返回这颗 二叉树 。
//
// 示例 1:
//
// [图示见题面]
//
// 输入：inorder = [9,3,15,20,7], postorder = [9,15,7,20,3]
// 输出：[3,9,20,null,null,15,7]
//
// 示例 2:
//
// 输入：inorder = [-1], postorder = [-1]
// 输出：[-1]
//
// 提示:
//
// - 1 <= inorder.length <= 3000
//
// - postorder.length == inorder.length
//
// - -3000 <= inorder[i], postorder[i] <= 3000
//
// - inorder 和 postorder 都由 不同 的值组成
//
// - postorder 中每一个值都在 inorder 中
//
// - inorder 保证是树的中序遍历
//
// - postorder 保证是树的后序遍历
//
// 【算法思路】
// 中序遍历的顺序为「左子树 -> 根 -> 右子树」，后序遍历为「左子树 -> 右子树 -> 根」。
// 1. 因节点值互不相同，先用哈希表 d 记录中序遍历每个值对应的下标；
// 2. 递归函数 dfs(i, j, n) 表示以 inorder[i..i+n-1] 和 postorder[j..j+n-1] 构造长度为 n 的子树：
//    - 后序区间末元素 v = postorder[j + n - 1] 为当前子树根节点，查表得其在中序中的位置 k = d[v]；
//    - 左子树节点数为 left_len = k - i，右子树节点数为 n - 1 - left_len；
//    - 递归构造左子树 dfs(i, j, k - i) 与右子树 dfs(k + 1, j + k - i, n - k + i - 1)。
//
// 【图示推演】
// 以 inorder = [9, 3, 15, 20, 7], postorder = [9, 15, 7, 20, 3] 为例：
// 根 v = postorder[4] = 3，在中序下标 k = 1：
//   inorder:   [9] | [3] | [15, 20, 7]   (左长 k-i = 1，右长 5-1-1 = 3)
//   postorder: [9] | [15, 7, 20] | [3]
//               ╱            ╲
//          左子树 [9]     右子树 [15,7,20] -> 根 20，左 15，右 7
//
// 【复杂度分析】
// 时间复杂度：O(n)，哈希映射与递归构建每个节点均为 O(1)；空间复杂度：O(n)，哈希表与递归栈开销。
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
    TreeNode* buildTree(vector<int>& inorder, vector<int>& postorder) {
        unordered_map<int, int> d;
        int n = inorder.size();
        // 建立中序节点值到索引的哈希表以支持 O(1) 查找根位置
        for (int i = 0; i < n; ++i) {
            d[inorder[i]] = i;
        }
        function<TreeNode*(int, int, int)> dfs = [&](int i, int j, int n) -> TreeNode* {
            if (n <= 0) {
                return nullptr;
            }
            // 后序区间的最后一个元素即为当前子树根节点
            int v = postorder[j + n - 1];
            int k = d[v];
            // 左子树长度为 k - i，在后序中紧接在左端 j..j+k-i-1
            auto l = dfs(i, j, k - i);
            // 右子树在后序中从 j + k - i 开始，占据剩余 n - 1 - (k - i) 个元素
            auto r = dfs(k + 1, j + k - i, n - k + i - 1);
            return new TreeNode(v, l, r);
        };
        return dfs(0, 0, n);
    }
};