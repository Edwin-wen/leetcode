// clang-format off
// ============================================================================
// 2603. 收集树中金币 - 方法一：拓扑排序
//
// 【算法思路】
// 1. 构建无向树的邻接表 g；第一阶段做拓扑剥叶，反复删除所有不含金币（coins[i] == 0）的叶子节点，直到剩余树的每个叶子都包含金币。
// 2. 因为可以在距离金币 2 步以内直接收集，所以第二阶段再连续剥去两层当前叶子节点（共 2 轮），剩余的连通骨架即为必须到达的节点集合。
// 3. 要从任意节点出发走遍骨架并回到起点，骨架中的每条边恰好经过 2 次，统计两端仍在骨架中的边数乘以 2 即为答案。
//
// 【图示推演】
// 示例1: coins = [1, 0, 0, 0, 0, 1], 链 0-1-2-3-4-5
// 阶段1: 叶子 0 和 5 均有金币，无需删除无金币叶子
// 阶段2 第1轮: 删叶子 0, 5 -> 剩 1-2-3-4
// 阶段2 第2轮: 删叶子 1, 4 -> 剩 2-3 (1 条边) -> 往返最少经过 1 * 2 = 2 条边
//
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    int collectTheCoins(vector<int>& coins, vector<vector<int>>& edges) {
        int n = coins.size();
        unordered_set<int> g[n];
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].insert(b);
            g[b].insert(a);
        }
        queue<int> q;
        for (int i = 0; i < n; ++i) {
            // 将所有无金币的叶子节点入队，准备第一阶段剥叶
            if (coins[i] == 0 && g[i].size() == 1) {
                q.push(i);
            }
        }
        while (!q.empty()) {
            int i = q.front();
            q.pop();
            for (int j : g[i]) {
                g[j].erase(i);
                if (coins[j] == 0 && g[j].size() == 1) {
                    q.push(j);
                }
            }
            g[i].clear();
        }
        // 连续剥去两层叶子节点（对应距离 2 以内可收集金币）
        for (int k = 0; k < 2; ++k) {
            vector<int> q;
            for (int i = 0; i < n; ++i) {
                if (g[i].size() == 1) {
                    q.push_back(i);
                }
            }
            for (int i : q) {
                for (int j : g[i]) {
                    g[j].erase(i);
                }
                g[i].clear();
            }
        }
        int ans = 0;
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            // 统计剩余骨架中的边数，每条边需往返经过 2 次
            if (g[a].size() && g[b].size()) {
                ans += 2;
            }
        }
        return ans;
    }
};