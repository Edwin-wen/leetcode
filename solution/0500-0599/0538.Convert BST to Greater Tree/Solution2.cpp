// clang-format off
// ============================================================================
// 538. 把二叉搜索树转换为累加树 - 方法二：Morris 反中序遍历
//
// 【题目描述】
// 给出二叉 搜索 树的根节点 root，该树的节点值各不相同，请你将其转换为累加树（Greater Sum Tree），将其转换为一个更大的树，使得原始二叉搜索树中的每个节点值都变为原本值加上原本二叉搜索树中所有比该节点值大的节点值的总和。
//
// 提醒一下，二叉搜索树满足下列约束条件：
//
// - 节点的左子树仅包含键 小于 节点键的节点。
//
// - 节点的右子树仅包含键 大于 节点键的节点。
//
// - 左右子树也必须是二叉搜索树。
//
// 注意：本题和 1038: https://leetcode.cn/problems/binary-search-tree-to-greater-sum-tree/ 相同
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
// 示例 3：
//
// 输入：root = [1,0,2]
// 输出：[3,3,2]
//
// 示例 4：
//
// 输入：root = [3,2,4,1]
// 输出：[7,9,4,10]
//
// 提示：
//
// - 树中的节点数介于 0 和 10^4^ 之间。
//
// - 每个节点的值介于 -10^4 和 10^4 之间。
//
// - 树中的所有值 互不相同 。
//
// - 给定的树为二叉搜索树。
//
// 【算法思路】
// 为了省去递归或显式栈的 O(n) 空间开销，利用 Morris 遍历思想：借用右子树最左节点的空左指针作为回溯线索。
// 每次位于节点 root 时：若右子树为空，直接累加 s += root->val 写回并向左子树移动；
// 若右子树非空，找到右子树的最左节点 next（即反中序前驱）：若 next->left 为空，则建立线索 next->left = root 并先向右深入；若 next->left == root，说明右子树已遍历归来，累加写回当前节点并拆除线索，随后转向左子树。
//
// 【图示推演】
// 示例：root = [1, 0, 2]
// root=1 右子树非空，next=2: next.left==null -> 穿线 2.left=1，root 移至 2
// root=2 右子树为空: s=2, 2.val=2 -> 沿线索移回 root=1
// root=1 再次找到 next=2 发现 2.left==1 -> s=3, 1.val=3, 拆线 2.left=null, 移至 0 -> s=3, 0.val=3
//
// 【复杂度分析】
// - 时间复杂度：O(n)，整棵树的每条边至多被遍历两次（寻找线索与拆除线索）。
// - 空间复杂度：O(1)，仅使用常数个指针与累加器变量，无栈开销。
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
    TreeNode* convertBST(TreeNode* root) {
        int s = 0;
        TreeNode* node = root;
        while (root) {
            // 右子树为空时，直接累加并更新当前节点，然后转向左子树
            if (root->right == nullptr) {
                s += root->val;
                root->val = s;
                root = root->left;
            } else {
                TreeNode* next = root->right;
                // 查找右子树的最左节点 next（反中序前驱）
                while (next->left && next->left != root) {
                    next = next->left;
                }
                // 若未穿线则将 next->left 指向 root 作为回溯线索，继续向右遍历
                if (next->left == nullptr) {
                    next->left = root;
                    root = root->right;
                } else {
                    // 若已穿线说明右子树已全部访问，累加写回并拆除线索后转向左子树
                    s += root->val;
                    root->val = s;
                    next->left = nullptr;
                    root = root->left;
                }
            }
        }
        return node;
    }
};