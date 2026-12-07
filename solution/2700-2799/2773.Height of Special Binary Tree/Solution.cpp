// clang-format off
// ============================================================================
// 2773. 特殊二叉树的高度 - 方法一：DFS
// 【题目描述】
// 给定一棵具有 n 个节点的 特殊 二叉树的根节点 root 。特殊二叉树的节点编号从 1 到 n 。假设这棵树有 k 个叶子，顺序如下：b_1 < b_2 < ... < b_k 。
//
// 这棵树的叶子节点有一个 特殊 属性 ！对于每个叶子节点 b_i ，满足以下条件：
//
// - 如果 i < k ，则 b_i 的右子节点为 b_i _+ 1 ；否则为 b_1 。
//
// - 如果 i > 1 ，则 b_i 的左子节点为 b_i _- 1 ；否则为 b_k 。
//
// 返回给定树的高度。
//
// 注意：二叉树的高度是指从根节点到任何其他节点的 最长路径 的长度。
//
// 示例 1;
//
// 输入：root = [1,2,3,null,null,4,5]
// 输出：2
// 解释：给定树如下图所示。每个叶子节点的左子节点是它左边的叶子节点（用蓝色边表示）。每个叶子节点的右子节点是它右边的叶子节点（用红色边表示）。我们可以看出，该图的高度为2。
//
// [图示见题面]
//
// 示例 2：
//
// 输入：root = [1,2]
// 输出：1
// 解释：给定树如下图所示。只有一个叶子节点，所以它没有左子节点或右子节点。我们可以看出，该图的高度为 1。
//
// [图示见题面]
//
// 示例 3：
//
// 输入：root = [1,2,3,null,null,4,null,5,6]
// 输出：3
// 解释：给定树如下图所示。每个叶子节点的左子节点是它左边的叶子节点（用蓝色边表示）。每个叶子节点的右子节点是它右边的叶子节点（用红色边表示）。我们可以看出，该图的高度为3。
//
// [图示见题面]
//
// 提示：
//
// - n 为树中节点的数量
//
// - 2 <= n <= 10^4
//
// - 1 <= node.val <= n
//
// - 输入保证每个 node.val 的值是唯一的。
//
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