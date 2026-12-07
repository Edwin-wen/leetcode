// clang-format off
// ============================================================================
// 2385. 感染二叉树需要的总时间 - 方法二：显式栈
// 【题目描述】
// 给你一棵二叉树的根节点 root ，二叉树中节点的值 互不相同 。另给你一个整数 start 。在第 0 分钟，感染 将会从值为 start 的节点开始爆发。
//
// 每分钟，如果节点满足以下全部条件，就会被感染：
//
// - 节点此前还没有感染。
//
// - 节点与一个已感染节点相邻。
//
// 返回感染整棵树需要的分钟数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,5,3,null,4,10,6,9,2], start = 3
// 输出：4
// 解释：节点按以下过程被感染：
// - 第 0 分钟：节点 3
// - 第 1 分钟：节点 1、10、6
// - 第 2 分钟：节点5
// - 第 3 分钟：节点 4
// - 第 4 分钟：节点 9 和 2
// 感染整棵树需要 4 分钟，所以返回 4 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1], start = 1
// 输出：0
// 解释：第 0 分钟，树中唯一一个节点处于感染状态，返回 0 。
//
// 提示：
//
// - 树中节点的数目在范围 [1, 10^5] 内
//
// - 1 <= Node.val <= 10^5
//
// - 每个节点的值 互不相同
//
// - 树中必定存在值为 start 的节点
//
// 【算法思路】
// 当二叉树退化为长度 10^5 的链时，递归 DFS 可能导致调用栈溢出，因此用显式栈迭代完成建图与求最大深度。
// 第一趟显式栈先序遍历二叉树并建立无向邻接表 g；第二趟显式栈从 start 出发模拟后序遍历（state=0 入栈子节点，state=1 汇总子节点最大深度 + 1）。
// 【图示推演】
// 显式栈后序状态流转 (node, fa, state)：
//   弹出 (u, fa, 0) -> 重新压入 (u, fa, 1)，再压入所有非 fa 邻接点 (v, u, 0)
//   当所有子节点 v 计算完 dist[v] 后，弹出 (u, fa, 1)
//   更新 dist[u] = max(1 + dist[v])，最终返回 dist[start]
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈出栈常数次，每条边遍历常数次。
// 空间复杂度：O(n)，用于存储邻接表、显式栈及距离映射 dist。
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
        vector<pair<TreeNode*, TreeNode*>> stk{{root, nullptr}};
        while (!stk.empty()) {
            auto [node, fa] = stk.back();
            stk.pop_back();
            if (!node) {
                continue;
            }
            if (fa) {
                // 显式栈先序遍历，将父子边双向写入邻接表
                g[node->val].push_back(fa->val);
                g[fa->val].push_back(node->val);
            }
            stk.emplace_back(node->right, node);
            stk.emplace_back(node->left, node);
        }
        unordered_map<int, int> dist;
        vector<tuple<int, int, int>> walk{{start, -1, 0}};
        while (!walk.empty()) {
            auto [node, fa, state] = walk.back();
            walk.pop_back();
            auto& nxts = g[node];
            if (state == 0) {
                // 首次访问压入退出标记 state=1，随后压入所有非父邻接点
                walk.emplace_back(node, fa, 1);
                for (int i = (int) nxts.size() - 1; i >= 0; --i) {
                    int nxt = nxts[i];
                    if (nxt != fa) {
                        walk.emplace_back(nxt, node, 0);
                    }
                }
            } else {
                int best = 0;
                for (int nxt : nxts) {
                    if (nxt != fa) {
                        // 退出节点时汇总所有子节点深度，更新当前节点最大深度
                        best = max(best, 1 + dist[nxt]);
                    }
                }
                dist[node] = best;
            }
        }
        return dist[start];
    }
};
