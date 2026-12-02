// clang-format off
// ============================================================================
// 787. K 站中转内最便宜的航班 - 方法二：DFS + 记忆化搜索
// 【算法思路】
// 定义 dfs(u, k) 表示从城市 u 出发、最多还能乘坐 k 趟航班（即最多走 k 条边）到达 dst 的最小花费。
// 边界条件：若 u == dst 返回 0；若剩余边数 k <= 0 返回无穷大。否则枚举 u 的所有出边 (u -> v, p)，取 dfs(v, k-1) + p 的最小值。
// 使用二维记忆化表缓存 (u, k) 的结果避免重复搜索，初始调用 dfs(src, k + 1)。
// 【图示推演】
// 以 src=0, dst=2, k=1（最多 2 条边）为例：
//   dfs(0, 2)
//    ├── 飞向 1(100) + dfs(1, 1) -> 飞向 2(100) + dfs(2, 0)=0 => 总计 200
//    └── 飞向 2(500) + dfs(2, 1)=0 => 总计 500
//   取最小值 200。
// 【复杂度分析】
// 时间复杂度：O(n * k * n)（邻接矩阵）或 O((n + m) * k)（邻接表），共有 O(n * k) 个状态。
// 空间复杂度：O(n^2)（邻接矩阵与记忆化表）或 O(n * k + m)（邻接表）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> memo;
    vector<vector<int>> g;
    int dst;
    int inf = 1e6;

    int findCheapestPrice(int n, vector<vector<int>>& flights, int src, int dst, int k) {
        n += 10;
        memo.resize(n, vector<int>(n, -1));
        g.resize(n, vector<int>(n));
        for (auto& e : flights) g[e[0]][e[1]] = e[2];
        this->dst = dst;
        // 最多 k 站中转等价于最多走 k+1 条边，从 src 开始搜索
        int ans = dfs(src, k + 1);
        return ans >= inf ? -1 : ans;
    }

    int dfs(int u, int k) {
        if (memo[u][k] != -1) return memo[u][k];
        // 已抵达目标城市 dst，后续花费为 0
        if (u == dst) return 0;
        if (k <= 0) return inf;
        int ans = inf;
        for (int v = 0; v < g[u].size(); ++v)
            if (g[u][v] > 0)
                ans = min(ans, dfs(v, k - 1) + g[u][v]);
        // 枚举出边并递归计算剩余 k-1 条边的最小花费
        memo[u][k] = ans;
        return memo[u][k];
    }
};