// clang-format off
// ============================================================================
// 2385. 感染二叉树需要的总时间 - 方法一：两次 DFS
// 【算法思路】
// 感染沿树的无向边每分钟向外扩散一层，因此感染整棵树的总时间等价于以 start 为根时树的最大深度（最远节点距离）。
// 第一次 DFS 遍历二叉树，将每条父子边双向写入无向邻接表 g；第二次从 start 出发做 DFS，传递父节点 fa 防止走回头路，递归求最大深度。
// 【图示推演】
// 以 root = [1,5,3,null,4,10,6,9,2], start = 3 为例：
//   建无向图后以 3 为起点扩散：
//   t=0: 3
//   t=1: 3 -> {1, 10, 6}
//   t=2: 1 -> {5}
//   t=3: 5 -> {4}
//   t=4: 4 -> {9, 2}  => 最远距离为 4
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，建图与求最远距离各遍历一次。
// 空间复杂度：O(n)，用于存储无向邻接表与递归调用栈。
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
    int amountOfTime(TreeNode* root, int start) {
        unordered_map<int, vector<int>> g;
        function<void(TreeNode*, TreeNode*)> dfs = [&](TreeNode* node, TreeNode* fa) {
            if (!node) {
                return;
            }
            if (fa) {
                // 将父子关系双向加入无向邻接表
                g[node->val].push_back(fa->val);
                g[fa->val].push_back(node->val);
            }
            dfs(node->left, node);
            dfs(node->right, node);
        };
        // 以 start 为起点 DFS，利用 fa 避免重复访问
        function<int(int, int)> dfs2 = [&](int node, int fa) -> int {
            int ans = 0;
            for (int nxt : g[node]) {
                if (nxt != fa) {
                    // 累加 1 条边权并取各分支最大深度
                    ans = max(ans, 1 + dfs2(nxt, node));
                }
            }
            return ans;
        };
        dfs(root, nullptr);
        return dfs2(start, -1);
    }
};