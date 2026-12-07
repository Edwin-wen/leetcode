// clang-format off
// ============================================================================
// 1602. 找到二叉树中最近的右侧节点 - 方法二：DFS
//
// 【题目描述】
// 给定一棵二叉树的根节点 root 和树中的一个节点 u ，返回与 u 所在层中距离最近的右侧节点，当 u 是所在层中最右侧的节点，返回 null 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,null,4,5,6], u = 4
// 输出：5
// 解释：节点 4 所在层中，最近的右侧节点是节点 5。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [3,null,4,2], u = 2
// 输出：null
// 解释：2 的右侧没有节点。
//
// 示例 3：
//
// 输入：root = [1], u = 1
// 输出：null
//
// 示例 4：
//
// 输入：root = [3,4,2,null,null,null,1], u = 4
// 输出：2
//
// 提示:
//
// - 树中节点个数的范围是 [1, 10^5] 。
//
// - 1
//
// - 树中所有节点的值是唯一的。
//
// - u 是以 root 为根的二叉树的一个节点。
//
// 【算法思路】
// 利用先序遍历（根 -> 左 -> 右）的性质：对于二叉树中任意同一层的节点，先序遍历的访问顺序一定严格从左到右。
// 用变量 d 记录节点 u 所在的深度（初始为 0，根节点深度从 1 开始），用 ans 记录答案节点。
// 递归过程中，若当前节点为空或已找到 ans 则直接返回；若当前深度 i == d，说明这是在 u 之后首次访问到的同层节点，即为答案；若当前节点为 u，则记录 d = i 并返回（无需继续深入 u 的子树）。
//
// 【图示推演】
// 以 root = [1, 2, 3, null, 4, 5, 6], u = 4 为例（初始 d = 0, ans = null）：
//   dfs(1, 1) -> dfs(2, 2) -> dfs(4, 3): 命中 4 == u，记录 d = 3 并返回
//   回溯后访问右子树: dfs(3, 2) -> dfs(5, 3): 此时 i == d == 3，设置 ans = 5
//   后续递归因 ans 非空直接剪枝返回，最终返回节点 5。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点至多访问一次。
// 空间复杂度：O(n)，最坏情况下递归调用栈深度为树的高度 O(n)。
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
    TreeNode* findNearestRightNode(TreeNode* root, TreeNode* u) {
        TreeNode* ans;
        int d = 0;
        function<void(TreeNode*, int)> dfs = [&](TreeNode* root, int i) {
            // 空节点或已找到答案时提前终止递归
            if (!root || ans) {
                return;
            }
            // 首次在目标深度 d 遇到后续节点，即为最近右侧节点
            if (d == i) {
                ans = root;
                return;
            }
            // 首次遇到节点 u，记录其深度 d 并返回
            if (root == u) {
                d = i;
                return;
            }
            dfs(root->left, i + 1);
            dfs(root->right, i + 1);
        };
        dfs(root, 1);
        return ans;
    }
};