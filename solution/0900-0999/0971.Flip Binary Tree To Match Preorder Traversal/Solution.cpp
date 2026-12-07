// clang-format off
// ============================================================================
// 971. 翻转二叉树以匹配先序遍历 - 方法一：DFS 贪心匹配
//
// 【题目描述】
// 给你一棵二叉树的根节点 root ，树中有 n 个节点，每个节点都有一个不同于其他节点且处于 1 到 n 之间的值。
//
// 另给你一个由 n 个值组成的行程序列 voyage ，表示 预期 的二叉树 先序遍历 结果。
//
// 通过交换节点的左右子树，可以 翻转 该二叉树中的任意节点。例，翻转节点 1 的效果如下：
//
// [图示见题面]
//
// 请翻转 最少 的树中节点，使二叉树的 先序遍历 与预期的遍历行程 voyage 相匹配 。
//
// 如果可以，则返回 翻转的 所有节点的值的列表。你可以按任何顺序返回答案。如果不能，则返回列表 [-1]。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2], voyage = [2,1]
// 输出：[-1]
// 解释：翻转节点无法令先序遍历匹配预期行程。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,2,3], voyage = [1,3,2]
// 输出：[1]
// 解释：交换节点 2 和 3 来翻转节点 1 ，先序遍历可以匹配预期行程。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：root = [1,2,3], voyage = [1,2,3]
// 输出：[]
// 解释：先序遍历已经匹配预期行程，所以不需要翻转节点。
//
// 提示：
//
// - 树中的节点数目为 n
//
// - n == voyage.length
//
// - 1
//
// - 1
//
// - 树中的所有值 互不相同
//
// - voyage 中的所有值 互不相同
//
// 【算法思路】
// 二叉树节点值互不相同且与 voyage 构成 1..n 的排列，因此先序遍历中每个位置的期望值唯一确定。
// 使用全局下标 i 同步推进先序遍历：访问当前节点 root 时，若 root.val != voyage[i]，则无论如何翻转均无法匹配，标记失败返回 [-1]。
// 否则 i 自增 1；此时若左子树存在且左孩子值不等于下一期望值 voyage[i]，则必须翻转当前节点（记录 root.val），先递归右子树再递归左子树；否则按常规「先左后右」递归。
//
// 【图示推演】
// 以 root = [1, 2, 3], voyage = [1, 3, 2] 为例：
//   1. 访问节点 1：与 voyage[0]=1 匹配，i 增至 1。
//   2. 左孩子 2 != voyage[1]=3，触发翻转：ans.push(1)。
//   3. 先遍历右子树（节点 3 == voyage[1]，i->2），再遍历左子树（节点 2 == voyage[2]，i->3）。
//   匹配成功，返回 [1]。
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为树节点数。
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
    vector<int> flipMatchVoyage(TreeNode* root, vector<int>& voyage) {
        bool ok = true;
        int i = 0;
        vector<int> ans;
        function<void(TreeNode*)> dfs = [&](TreeNode* root) {
            if (!root || !ok) {
                return;
            }
            // 当前节点值与先序序列期望值不一致，无法通过翻转修复，标记失败
            if (root->val != voyage[i]) {
                ok = false;
                return;
            }
            ++i;
            // 若左孩子存在且不匹配下一个期望值，只能翻转当前节点并先走右子树
            if (!root->left || root->left->val == voyage[i]) {
                dfs(root->left);
                dfs(root->right);
            } else {
                // 记录被翻转节点的值，按右、左顺序继续先序校验
                ans.push_back(root->val);
                dfs(root->right);
                dfs(root->left);
            }
        };
        dfs(root);
        // 若中途匹配失败则返回 [-1]，否则返回翻转节点列表
        return ok ? ans : vector<int>{-1};
    }
};