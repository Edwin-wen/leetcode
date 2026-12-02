// clang-format off
// ============================================================================
// 1466. 重新规划路线 - 方法二：BFS
// 【算法思路】
// 与 DFS 建图方式相同：原边 a -> b 建正向边 (b, 1) 与反向边 (a, 0)，边权表示从 0 向外扩展时该边是否需要翻转。
// 从节点 0 开始进行广度优先搜索，借助 vis 数组避免重复访问，每次扩展到未访问邻点时累加对应边权。
// 【图示推演】
// 初始队列 q = [0], vis = {0}, ans = 0
// 出队 0: 扩展 1(权1, ans=1), 4(权0, ans=1), q = [1, 4]
// 出队 1: 扩展 3(权1, ans=2); 出队 4: 扩展 5(权1, ans=3)
// 出队 3: 扩展 2(权0, ans=3); 队列空，返回 3
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为城市数量。
// ============================================================================
// clang-format on

class Solution {
public:
    int minReorder(int n, vector<vector<int>>& connections) {
        vector<pair<int, int>> g[n];
        for (auto& e : connections) {
            int a = e[0], b = e[1];
            // 建无向带权图：原方向权 1，反方向权 0
            g[a].emplace_back(b, 1);
            g[b].emplace_back(a, 0);
        }
        queue<int> q{{0}};
        vector<bool> vis(n);
        vis[0] = true;
        int ans = 0;
        while (q.size()) {
            int a = q.front();
            q.pop();
            for (auto& [b, c] : g[a]) {
                // 仅访问尚未入队的邻接城市
                if (!vis[b]) {
                    vis[b] = true;
                    q.push(b);
                    // 累加从 0 向外扩展经过该边所需的反转次数
                    ans += c;
                }
            }
        }
        return ans;
    }
};
