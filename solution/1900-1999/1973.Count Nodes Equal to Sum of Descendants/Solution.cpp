// clang-format off
// ============================================================================
// 1973. 值等于子节点值之和的节点数量 - 方法一：后序遍历（递归）
//
// 【题目描述】
// 给定一颗二叉树的根节点 root ，返回满足条件：节点的值等于该节点所有子节点的值之和 的节点的数量。
//
// 一个节点 x 的 子节点 是指从节点 x 出发，到所有叶子节点路径上的节点。没有子节点的节点的子节点和视为 0 。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: root = [10,3,4,2,1]
// 输出: 2
// 解释:
// 对于值为10的节点: 其子节点之和为： 3+4+2+1 = 10。
// 对于值为3的节点：其子节点之和为： 2+1 = 3。
//
// 示例 2:
//
// [图示见题面]
//
// 输入: root = [2,3,null,2,null]
// 输出: 0
// 解释:
// 没有节点满足其值等于子节点之和。
//
// 示例 3:
//
// [图示见题面]
//
// 输入: root = [0]
// 输出: 1
// 解释:
// 对于值为0的节点：因为它没有子节点，所以自己点之和为0。
//
// 提示：
//
// - 树中节点的数量范围： [1, 10^5]
//
// - 0 <= Node.val <= 10^5
//
// 【算法思路】
// 1. 设计递归函数 dfs(root) 返回以 root 为根的整棵子树节点值之和（空节点返回 0）。
// 2. 采用后序遍历，先递归求出左子树和 l 与右子树和 r；若 l + r == root.val，说明当前节点值等于其所有子孙节点之和，答案加 1。
// 3. 向上返回 root.val + l + r 供父节点汇总。
//
// 【图示推演】
// 示例：root = [10, 3, 4, 2, 1]
//         10
//        ╱  ╲
//       3    4
//      ╱ ╲
//     2   1
//   后序汇总：节点 2 返回 2，节点 1 返回 1 -> 节点 3：2+1==3 (ans=1) 返回 6
//   节点 4 返回 4 -> 节点 10：6+4==10 (ans=2) 返回 20 -> 答案 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点访问一次。
// 空间复杂度：O(h)，其中 h 为树高，最坏链状树时为 O(n)。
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
    int equalToDescendants(TreeNode* root) {
        int ans = 0;
        function<long long(TreeNode*)> dfs = [&](TreeNode* root) -> long long {
            if (!root) {
                return 0;
            }
            // 后序递归求左右子树节点和（使用 long long 防止溢出）
            auto l = dfs(root->left);
            auto r = dfs(root->right);
            // 判断当前节点值是否等于所有子孙节点之和
            ans += l + r == root->val;
            // 返回包含当前节点的整棵子树之和
            return root->val + l + r;
        };
        dfs(root);
        return ans;
    }
};
