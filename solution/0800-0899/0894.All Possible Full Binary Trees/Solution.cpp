// clang-format off
// ============================================================================
// 894. 所有可能的真二叉树 - 方法一：记忆化搜索
//
// 【算法思路】
// 真二叉树中每个结点要么有 0 个子结点，要么有 2 个子结点（总结点数必为奇数，偶数时构造结果为空列表）。
// 定义 dfs(n) 返回含 n 个结点的所有真二叉树根结点列表：当 n == 1 时直接返回仅含单根结点的列表。
// 当 n > 1 时，根结点占 1 个结点，枚举左子树结点数 i（0 到 n - 2），右子树结点数为 j = n - 1 - i，分别递归构造左右子树列表并进行笛卡尔积组合，同时用数组记忆化缓存中间结果。
//
// 【图示推演】
// 以 n = 5 为例（仅奇数子问题非空）：
// dfs(1) -> [单结点]
// dfs(3) -> 左=1, 右=1 -> 1 种：
//     0
//    ╱ ╲
//   0   0
// dfs(5) -> 两种合法拆分：(左=1, 右=3) 与 (左=3, 右=1)，各 1 * 1 = 1 种，共 2 种真二叉树。
//
// 【复杂度分析】
// 时间复杂度 O(2^n / sqrt(n))，空间复杂度 O(2^n / sqrt(n))，等价于对应卡特兰数级别的方案总数。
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
    vector<TreeNode*> allPossibleFBT(int n) {
        vector<vector<TreeNode*>> f(n + 1);
        function<vector<TreeNode*>(int)> dfs = [&](int n) -> vector<TreeNode*> {
            // 命中记忆化缓存则直接返回已构造的树列表
            if (f[n].size()) {
                return f[n];
            }
            // 基准情形：1 个结点只能组成单结点真二叉树
            if (n == 1) {
                return vector<TreeNode*>{new TreeNode()};
            }
            vector<TreeNode*> ans;
            // 枚举左子树结点数 i，右子树分得剩余 j = n - 1 - i 个结点
            for (int i = 0; i < n - 1; ++i) {
                int j = n - 1 - i;
                // 对所有可能的左右子树做笛卡尔积，挂接到新根结点上
                for (auto left : dfs(i)) {
                    for (auto right : dfs(j)) {
                        ans.push_back(new TreeNode(0, left, right));
                    }
                }
            }
            // 将结果存入记忆化数组 f[n]
            return f[n] = ans;
        };
        return dfs(n);
    }
};