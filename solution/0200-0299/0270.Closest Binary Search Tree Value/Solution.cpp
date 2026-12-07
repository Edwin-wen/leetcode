// clang-format off
// ============================================================================
// 270. 最接近的二叉搜索树值 - 方法一：BST 定向递归
//
// 【题目描述】
// 给你二叉搜索树的根节点 root 和一个目标值 target ，请在该二叉搜索树中找到最接近目标值 target 的数值。如果有多个答案，返回最小的那个。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [4,2,5,1,3], target = 3.714286
// 输出：4
//
// 示例 2：
//
// 输入：root = [1], target = 4.428571
// 输出：1
//
// 提示：
//
// - 树中节点的数目在范围 [1, 10^4] 内
//
// - 0 <= Node.val <= 10^9
//
// - -10^9 <= target <= 10^9
//
// 【算法思路】
// 利用二叉搜索树（BST）「左子树所有值 < 根节点值 < 右子树所有值」的性质，无需遍历整棵树。
// 在递归过程中维护当前最佳答案 ans 与最小差值 diff：每访问一个节点，计算 |node.val - target|，若距离更严格小，或者距离相等但节点值更小（题目要求并列时返回较小值），则更新 diff 与 ans。
// 随后比较 target 与 node.val：若 target < node.val 则只可能左子树存在更接近的值，递归向左；否则递归向右，直至空节点。
//
// 【图示推演】
// 以 root = [4, 2, 5, 1, 3], target = 3.714286 为例：
//       4
//      ╱ ╲
//     2   5
//    ╱ ╲
//   1   3
//   访问 4: |4 - 3.714| = 0.286 -> diff=0.286, ans=4; target < 4 往左
//   访问 2: |2 - 3.714| = 1.714 > 0.286 -> 不更新; target >= 2 往右
//   访问 3: |3 - 3.714| = 0.714 > 0.286 -> 不更新; 往右为空结束 => 返回 4
//
// 【复杂度分析】
// 时间复杂度：O(h)，h 为树高（平衡时 O(log n)，最坏退化为链 O(n)）。
// 空间复杂度：O(h)，递归调用栈深度。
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
    int closestValue(TreeNode* root, double target) {
        // 初始化答案与最小差值，从根节点开始单路径递归
        int ans = root->val;
        double diff = INT_MAX;
        function<void(TreeNode*)> dfs = [&](TreeNode* node) {
            if (!node) {
                return;
            }
            double nxt = abs(node->val - target);
            // 距离更近，或距离相等但节点值更小时更新最优解
            if (nxt < diff || (nxt == diff && node->val < ans)) {
                diff = nxt;
                ans = node->val;
            }
            // 利用 BST 有序性，只向更靠近 target 的一侧子树递归
            node = target < node->val ? node->left : node->right;
            dfs(node);
        };
        dfs(root);
        return ans;
    }
};