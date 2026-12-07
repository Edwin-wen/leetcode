// clang-format off
// ============================================================================
// 437. 路径总和 III - 方法一：前缀和 + 哈希表 + 回溯
//
// 【题目描述】
// 给定一个二叉树的根节点 root ，和一个整数 targetSum ，求该二叉树里节点值之和等于 targetSum 的 路径 的数目。
//
// 路径 不需要从根节点开始，也不需要在叶子节点结束，但是路径方向必须是向下的（只能从父节点到子节点）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [10,5,-3,3,2,null,11,3,-2,null,1], targetSum = 8
// 输出：3
// 解释：和等于 8 的路径有 3 条，如图所示。
//
// 示例 2：
//
// 输入：root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
// 输出：3
//
// 提示:
//
// - 二叉树的节点个数的范围是 [0,1000]
//
// - -10^9
//
// - -1000
//
// 【算法思路】
// 树上自顶向下的路径和问题，可转化为从根节点到当前节点的路径前缀和之差：若祖先节点前缀和为 s - targetSum，则该祖先的下一节点到当前节点的路径和恰好为 targetSum。
// 先序递归遍历二叉树并维护全局哈希表 cnt（记录当前根到当前节点路径上各前缀和的出现次数，初始 cnt[0] = 1 以覆盖从根节点直接起步的路径）。
// 到达节点 node 时先累加当前前缀和 s，将 cnt[s - targetSum] 计入答案，再将 cnt[s] 加 1 递归左右子树；离开节点回溯时务必将 cnt[s] 减 1，防止跨分支误匹配。
//
// 【图示推演】
// 以根到路径 10 -> 5 -> 3，targetSum = 8 为例（初始 cnt = {0: 1}）：
//   访问 10: s=10, 查 cnt[10-8=2]=0; cnt[10]=1
//   访问  5: s=15, 查 cnt[15-8=7]=0; cnt[15]=1
//   访问  3: s=18, 查 cnt[18-8=10]=1 -> 找到路径 5->3 (和=8)！
//   回溯离开 3 和 5 时，分别将 cnt[18]、cnt[15] 减 1，避免影响右子树。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点访问一次且哈希表操作为 O(1)。
// 空间复杂度：O(n)，哈希表与递归栈在最坏情况下均占用 O(n) 空间。
//
// 【语言实现说明】
// C++ 版本使用 long long 累加前缀和避免 32 位整数溢出，并采用 C++23 的 deducing this (this auto&& dfs) 实现递归 lambda。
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
    int pathSum(TreeNode* root, int targetSum) {
        unordered_map<long long, int> cnt;
        // 初始化前缀和 0 出现 1 次，用于统计从根节点出发的合法路径
        cnt[0] = 1;
        auto dfs = [&](this auto&& dfs, TreeNode* node, long long s) -> int {
            if (!node) {
                return 0;
            }
            s += node->val;
            // 先查询差值前缀和出现次数，再把当前前缀和写入哈希表（防止空路径误算）
            int ans = cnt[s - targetSum];
            ++cnt[s];
            ans += dfs(node->left, s) + dfs(node->right, s);
            // 离开当前子树时回溯撤销 cnt[s]，避免污染兄弟分支
            --cnt[s];
            return ans;
        };
        return dfs(root, 0);
    }
};