// clang-format off
// ============================================================================
// 1448. 统计二叉树中好节点的数目 - 方法一：深度优先搜索（DFS）
// 【题目描述】
// 给你一棵根为 root 的二叉树，请你返回二叉树中好节点的数目。
//
// 「好节点」X 定义为：从根到该节点 X 所经过的节点中，没有任何节点的值大于 X 的值。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,1,4,3,null,1,5]
// 输出：4
// 解释：图中蓝色节点为好节点。
// 根节点 (3) 永远是个好节点。
// 节点 4 -> (3,4) 是路径中的最大值。
// 节点 5 -> (3,4,5) 是路径中的最大值。
// 节点 3 -> (3,1,3) 是路径中的最大值。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [3,3,null,4,2]
// 输出：3
// 解释：节点 2 -> (3, 3, 2) 不是好节点，因为 "3" 比它大。
//
// 示例 3：
//
// 输入：root = [1]
// 输出：1
// 解释：根节点是好节点。
//
// 提示：
//
// - 二叉树中节点数目范围是 [1, 10^5] 。
//
// - 每个节点权值的范围是 [-10^4, 10^4] 。
//
// 【算法思路】
// 从根向下递归遍历，参数 mx 记录从根到当前节点父节点路径上的最大值（初始传入小于 -10^4 的极小值）。
// 若当前节点值不小于 mx，则该节点为好节点，答案加 1 并更新 mx = root.val，随后继续递归左右子树。
// 【图示推演】
// root = [3, 1, 4, 3, null, 1, 5]
// dfs(3, -inf): 3 >= -inf -> 好节点(ans=1), mx=3
//   左枝: dfs(1, 3) 1<3 -> dfs(3, 3) 3>=3 好节点(ans=2)
//   右枝: dfs(4, 3) 4>=3 好节点(ans=3), mx=4 -> dfs(1, 4) 1<4, dfs(5, 4) 5>=4 好节点(ans=4)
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
    int goodNodes(TreeNode* root) {
        int ans = 0;
        function<void(TreeNode*, int)> dfs = [&](TreeNode* root, int mx) {
            if (!root) {
                return;
            }
            // 当前节点值不小于路径最大值 mx，计为好节点并更新 mx
            if (mx <= root->val) {
                ++ans;
                mx = root->val;
            }
            // 携带更新后的路径最大值递归左右子树
            dfs(root->left, mx);
            dfs(root->right, mx);
        };
        // 传入小于节点值下界 -10^4 的初始最大值，保证根节点被计入
        dfs(root, -1e6);
        return ans;
    }
};
