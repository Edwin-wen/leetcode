// clang-format off
// ============================================================================
// 1609. 奇偶树 - 方法二：DFS
// 【算法思路】
// 先序遍历（根 -> 左 -> 右）访问同一深度的节点时，天然保持从左到右的顺序。
// 用哈希表 d 记录每一层 i 最近一次访问到的节点值 prev：递归到达节点时，按层号奇偶性校验当前节点值的奇偶性与严格单调性，校验通过后更新 d[i] = root.val 并继续递归左右子树。
// 【图示推演】
// 以 root = [1, 10, 4, 3, null, 7, 9] 为例（先序遍历）：
// dfs(1, 0): 偶层，1 > 0 且为奇 -> d[0] = 1
// dfs(10, 1): 奇层，10 < INF 且为偶 -> d[1] = 10
// dfs(3, 2): 偶层，3 > 0 且为奇 -> d[2] = 3；后续访问 4 更新 d[1]=4，访问 7, 9 依次校验并更新 d[2]
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被递归访问一次。
// 空间复杂度：O(n)，哈希表与递归调用栈空间均不超过 O(n)。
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
    unordered_map<int, int> d;

    bool isEvenOddTree(TreeNode* root) {
        return dfs(root, 0);
    }

    bool dfs(TreeNode* root, int i) {
        if (!root) {
            return true;
        }
        int even = i % 2 == 0;
        // 取出第 i 层上次访问的值，若首次到达该层则使用哨兵值
        int prev = d.count(i) ? d[i] : (even ? 0 : 1e7);
        // 校验偶数层的奇数与严格递增约束
        if (even && (root->val % 2 == 0 || prev >= root->val)) {
            return false;
        }
        // 校验奇数层的偶数与严格递减约束
        if (!even && (root->val % 2 == 1 || prev <= root->val)) {
            return false;
        }
        // 更新第 i 层最近访问的节点值
        d[i] = root->val;
        return dfs(root->left, i + 1) && dfs(root->right, i + 1);
    }
};