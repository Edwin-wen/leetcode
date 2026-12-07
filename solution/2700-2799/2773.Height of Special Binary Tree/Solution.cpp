// clang-format off
// ============================================================================
// 2773. 特殊二叉树的高度 - 方法一：DFS
// 【算法思路】
// 1. 在特殊二叉树中，所有叶子节点连成双向循环链表：叶子 b 的左指针指向前驱叶子且前驱叶子的右指针指回 b（即 b.left.right == b），右指针同理。
// 2. 对普通父子边而言，左孩子的右指针不可能指向父节点，右孩子的左指针也不可能指向父节点。
// 3. 因此 DFS 遍历时只需在进入左/右孩子前校验 root.left.right != root 与 root.right.left != root，即可安全识别并停在叶子节点，同时更新最大深度 ans。
// 【图示推演】
// 例: root = [1, 2, 3, null, null, 4, 5]
//      1 (d=0)
//     ╱ ╲
//    2   3 (d=1)
//       ╱ ╲
//      4   5 (d=2, 叶子 2<->4<->5<->2 互相指向，DFS 识别后停止)
// 最大深度 ans = 2
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(n)，其中 n 为二叉树节点数。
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
    int heightOfTree(TreeNode* root) {
        int ans = 0;
        function<void(TreeNode*, int)> dfs = [&](TreeNode* root, int d) {
            // 用当前节点深度更新树高，并递增 d 作为子节点深度
            ans = max(ans, d++);
            // 若左孩子的右指针指回自己，说明当前节点是叶子，跳过循环边
            if (root->left && root->left->right != root) {
                dfs(root->left, d);
            }
            // 若右孩子的左指针指回自己，说明当前节点是叶子，跳过循环边
            if (root->right && root->right->left != root) {
                dfs(root->right, d);
            }
        };
        dfs(root, 0);
        return ans;
    }
};