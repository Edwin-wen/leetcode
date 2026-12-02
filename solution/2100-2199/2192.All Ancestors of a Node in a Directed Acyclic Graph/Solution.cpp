// clang-format off
// ============================================================================
// 2192. 有向无环图中一个节点的所有祖先 - 方法一：BFS
// 【算法思路】
// 根据 edges 构建有向图的邻接表 g。由于结果要求每个节点的祖先列表按升序排列，可以从 0 到 n - 1 依次枚举每个节点 s 作为祖先起点。
// 对每个起点 s 做一次图遍历（BFS），将 s 加入所有从 s 出发可达的后代节点 j 的祖先列表 ans[j] 中，并用 vis 数组避免重复访问。因为 s 是从小到大枚举的，ans[j] 天然保持升序且无重复。
// 【图示推演】
// 以边集 [[0,3],[1,3],[3,5]] 为例：
// 枚举 s=0: BFS 可达 3, 5 -> ans[3]=[0], ans[5]=[0]
// 枚举 s=1: BFS 可达 3, 5 -> ans[3]=[0,1], ans[5]=[0,1]
// 枚举 s=3: BFS 可达 5    -> ans[5]=[0,1,3]
// 所有祖先列表自然升序，无需额外排序去重
// 【复杂度分析】
// 时间复杂度：O(n * (n + m))，其中 n 为节点数，m 为边数，共执行 n 次 BFS。
// 空间复杂度：O(n + m)，用于邻接表、队列与访问标记数组（不计答案数组空间）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> getAncestors(int n, vector<vector<int>>& edges) {
        vector<int> g[n];
        for (auto& e : edges) {
            // 构建有向图邻接表 g
            g[e[0]].push_back(e[1]);
        }
        vector<vector<int>> ans(n);
        auto bfs = [&](int s) {
            queue<int> q;
            q.push(s);
            bool vis[n];
            memset(vis, 0, sizeof(vis));
            vis[s] = true;
            while (q.size()) {
                int i = q.front();
                q.pop();
                for (int j : g[i]) {
                    // 跳过已访问节点，避免重复将祖先 s 加入同一后代
                    if (!vis[j]) {
                        vis[j] = true;
                        // 将当前起点 s 记录为可达节点 j 的祖先
                        ans[j].push_back(s);
                        q.push(j);
                    }
                }
            }
        };
        // 按编号从小到大枚举祖先 s，保证 ans[j] 天然升序
        for (int i = 0; i < n; ++i) {
            bfs(i);
        }
        return ans;
    }
};