// clang-format off
// ============================================================================
// 701. 二叉搜索树中的插入操作 - 方法一：递归
//
// 【题目描述】
// 给定二叉搜索树（BST）的根节点 root 和要插入树中的值 value ，将值插入二叉搜索树。 返回插入后二叉搜索树的根节点。 输入数据 保证 ，新值和原始二叉搜索树中的任意节点值都不同。
//
// 注意，可能存在多种有效的插入方式，只要树在插入后仍保持为二叉搜索树即可。 你可以返回 任意有效的结果 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [4,2,7,1,3], val = 5
// 输出：[4,2,7,1,3,5]
// 解释：另一个满足题目要求可以通过的树是：
// [图示见题面]
//
// 示例 2：
//
// 输入：root = [40,20,60,10,30,50,70], val = 25
// 输出：[40,20,60,10,30,50,70,null,null,25]
//
// 示例 3：
//
// 输入：root = [4,2,7,1,3,null,null,null,null,null,null], val = 5
// 输出：[4,2,7,1,3,5]
//
// 提示：
//
// - 树中的节点数将在 [0, 10^4]的范围内。
//
// - -10^8 <= Node.val <= 10^8
//
// - 所有值 Node.val 是 独一无二 的。
//
// - -10^8 <= val <= 10^8
//
// - 保证 val 在原始BST中不存在。
//
// 【算法思路】
// 新插入的值 val 保证与 BST 中原有任意节点值都不相同，因此必定可以沿着比较路径一路向下直到某个空指针位置并挂载为新的叶子节点，无需对已有结构做旋转。
// 递归过程 insertIntoBST(root, val)：
// 1) 若当前节点 root 为空，说明找到了合法的空插槽，新建值为 val 的节点并返回；
// 2) 若 root.val > val，将 val 递归插入左子树并把返回的新左子树根赋给 root.left；
// 3) 否则（root.val < val），递归插入右子树并更新 root.right；最后返回 root。
//
// 【图示推演】
// 示例：root = [4, 2, 7, 1, 3], val = 5
//       4
//      ╱ ╲
//     2   7
// 1) 4 < 5 -> 进入右子树 7
// 2) 7 > 5 -> 进入左子树 null
// 3) 遇 null -> 返回新节点 5 挂在 7 的左孩子处 -> 树变为 [4, 2, 7, 1, 3, 5]
//
// 【复杂度分析】
// - 时间复杂度：O(h)，其中 h 为树高，最坏树退化成链时为 O(n)。
// - 空间复杂度：O(h)，递归栈深度不超过树高，最坏为 O(n)。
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
    TreeNode* insertIntoBST(TreeNode* root, int val) {
        // 抵达空位置，新建值为 val 的节点作为叶子挂回上层
        if (!root) {
            return new TreeNode(val);
        }
        // val 较小则插入左子树并更新左指针
        if (root->val > val) {
            root->left = insertIntoBST(root->left, val);
        // val 较大则插入右子树并更新右指针
        } else {
            root->right = insertIntoBST(root->right, val);
        }
        return root;
    }
};