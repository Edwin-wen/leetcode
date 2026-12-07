// clang-format off
// ============================================================================
// 110. 平衡二叉树 - 方法一：自底向上后序递归
//
// 【题目描述】
// 给定一个二叉树，判断它是否是 平衡二叉树
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,9,20,null,null,15,7]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,2,2,3,3,null,null,4,4]
// 输出：false
//
// 示例 3：
//
// 输入：root = []
// 输出：true
//
// 提示：
//
// - 树中的节点数在范围 [0, 5000] 内
//
// - -10^4 <= Node.val <= 10^4
//
// 【算法思路】
// 若自顶向下对每个节点重复计算子树高度，总时间复杂度可达 O(n^2)。
// 改用自底向上的后序遍历 height(root)，在计算高度的同时校验平衡性：
// 1. 空节点高度返回 0；
// 2. 递归求得左子树高度 l 和右子树高度 r；
// 3. 若 l == -1、r == -1 或 |l - r| > 1，说明子树已失衡，向上传递失败标记 -1；
// 4. 否则该子树平衡，返回其真实高度 1 + max(l, r)。最终只需判断 height(root) >= 0。
//
// 【图示推演】
// 以 root = [1, 2, 2, 3, 3, null, null, 4, 4] 为例：
//         1           <- 左高度 -1，直接返回 -1 (不平衡)
//        ╱ ╲
//       2   2         <- 左 2：l=2, r=1 -> |2-1|<=1 返回 3？错！
//      ╱ ╲               实际上最左 3 的左子树 4 高度为 1、右空为 0 (平衡返回 2)
//     3   3           <- 左 2 的左 3 高度 2，右 3 高度 1 -> 左 2 返回 3
//    ╱ ╲                 而右 2 无子高度 1，到根 1 时 |3 - 1| = 2 > 1 -> 返回 -1！
//   4   4
//
// 【复杂度分析】
// 时间复杂度：O(n)，后序遍历每个节点仅访问一次；空间复杂度：O(n)，最坏链状树时递归栈深度为 O(n)。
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
    bool isBalanced(TreeNode* root) {
        function<int(TreeNode*)> height = [&](TreeNode* root) {
            // 空树高度为 0
            if (!root) {
                return 0;
            }
            // 后序遍历先求左右子树高度
            int l = height(root->left);
            int r = height(root->right);
            // 任一子树已失衡（-1）或高度差大于 1 时，向上传递失衡标记 -1
            if (l == -1 || r == -1 || abs(l - r) > 1) {
                return -1;
            }
            return 1 + max(l, r);
        };
        // 返回值非负代表整棵树满足高度平衡
        return height(root) >= 0;
    }
};