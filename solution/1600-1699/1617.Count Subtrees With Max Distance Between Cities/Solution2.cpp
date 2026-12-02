// clang-format off
// ============================================================================
// 1617. 统计子树中城市之间最大距离 - 方法二：二进制枚举 + BFS 求直径
// 【算法思路】
// 与方法一相同，利用二进制掩码 mask 枚举所有至少包含 2 个节点的城市子集。
// 将求连通性与树直径的两次搜索改为队列实现的按层 BFS：首次 BFS 清除访问过的节点位并记录最后出队的最远节点 nxt；若 msk 归零说明子集连通，再从 nxt 做第二次 BFS，扩展层数即为子树直径 mx，将 ans[mx - 1] 加 1。
// 【图示推演】
// 以 mask = 1111(2)（节点 {0, 1, 2, 3}，中心为 1）为例：
// 第 1 次 BFS 从 cur=3 出发：层 0={3} -> 层 1={1} -> 层 2={0, 2}，msk=0（连通），nxt=2
// 第 2 次 BFS 从 nxt=2 出发：层 0={2} -> 层 1={1} -> 层 2={0, 3}，层数 mx = 2
// 更新 ans[2 - 1] += 1
// 【复杂度分析】
// 时间复杂度：O(2^n * n)，枚举 2^n 个子集，每个子集最多执行两次 O(n) 的 BFS。
// 空间复杂度：O(n)，存储邻接表与 BFS 队列。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> countSubgraphsForEachDiameter(int n, vector<vector<int>>& edges) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int u = e[0] - 1, v = e[1] - 1;
            g[u].emplace_back(v);
            g[v].emplace_back(u);
        }
        vector<int> ans(n - 1);
        int nxt = 0, msk = 0;
        auto bfs = [&](int u) -> int {
            int d = -1;
            msk ^= 1 << u;
            queue<int> q{{u}};
            while (!q.empty()) {
                ++d;
                for (int k = q.size(); k; --k) {
                    u = q.front();
                    nxt = u;
                    q.pop();
                    for (int& v : g[u]) {
                        if (msk >> v & 1) {
                            // 入队前清除邻接点 v 的掩码位
                            msk ^= 1 << v;
                            q.push(v);
                        }
                    }
                }
            }
            return d;
        };
        for (int mask = 1; mask < 1 << n; ++mask) {
            // 跳过仅含单个节点的子集
            if ((mask & (mask - 1)) == 0) {
                continue;
            }
            msk = mask;
            int cur = 31 - __builtin_clz(msk);
            bfs(cur);
            // 子集连通时从最远点 nxt 二次 BFS 求直径
            if (msk == 0) {
                msk = mask;
                int mx = bfs(nxt);
                ++ans[mx - 1];
            }
        }
        return ans;
    }
};