// clang-format off
// ============================================================================
// 653. 两数之和 IV - 输入二叉搜索树 - 方法三：哈希表 + 显式栈
//
// 【题目描述】
// 给定一个二叉搜索树 root 和一个目标结果 k，如果二叉搜索树中存在两个元素且它们的和等于给定的目标结果，则返回 true。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: root = [5,3,6,2,4,null,7], k = 9
// 输出: true
//
// 示例 2：
//
// [图示见题面]
//
// 输入: root = [5,3,6,2,4,null,7], k = 28
// 输出: false
//
// 提示:
//
// - 二叉树的节点个数的范围是 [1, 10^4].
//
// - -10^4 <= Node.val <= 10^4
//
// - 题目数据保证，输入的 root 是一棵 有效 的二叉搜索树
//
// - -10^5 <= k <= 10^5
//
// 【算法思路】
// 使用显式栈模拟深度优先遍历（前序），在保持先根后左再右遍历顺序的同时避免递归栈溢出。
// 弹出栈顶节点 node 时，先查询 k - node.val 是否在哈希集合 vis 中，命中则返回 true；否则把 node.val 加入 vis，并按「先右孩子、后左孩子」的顺序将非空子节点压栈（利用后进先出使左孩子先被弹出）。
//
// 【图示推演】
// 示例：root = [5, 3, 6, 2, 4, null, 7], k = 9
// 初始 stk = [5]
// 弹出 5: vis={5}, 压右 6、左 3 -> stk=[6, 3]
// 弹出 3: 9-3=6 未命中, vis={5,3}, 压右 4、左 2 -> stk=[6, 4, 2]
// 弹出 2: vis={5,3,2}; 弹出 4: 9-4=5 命中 vis -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅进栈、出栈与查表一次。
// - 空间复杂度：O(n)，显式栈和哈希集合占用 O(n) 空间。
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
    bool findTarget(TreeNode* root, int k) {
        unordered_set<int> vis;
        vector<TreeNode*> stk;
        if (root) {
            stk.push_back(root);
        }
        // 使用显式栈迭代模拟前序 DFS
        while (!stk.empty()) {
            TreeNode* node = stk.back();
            stk.pop_back();
            // 先查询补数 k - node->val 是否出现，未命中再加入集合
            if (vis.count(k - node->val)) {
                return true;
            }
            vis.insert(node->val);
            // 先压右子树、再压左子树，保证出栈时先访问左子树
            if (node->right) {
                stk.push_back(node->right);
            }
            if (node->left) {
                stk.push_back(node->left);
            }
        }
        return false;
    }
};
