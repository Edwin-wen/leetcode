// clang-format off
// ============================================================================
// 700. 二叉搜索树中的搜索 - 方法一：递归
//
// 【题目描述】
// 给定二叉搜索树（BST）的根节点 root 和一个整数值 val。
//
// 你需要在 BST 中找到节点值等于 val 的节点。 返回以该节点为根的子树。 如果节点不存在，则返回 null 。
//
// 示例 1:
//
// [图示见题面]
//
// 输入：root = [4,2,7,1,3], val = 2
// 输出：[2,1,3]
//
// 示例 2:
//
// [图示见题面]
//
// 输入：root = [4,2,7,1,3], val = 5
// 输出：[]
//
// 提示：
//
// - 树中节点数在 [1, 5000] 范围内
//
// - 1 <= Node.val <= 10^7
//
// - root 是二叉搜索树
//
// - 1 <= val <= 10^7
//
// 【算法思路】
// 二叉搜索树（BST）满足左子树所有节点值均小于根节点值，右子树所有节点值均大于根节点值。
// 从根节点 root 出发：
// 1) 若当前节点为空，说明未找到目标值，返回 null；若当前节点值等于 val，则命中目标，直接返回 root；
// 2) 若 root.val > val，目标节点只可能出现在左子树中，递归搜索 root.left；
// 3) 否则目标节点只可能出现在右子树中，递归搜索 root.right。
//
// 【图示推演】
// 示例：root = [4, 2, 7, 1, 3], val = 2
//       4
//      ╱ ╲
//     2   7
//    ╱ ╲
//   1   3
// 1) 访问 4: 4 > 2 -> 递归进入左子树 2
// 2) 访问 2: 2 == 2 -> 命中，直接返回以 2 为根的子树 [2, 1, 3]
//
// 【复杂度分析】
// - 时间复杂度：O(h)，其中 h 为树高，平均 O(log n)，最坏链状退化为 O(n)。
// - 空间复杂度：O(h)，递归调用栈深度最坏为 O(n)。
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
    // 在以 root 为根的 BST 中递归查找目标值 val
    TreeNode* searchBST(TreeNode* root, int val) {
        // 空节点（未找到）或当前节点值恰好等于 val 时直接返回
        if (!root || root->val == val) {
            return root;
        }
        // 利用 BST 性质：当前值偏大则往左子树找，偏小则往右子树找
        return root->val > val ? searchBST(root->left, val) : searchBST(root->right, val);
    }
};