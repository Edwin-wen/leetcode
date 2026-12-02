# ============================================================================
# 787. K 站中转内最便宜的航班 - 方法二：DFS + 记忆化搜索
# 【算法思路】
# 定义 dfs(u, k) 表示从城市 u 出发、最多还能乘坐 k 趟航班（即最多走 k 条边）到达 dst 的最小花费。
# 边界条件：若 u == dst 返回 0；若剩余边数 k <= 0 返回无穷大。否则枚举 u 的所有出边 (u -> v, p)，取 dfs(v, k-1) + p 的最小值。
# 使用二维记忆化表缓存 (u, k) 的结果避免重复搜索，初始调用 dfs(src, k + 1)。
# 【图示推演】
# 以 src=0, dst=2, k=1（最多 2 条边）为例：
#   dfs(0, 2)
#    ├── 飞向 1(100) + dfs(1, 1) -> 飞向 2(100) + dfs(2, 0)=0 => 总计 200
#    └── 飞向 2(500) + dfs(2, 1)=0 => 总计 500
#   取最小值 200。
# 【复杂度分析】
# 时间复杂度：O(n * k * n)（邻接矩阵）或 O((n + m) * k)（邻接表），共有 O(n * k) 个状态。
# 空间复杂度：O(n^2)（邻接矩阵与记忆化表）或 O(n * k + m)（邻接表）。
# ============================================================================

class Solution:
    def findCheapestPrice(
        self, n: int, flights: list[list[int]], src: int, dst: int, k: int
    ) -> int:
        @cache
        def dfs(u, k):
            # 到达目标城市 dst，剩余花费为 0
            if u == dst:
                return 0
            # 剩余可用航班数耗尽仍未到达，返回无穷大表示不可达
            if k <= 0:
                return inf
            k -= 1
            ans = inf
            for v, p in g[u]:
                # 遍历邻接表出边，递归转移并取最小花费
                ans = min(ans, dfs(v, k) + p)
            return ans

        g = defaultdict(list)
        for u, v, p in flights:
            g[u].append((v, p))
        ans = dfs(src, k + 1)
        return -1 if ans >= inf else ans
