// clang-format off
// ============================================================================
// 742. 二叉树最近的叶节点 - 方法一：DFS 建无向图 + BFS 最短路
//
// 【题目描述】
// 给定一个 每个结点的值互不相同 的二叉树，和一个目标整数值 k，返回 树中与目标值 k 最近的叶结点 。
//
// 与叶结点最近 表示在二叉树中到达该叶节点需要行进的边数与到达其它叶结点相比最少。而且，当一个结点没有孩子结点时称其为叶结点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1, 3, 2], k = 1
// 输出： 2
// 解释： 2 和 3 都是距离目标 1 最近的叶节点。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1], k = 1
// 输出：1
// 解释：最近的叶节点是根结点自身。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,null,null,null,5,null,6], k = 2
// 输出：3
// 解释：值为 3（而不是值为 6）的叶节点是距离结点 2 的最近结点。
//
// 提示：
//
// - 二叉树节点数在 [1, 1000] 范围内
//
// - 1 <= Node.val <= 1000
//
// - 每个节点值都 不同
//
// - 给定的二叉树中有某个结点使得 node.val == k
//
// 【算法思路】
// 距离节点 k 最近的叶节点可能在其子树中，也可能经过父节点走向其他分支。
// 因此先通过 DFS 遍历二叉树，把父子之间的边同时加入无向邻接表 g[node]（包含空指针占位，BFS 时判空跳过）。
// 接着找到值为 k 的节点作为起点入队进行 BFS，最先出队且左右孩子均为空（node.left == node.right）的节点即为最近叶节点。
//
// 【图示推演】
// root = [1, 2, 3, 4, null, null, null, 5, null, 6], k = 2
// 无向图边: 1<->2, 1<->3, 2<->4, 4<->5, 5<->6
// BFS 从 2 出发: 第 0 层 {2}; 第 1 层 {1, 4};
// 第 2 层从 1 到达叶子 3 (边数 2), 从 4 到达 5 -> 先弹出叶子 3 -> 返回 3
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数。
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
    int findClosestLeaf(TreeNode* root, int k) {
        unordered_map<TreeNode*, vector<TreeNode*>> g;
        function<void(TreeNode*, TreeNode*)> dfs = [&](TreeNode* root, TreeNode* fa) {
            if (root) {
                // DFS 建立二叉树父子节点之间的双向无向边
                g[root].push_back(fa);
                g[fa].push_back(root);
                dfs(root->left, root);
                dfs(root->right, root);
            }
        };
        dfs(root, nullptr);
        queue<TreeNode*> q;
        unordered_set<TreeNode*> vis;
        for (auto& [node, _] : g) {
            // 定位值为 k 的目标节点作为 BFS 起点
            if (node && node->val == k) {
                q.push(node);
                vis.insert(node);
            }
        }
        while (1) {
            auto node = q.front();
            q.pop();
            if (node) {
                // 左右指针同时为 nullptr 时仅当二者相等，说明遇到最近叶节点
                if (node->left == node->right) {
                    return node->val;
                }
                for (auto& nxt : g[node]) {
                    if (vis.count(nxt)) {
                        continue;
                    }
                    q.push(nxt);
                    vis.insert(nxt);
                }
            }
        }
    }
};