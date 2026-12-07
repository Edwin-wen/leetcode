// clang-format off
// ============================================================================
// 1612. 检查两棵二叉表达式树是否等价 - 方法一：递归计数
// 【题目描述】
// 二叉表达式树是一种表达算术表达式的二叉树。二叉表达式树中的每一个节点都有零个或两个子节点。 叶节点（有 0 个子节点的节点）表示操作数，非叶节点（有 2 个子节点的节点）表示运算符。在本题中，我们只考虑 '+' 运算符（即加法）。
//
// 给定两棵二叉表达式树的根节点 root1 和 root2 。如果两棵二叉表达式树等价，返回 true ，否则返回 false 。
//
// 当两棵二叉搜索树中的变量取任意值，分别求得的值都相等时，我们称这两棵二叉表达式树是等价的。
//
// 示例 1:
//
// 输入： root1 = [x], root2 = [x]
// 输出： true
//
// 示例 2:
//
// [图示见题面]
//
// 输入：root1 = [+,a,+,null,null,b,c], root2 = [+,+,a,b,c]
// 输出：true
// 解释：a + (b + c) == (b + c) + a
//
// 示例 3:
//
// [图示见题面]
//
// 输入： root1 = [+,a,+,null,null,b,c], root2 = [+,+,a,b,d]
// 输出： false
// 解释： a + (b + c) != (b + d) + a
//
// 提示：
//
// - 两棵树中的节点个数相等，且节点个数为范围 [1, 4999] 内的奇数。
//
// - Node.val 是 '+' 或小写英文字母。
//
// - 给定的树保证是有效的二叉表达式树。
//
// 进阶：当你的答案需同时支持 '-' 运算符（减法）时，你该如何修改你的答案
//
// 【算法思路】
// 表达式树仅包含加法运算符 '+' 与小写字母叶节点，由于加法满足交换律与结合律，两棵树等价当且仅当每个字母在两棵树中出现的次数完全相同。
// 使用长度为 26 的计数器 cnt，对 root1 执行 DFS 时遇到字母加 1，对 root2 执行 DFS 时遇到字母减 1；最终检查 cnt 中所有元素是否均为 0。
// 【图示推演】
// 以 root1 = a + (b + c), root2 = (b + c) + a 为例：
// 遍历 root1（+1）：cnt[a]=1, cnt[b]=1, cnt[c]=1
// 遍历 root2（-1）：cnt[b]=0, cnt[c]=0, cnt[a]=0
// 所有计数均归零 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，两棵树每个节点各遍历一次。
// 空间复杂度：O(n)，递归栈深度最坏为树的高度 O(n)，计数数组为 O(26) = O(1)。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * struct Node {
 *     char val;
 *     Node *left;
 *     Node *right;
 *     Node() : val(' '), left(nullptr), right(nullptr) {}
 *     Node(char x) : val(x), left(nullptr), right(nullptr) {}
 *     Node(char x, Node *left, Node *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution {
public:
    bool checkEquivalence(Node* root1, Node* root2) {
        int cnt[26]{};
        function<void(Node*, int)> dfs = [&](Node* root, int v) {
            if (!root) {
                return;
            }
            if (root->val != '+') {
                // 遇到字母叶节点，按正负权重 v 更新出现次数
                cnt[root->val - 'a'] += v;
            }
            dfs(root->left, v);
            dfs(root->right, v);
        };
        // 第一棵树字母计数加 1，第二棵树减 1
        dfs(root1, 1);
        dfs(root2, -1);
        for (int& x : cnt) {
            // 若存在非零计数说明两棵树字母频次不同
            if (x) {
                return false;
            }
        }
        return true;
    }
};