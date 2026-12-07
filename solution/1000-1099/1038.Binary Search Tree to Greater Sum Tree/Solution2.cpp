// clang-format off
// ============================================================================
// 1038. 从二叉搜索树到更大和树 - 方法二：Morris 遍历
//
// 【题目描述】
// 给定一个二叉搜索树 root (BST)，请将它的每个节点的值替换成树中大于或者等于该节点值的所有节点值之和。
//
// 提醒一下， 二叉搜索树 满足下列约束条件：
//
// - 节点的左子树仅包含键 小于 节点键的节点。
//
// - 节点的右子树仅包含键 大于 节点键的节点。
//
// - 左右子树也必须是二叉搜索树。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：[4,1,6,0,2,5,7,null,null,null,3,null,null,null,8]
// 输出：[30,36,21,36,35,26,15,null,null,null,33,null,null,null,8]
//
// 示例 2：
//
// 输入：root = [0,null,1]
// 输出：[1,null,1]
//
// 提示：
//
// - 树中的节点数在 [1, 100] 范围内。
//
// - 0 <= Node.val <= 100
//
// - 树中的所有值均 不重复 。
//
// 注意：该题目与 538: https://leetcode.cn/problems/convert-bst-to-greater-tree/ 相同
//
// 【算法思路】
// 利用 Morris 反序中序遍历（右-根-左）将额外空间降为 O(1)：借助右子树最左节点（中序后继）空闲的 left 指针临时指向当前节点 root 作为回溯线索。
// 若当前节点无右子树，直接累加更新并转向左子树；若有右子树，找到其最左节点 next：若 next.left 为空则建立线索指向当前节点并向右深入，否则说明右子树已遍历完，拆除线索、累加更新当前节点后转向左子树。
//
// 【图示推演】
// 当前节点 root 有右子树，寻找右子树最左节点 next：
// 1) 首次到达 root：next.left == null -> 令 next.left = root，走向 root.right
// 2) 右子树处理完沿线索回到 root：next.left == root -> 拆除线索，累加 s 并更新 root.val，走向 root.left
// 3) 若 root.right == null -> 直接累加 s 并更新 root.val，走向 root.left
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为节点数，每条边最多被遍历两次。
// - 空间复杂度：O(1)，仅使用常数个指针与累加变量。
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
    TreeNode* bstToGst(TreeNode* root) {
        int s = 0;
        TreeNode* node = root;
        while (root) {
            // 无右子树时直接结算当前节点并向左移动
            if (root->right == nullptr) {
                s += root->val;
                root->val = s;
                root = root->left;
            } else {
                TreeNode* next = root->right;
                // 寻找右子树的最左节点（中序后继）
                while (next->left && next->left != root) {
                    next = next->left;
                }
                if (next->left == nullptr) {
                    // 首次访问：建立回溯线索后进入右子树
                    next->left = root;
                    root = root->right;
                } else {
                    s += root->val;
                    root->val = s;
                    // 二次访问：结算当前节点、拆除线索后进入左子树
                    next->left = nullptr;
                    root = root->left;
                }
            }
        }
        return node;
    }
};