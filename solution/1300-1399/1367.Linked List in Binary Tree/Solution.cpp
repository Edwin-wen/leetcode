// clang-format off
// ============================================================================
// 1367. 二叉树中的链表 - 方法一：递归
// 【算法思路】
// 设计辅助函数 dfs(head, root) 判断从树节点 root 出发是否存在一条向下路径与链表 head 逐节点匹配。
// 主函数 isSubPath 遍历二叉树的每个节点作为起点：若 dfs(head, root) 成立则返回 true，否则继续在左子树或右子树中寻找起点。
// 【图示推演】
// head = 4 -> 2 -> 8
// 树路径: 1 -> 4 -> 2 -> 8
// isSubPath(4, 1): dfs(4,1) 失败 -> 递归左子树 isSubPath(4, 4) -> dfs(4,4)->dfs(2,2)->dfs(8,8)->dfs(null) 返回 true
// 【复杂度分析】
// 时间复杂度：O(n * min(2^L, n))，空间复杂度：O(h)，其中 n 为树节点数，L 为链表长度，h 为树高。
// ============================================================================
// clang-format on

/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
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
    bool isSubPath(ListNode* head, TreeNode* root) {
        if (!root) {
            return false;
        }
        // 尝试以当前节点为起点匹配，或在左右子树中继续寻找起点
        return dfs(head, root) || isSubPath(head, root->left) || isSubPath(head, root->right);
    }

    bool dfs(ListNode* head, TreeNode* root) {
        // 链表已全部匹配完毕，返回 true
        if (!head) {
            return true;
        }
        if (!root || head->val != root->val) {
            return false;
        }
        // 当前值相等，继续向左右子节点匹配链表下一节点
        return dfs(head->next, root->left) || dfs(head->next, root->right);
    }
};