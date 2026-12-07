// clang-format off
// ============================================================================
// 1245. 树的直径 - 方法二：两次显式栈
//
// 【题目描述】
// 给你这棵「无向树」，请你测算并返回它的「直径」：这棵树上最长简单路径的 边数。
//
// 我们用一个由所有「边」组成的数组 edges 来表示一棵无向树，其中 edges[i] = [u, v] 表示节点 u 和 v 之间的双向边。
//
// 树上的节点都已经用 {0, 1, ..., edges.length} 中的数做了标记，每个节点上的标记都是独一无二的。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：edges = [[0,1],[0,2]]
// 输出：2
// 解释：
// 这棵树上最长的路径是 1 - 0 - 2，边数为 2。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：edges = [[0,1],[1,2],[2,3],[1,4],[4,5]]
// 输出：4
// 解释：
// 这棵树上最长的路径是 3 - 2 - 1 - 4 - 5，边数为 4。
//
// 提示：
//
// - 0 <= edges.length < 10^4
//
// - edges[i][0] != edges[i][1]
//
// - 0 <= edges[i][j] <= edges.length
//
// - edges 会形成一棵无向树
//
// 【算法思路】
// 与方法一采用相同的「两次遍历求树的直径」定理，但使用显式栈替代系统递归，避免树退化为长链时触发栈溢出。
// 每次搜索将三元组 (当前节点 i, 父节点 fa, 当前距离 t) 压入栈中；弹出节点时若 t > ans 则更新最远距离与最远节点，再将所有非父邻接点以距离 t + 1 入栈。
// 第一次从节点 0 找到直径一端 node，第二次从 node 出发得到的最大距离即为树的直径。
//
// 【图示推演】
// edges = [[0,1],[1,2],[2,3],[1,4],[4,5]]
// farthest(0): 显式栈遍历得最远点 node = 3 (dist = 3)
// farthest(3): 显式栈从 3 出发得最远点 5 (dist = 4) -> 返回直径 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为节点数，两次显式栈 DFS 各遍历每个节点一次。
// 空间复杂度：O(n)，用于存储邻接表与显式栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int treeDiameter(vector<vector<int>>& edges) {
        int n = edges.size() + 1;
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        auto farthest = [&](int start) -> pair<int, int> {
            int ans = 0, node = start;
            vector<array<int, 3>> stk{{start, -1, 0}};
            // 显式栈存储 (节点, 父节点, 距离)，避免长链递归爆栈
            while (!stk.empty()) {
                auto [i, fa, t] = stk.back();
                stk.pop_back();
                if (ans < t) {
                    // 弹出节点后若距离更远则更新最远节点与距离
                    ans = t;
                    node = i;
                }
                for (int j : g[i]) {
                    if (j != fa) {
                        stk.push_back({j, i, t + 1});
                    }
                }
            }
            return {node, ans};
        };
        int node = farthest(0).first;
        // 两次显式栈搜索：先找直径端点 node，再从 node 求直径
        return farthest(node).second;
    }
};
