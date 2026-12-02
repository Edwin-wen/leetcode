// clang-format off
// ============================================================================
// 450. 删除二叉搜索树中的节点 - 方法一：递归删除
//
// 【算法思路】
// 利用二叉搜索树性质定位目标节点：若 root.val > key 则递归进入左子树删除；若 root.val < key 则递归进入右子树删除。
// 当 root.val == key 时分情况处理：若缺失左子树或右子树，直接返回非空一侧顶替原节点（双空返回 null）。
// 若左右子树均存在，可找到右子树中最左节点（即中序后继），将原左子树整体挂到该最左节点的左指针下，再用右子树根节点顶替被删除节点（或用后继值覆盖当前节点后在右子树中递归删除该后继）。
//
// 【图示推演】
// 以 root = [5,3,6,2,4,null,7], key = 3 为例：
//     5              5
//    ╱ ╲    删3     ╱ ╲
//   3   6  =====>  4   6
//  ╱ ╲   ╲        ╱     ╲
// 2   4   7      2       7
// 定位到 3 时左右均非空，右子树 4 的最左节点为 4，将 3 的左子树 2 挂到 4 的左侧，返回 4 顶替 3。
//
// 【复杂度分析】
// 时间复杂度：O(H)，其中 H 为二叉搜索树的高度，每次沿着树高向下查找并调整指针。
// 空间复杂度：O(H)，递归调用栈深度不超过树的高度 H。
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
    TreeNode* deleteNode(TreeNode* root, int key) {
        if (!root) return root;
        // 目标值小于当前节点，递归在左子树中删除并更新左指针
        if (root->val > key) {
            root->left = deleteNode(root->left, key);
            return root;
        }
        if (root->val < key) {
            root->right = deleteNode(root->right, key);
            return root;
        }
        // 若只有一侧子树（或全空），直接用另一侧子树替代当前节点
        if (!root->left) return root->right;
        if (!root->right) return root->left;
        TreeNode* node = root->right;
        // 寻找右子树的最左节点（中序后继），将原左子树嫁接到其左侧
        while (node->left) node = node->left;
        node->left = root->left;
        root = root->right;
        return root;
    }
};