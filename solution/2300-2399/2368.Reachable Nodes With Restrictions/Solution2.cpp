// clang-format off
// ============================================================================
// 2368. 受限条件下可到达节点的数目 - 方法二：BFS
//
// 【算法思路】
// 建图后同样将所有受限节点预先标记为已访问，避免跨入受限分支。
// 使用队列从节点 0 开始广度优先搜索：每出队一个节点答案加一，并将其所有未访问邻居标记已访问后入队，队列为空时返回总数。
//
// 【图示推演】
// 示例：n = 7, restricted = [4, 5]
//   初始 vis={0, 4, 5}, q=[0], ans=0
//   弹出 0(ans=1) -> 邻居 1 入队；弹出 1(ans=2) -> 邻居 2, 3 入队
//   依次弹出 2(ans=3), 3(ans=4) -> 队列空，返回 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点至多入队出队一次。
// 空间复杂度：O(n)，用于邻接表、访问数组和队列。
// ============================================================================
// clang-format on

class Solution {
public:
    int reachableNodes(int n, vector<vector<int>>& edges, vector<int>& restricted) {
        vector<int> g[n];
        vector<int> vis(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].emplace_back(b);
            g[b].emplace_back(a);
        }
        for (int i : restricted) {
            // 将受限节点预先标记为已访问
            vis[i] = true;
        }
        queue<int> q{{0}};
        int ans = 0;
        // BFS 逐层扩展，每出队一个节点累加可达计数
        for (vis[0] = true; !q.empty(); ++ans) {
            int i = q.front();
            q.pop();
            for (int j : g[i]) {
                // 将未访问且非受限的邻居标记并入队
                if (!vis[j]) {
                    vis[j] = true;
                    q.push(j);
                }
            }
        }
        return ans;
    }
};