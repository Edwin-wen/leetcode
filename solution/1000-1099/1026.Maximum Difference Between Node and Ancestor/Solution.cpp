// clang-format off
// ============================================================================
// 1026. 节点与其祖先之间的最大差值 - 方法一：DFS
//
// 【题目描述】
// 给定二叉树的根节点 root，找出存在于 不同 节点 A 和 B 之间的最大值 V，其中 V = |A.val - B.val|，且 A 是 B 的祖先。
//
// （如果 A 的任何子节点之一为 B，或者 A 的任何子节点是 B 的祖先，那么我们认为 A 是 B 的祖先）
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [8,3,10,1,6,null,14,null,null,4,7,13]
// 输出：7
// 解释：
// 我们有大量的节点与其祖先的差值，其中一些如下：
// |8 - 3| = 5
// |3 - 7| = 4
// |8 - 1| = 7
// |10 - 13| = 3
// 在所有可能的差值中，最大值 7 由 |8 - 1| = 7 得出。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,null,2,null,0,3]
// 输出：3
//
// 提示：
//
// - 树中的节点数在 2 到 5000 之间。
//
// - 0
//
// 【算法思路】
// 对于任意节点，其与所有祖先节点的最大绝对差值，必然在它与祖先路径上的最小值 mi 或最大值 mx 之间取得。
// 自顶向下进行深度优先搜索，携带当前路径上的 mi 和 mx，每访问一个节点先更新全局最大差值 ans，再将当前节点值纳入 [mi, mx] 后递归左右子树。
//
// 【图示推演】
// 示例路径：8 -> 3 -> 1
// 访问 8: mi=8, mx=8, ans=0
// 访问 3: diff=max(|8-3|,|8-3|)=5 -> ans=5, 更新 mi=3, mx=8
// 访问 1: diff=max(|3-1|,|8-1|)=7 -> ans=7, 更新 mi=1, mx=8
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点恰好访问一次。
// - 空间复杂度：O(n)，最坏情况下树退化为链表，递归栈深度为 O(n)。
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
    int maxAncestorDiff(TreeNode* root) {
        int ans = 0;
        function<void(TreeNode*, int, int)> dfs = [&](TreeNode* root, int mi, int mx) {
            if (!root) {
                return;
            }
            // 用当前节点值与祖先最值的差更新全局最大差值
            ans = max({ans, abs(mi - root->val), abs(mx - root->val)});
            // 将当前节点值纳入路径最值区间，传递给子节点
            mi = min(mi, root->val);
            mx = max(mx, root->val);
            dfs(root->left, mi, mx);
            dfs(root->right, mi, mx);
        };
        // 从根节点出发，初始路径最值均为根节点值
        dfs(root, root->val, root->val);
        return ans;
    }
};