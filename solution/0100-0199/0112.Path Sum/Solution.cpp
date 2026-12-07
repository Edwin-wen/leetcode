// clang-format off
// ============================================================================
// 112. 路径总和 - 方法一：深度优先搜索（DFS）
//
// 【题目描述】
// 给你二叉树的根节点 root 和一个表示目标和的整数 targetSum 。判断该树中是否存在 根节点到叶子节点 的路径，这条路径上所有节点值相加等于目标和 targetSum 。如果存在，返回 true ；否则，返回 false 。
//
// 叶子节点 是指没有子节点的节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [5,4,8,11,null,13,4,7,2,null,null,null,1], targetSum = 22
// 输出：true
// 解释：等于目标和的根节点到叶节点路径如上图所示。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,2,3], targetSum = 5
// 输出：false
// 解释：树中存在两条根节点到叶子节点的路径：
// (1 --> 2): 和为 3
// (1 --> 3): 和为 4
// 不存在 sum = 5 的根节点到叶子节点的路径。
//
// 示例 3：
//
// 输入：root = [], targetSum = 0
// 输出：false
// 解释：由于树是空的，所以不存在根节点到叶子节点的路径。
//
// 提示：
//
// - 树中节点的数目在范围 [0, 5000] 内
//
// - -1000 <= Node.val <= 1000
//
// - -1000 <= targetSum <= 1000
//
// 【算法思路】
// 从根节点向下递归遍历，在路径延伸的过程中同步维护路径累计和（或剩余目标和）：
// 1. 若当前节点为空，无法构成有效路径，返回 false；
// 2. 更新当前路径和 s += root.val（或从目标值中减去 root.val）；
// 3. 当且仅当到达叶子节点（左右孩子均为空）且路径和等于 targetSum（或剩余为 0）时返回 true；
// 4. 否则递归检查左子树或右子树是否存在满足条件的路径，任意一侧成立即可。
//
// 【图示推演】
// 以 root = [5, 4, 8, 11, null, 13, 4, 7, 2], targetSum = 22 为例：
//   5 (s=5) -> 4 (s=9) -> 11 (s=20) -> 7 (叶子, s=27 != 22, false)
//                                   -> 2 (叶子, s=22 == 22, true!)
// 左分支短路命中 true，直接逐层返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点最多被访问一次；空间复杂度：O(h)，h 为树高（递归栈空间，最坏 O(n)）。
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
    bool hasPathSum(TreeNode* root, int targetSum) {
        function<bool(TreeNode*, int)> dfs = [&](TreeNode* root, int s) -> int {
            // 空节点无法形成根到叶子的路径，返回 false
            if (!root) return false;
            // 累加从根到当前节点的路径和
            s += root->val;
            // 仅在叶子节点处校验路径和是否恰好等于 targetSum
            if (!root->left && !root->right && s == targetSum) return true;
            return dfs(root->left, s) || dfs(root->right, s);
        };
        return dfs(root, 0);
    }
};