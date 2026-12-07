// clang-format off
// ============================================================================
// 2458. 移除子树后的二叉树高度 - 方法一：两次 DFS
//
// 【题目描述】
// 给你一棵 二叉树 的根节点 root ，树中有 n 个节点。每个节点都可以被分配一个从 1 到 n 且互不相同的值。另给你一个长度为 m 的数组 queries 。
//
// 你必须在树上执行 m 个 独立 的查询，其中第 i 个查询你需要执行以下操作：
//
// - 从树中 移除 以 queries[i] 的值作为根节点的子树。题目所用测试用例保证 queries[i] 不 等于根节点的值。
//
// 返回一个长度为 m 的数组 answer ，其中 answer[i] 是执行第 i 个查询后树的高度。
//
// 注意：
//
// - 查询之间是独立的，所以在每个查询执行后，树会回到其 初始 状态。
//
// - 树的高度是从根到树中某个节点的 最长简单路径中的边数 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,3,4,2,null,6,5,null,null,null,null,null,7], queries = [4]
// 输出：[2]
// 解释：上图展示了从树中移除以 4 为根节点的子树。
// 树的高度是 2（路径为 1 -> 3 -> 2）。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [5,8,9,2,1,3,7,4,6], queries = [3,2,4,8]
// 输出：[3,2,3,2]
// 解释：执行下述查询：
// - 移除以 3 为根节点的子树。树的高度变为 3（路径为 5 -> 8 -> 2 -> 4）。
// - 移除以 2 为根节点的子树。树的高度变为 2（路径为 5 -> 8 -> 1）。
// - 移除以 4 为根节点的子树。树的高度变为 3（路径为 5 -> 8 -> 2 -> 6）。
// - 移除以 8 为根节点的子树。树的高度变为 2（路径为 5 -> 9 -> 3）。
//
// 提示：
//
// - 树中节点的数目是 n
//
// - 2 <= n <= 10^5
//
// - 1 <= Node.val <= n
//
// - 树中的所有值 互不相同
//
// - m == queries.length
//
// - 1 <= m <= min(n, 10^4)
//
// - 1 <= queries[i] <= n
//
// - queries[i] != root.val
//
// 【算法思路】
// 第一次 DFS（后序遍历）计算并缓存每个节点作为根的子树高度 d[node]（节点数，空节点为 0）。
// 第二次 DFS（前序遍历）携带两个参数向下传递：当前节点深度 depth（根深度为 0）与「移除当前节点子树后整棵树的剩余高度」rest，并记录 res[node->val] = rest。
// 向左右子树递归时：移除左子树后，剩余树高为 max(rest, depth + d[node->right])；移除右子树后，剩余树高为 max(rest, depth + d[node->left])。查询时直接 O(1) 查表 res[q]。
//
// 【图示推演】
// 示例：树 1 -> (左3 -> 左2, 右4 -> 右5), 查询移除 4
// 第1次 DFS 求子树高 d: d[2]=1, d[3]=2, d[5]=1, d[4]=2, d[1]=3
// 第2次 DFS: 根1(depth=0, rest=0)
//   -> 进右子4: rest = max(0, 0 + d[3]) = 2 -> res[4] = 2
// 查询 4 直接返回 res[4] = 2
//
// 【复杂度分析】
// - 时间复杂度：O(n + m)，两次 DFS 遍历所有节点耗时 O(n)，回答 m 次查询耗时 O(m)。
// - 空间复杂度：O(n)，哈希表 d、结果数组 res 及递归栈均占用 O(n) 空间。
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
    vector<int> treeQueries(TreeNode* root, vector<int>& queries) {
        unordered_map<TreeNode*, int> d;
        function<int(TreeNode*)> f = [&](TreeNode* root) -> int {
            if (!root) return 0;
            int l = f(root->left), r = f(root->right);
            // 第一次 DFS：缓存每个节点为根的子树高度（按节点数计）
            d[root] = 1 + max(l, r);
            return d[root];
        };
        f(root);
        vector<int> res(d.size() + 1);
        function<void(TreeNode*, int, int)> dfs = [&](TreeNode* root, int depth, int rest) {
            if (!root) return;
            ++depth;
            // 记录移除当前节点子树后，剩余二叉树的最大高度
            res[root->val] = rest;
            // 向左右子树传递：移除某侧子树后的高度取当前 rest 与另一侧最大深度的较大值
            dfs(root->left, depth, max(rest, depth + d[root->right]));
            dfs(root->right, depth, max(rest, depth + d[root->left]));
        };
        dfs(root, -1, 0);
        vector<int> ans;
        for (int v : queries) ans.emplace_back(res[v]);
        return ans;
    }
};