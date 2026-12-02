// clang-format off
// ============================================================================
// 1612. 检查两棵二叉表达式树是否等价 - 方法二：递归（系数向量）
// 【算法思路】
// 为了同时支持进阶中的减法运算符 '-'，不能只统计无符号出现次数，而应递归计算每棵子树对应的 26 维字母系数向量。
// 叶节点返回对应字母系数为 1 的向量；遇到 '+' 时将左右子树系数向量相加，遇到 '-' 时将右子树系数向量取反后再相加，最后比较两棵树的根向量是否相等。
// 【图示推演】
// 以 root1 = a - (b - c) 为例：
// 子树 (b - c) -> 向量 {b: 1, c: -1}
// 根节点 a - (b - c) -> {a: 1} - {b: 1, c: -1} = {a: 1, b: -1, c: 1}
// 若 root2 得到的系数向量同为 {a: 1, b: -1, c: 1}，则两棵树等价
// 【复杂度分析】
// 时间复杂度：O(n * Σ)，其中 Σ = 26，每个节点合并长度为 26 的向量。
// 空间复杂度：O(n * Σ)，递归栈及每层创建的 26 维系数向量。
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
        function<vector<int>(Node*)> dfs = [&](Node* root) -> vector<int> {
            vector<int> cnt(26);
            if (!root) {
                return cnt;
            }
            if (root->val == '+' || root->val == '-') {
                auto l = dfs(root->left);
                auto r = dfs(root->right);
                // 根据运算符 '+' 或 '-' 决定右子树系数符号 k
                int k = root->val == '+' ? 1 : -1;
                for (int i = 0; i < 26; ++i) {
                    // 合并左右子树的 26 维字母系数向量
                    cnt[i] += l[i] + r[i] * k;
                }
            } else {
                cnt[root->val - 'a']++;
            }
            return cnt;
        };
        // 两棵树根节点系数向量完全一致则等价
        return dfs(root1) == dfs(root2);
    }
};