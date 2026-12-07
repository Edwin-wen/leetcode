// clang-format off
// ============================================================================
// 100. 相同的树 - 方法一：DFS
//
// 【题目描述】
// 给你两棵二叉树的根节点 p 和 q ，编写一个函数来检验这两棵树是否相同。
//
// 如果两个树在结构上相同，并且节点具有相同的值，则认为它们是相同的。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：p = [1,2,3], q = [1,2,3]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：p = [1,2], q = [1,null,2]
// 输出：false
//
// 示例 3：
//
// [图示见题面]
//
// 输入：p = [1,2,1], q = [1,1,2]
// 输出：false
//
// 提示：
//
// - 两棵树上的节点数目都在范围 [0, 100] 内
//
// - -10^4
//
// 【算法思路】
// 两棵二叉树相同，当且仅当它们的根节点相同，且各自的左子树相同、右子树也相同。
// 递归基线：若 p 和 q 同为空（p == q）则返回 true；若仅一方为空或节点值不等（p.val != q.val）则返回 false；否则递归检验左右子树 isSameTree(p.left, q.left) && isSameTree(p.right, q.right)。
//
// 【图示推演】
// 示例：p = [1, 2, 1], q = [1, 1, 2]
//      1           1
//     ╱ ╲         ╱ ╲
//    2   1       1   2
// 1) 比较根：p(1) == q(1)，继续比较左子树
// 2) 比较左子：p.left(2) != q.left(1) -> 返回 false，短路终止
//
// 【复杂度分析】
// 时间复杂度：O(min(m, n))，至多访问两树中较小节点数；空间复杂度：O(min(m, n))，递归栈深度。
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
    bool isSameTree(TreeNode* p, TreeNode* q) {
        // 同为空指针（或同一节点）时结构与值必然相同
        if (p == q) return true;
        // 仅一方为空或当前节点值不同，直接判定不相同
        if (!p || !q || p->val != q->val) return false;
        // 递归校验左子树与右子树是否同时相同
        return isSameTree(p->left, q->left) && isSameTree(p->right, q->right);
    }
};