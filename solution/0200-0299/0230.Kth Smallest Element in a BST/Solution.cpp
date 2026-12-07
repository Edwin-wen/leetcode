// clang-format off
// ============================================================================
// 230. 二叉搜索树中第 K 小的元素 - 方法一：中序遍历
//
// 【题目描述】
// 给定一个二叉搜索树的根节点 root ，和一个整数 k ，请你设计一个算法查找其中第 k 小的元素（k 从 1 开始计数）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,1,4,null,2], k = 1
// 输出：1
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [5,3,6,2,4,null,null,1], k = 3
// 输出：3
//
// 提示：
//
// - 树中的节点数为 n 。
//
// - 1 <= k <= n <= 10^4
//
// - 0 <= Node.val <= 10^4
//
// 进阶：如果二叉搜索树经常被修改（插入/删除操作）并且你需要频繁地查找第 k 小的值，你将如何优化算法？
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历序列天然严格递增，因此中序遍历访问到的第 k 个节点即为整棵树第 k 小的元素。
// 使用显式栈模拟中序遍历：不断向左下压栈直至为空，每次弹栈访问节点时将 k 减 1，一旦 k == 0 立刻返回当前节点值，从而无需遍历完后续节点。
//
// 【图示推演】
// 以 BST root = [5, 3, 6, 2, 4, null, null, 1], k = 3 为例：
//   压左链入栈: [5, 3, 2, 1]
//   弹出 1 -> k=2 (右空)
//   弹出 2 -> k=1 (右空)
//   弹出 3 -> k=0 => 命中！直接返回 3（节点 4、5、6 无需访问）。
//
// 【复杂度分析】
// 时间复杂度：O(H + k)，其中 H 为树高（平衡时 O(log n)，最坏退化为 O(n)），先沿左链下探 H 步再弹出 k 个节点。
// 空间复杂度：O(H)，显式栈最多保存从根到叶路径上的 H 个节点。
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
    int kthSmallest(TreeNode* root, int k) {
        stack<TreeNode*> stk;
        while (root || !stk.empty()) {
            if (root) {
                // 中序遍历优先压入左链，保证最小值最先弹出
                stk.push(root);
                root = root->left;
            } else {
                root = stk.top();
                stk.pop();
                // 每弹出一个节点代表按升序访问一位，k 减至 0 即找到目标提前返回
                if (--k == 0) return root->val;
                // 当前节点非目标时，转向其右子树继续中序遍历
                root = root->right;
            }
        }
        return 0;
    }
};