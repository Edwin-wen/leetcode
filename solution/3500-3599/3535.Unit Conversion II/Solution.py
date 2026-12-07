# ============================================================================
# 3535. 单位转换 II - 方法一：DFS + 模逆元
# 【算法思路】
# 转换关系构成一棵以 0 为根的有向树。先从根节点 0 出发 DFS 累乘边权，求出 res[i] 表示 1 个单位 0 等于多少个单位 i（对 MOD = 10^9 + 7 取模）。
# 对于任意查询 (unitA, unitB)，1 个 unitA 等于 res[unitB] / res[unitA] 个 unitB。
# 由于 MOD = 10^9 + 7 是质数，根据费马小定理，res[unitA] 的乘法逆元为 res[unitA]^(MOD - 2) % MOD，用快速幂计算即可。
# 【图示推演】
# 以 conversions = [[0, 1, 2], [0, 2, 6]], queries = [[1, 2], [1, 0]] 为例：
# 1. DFS 求基准转换值：res[0] = 1, res[1] = 2, res[2] = 6
# 2. 查询 [1, 2]：res[2] * inv(res[1]) = 6 * 2^(-1) ≡ 3 (mod 10^9+7)
# 3. 查询 [1, 0]：res[0] * inv(res[1]) = 1 * 2^(-1) ≡ 500000004 (mod 10^9+7)
# 【复杂度分析】
# 时间复杂度：O(n + q log MOD)，DFS 遍历 O(n)，每次查询快速幂求逆元 O(log MOD)。
# 空间复杂度：O(n)，用于存储邻接表、res 数组与递归栈。
# ============================================================================

class Solution:
    def queryConversions(
        self, conversions: list[list[int]], queries: list[list[int]]
    ) -> list[int]:
        def dfs(s: int, mul: int) -> None:
            res[s] = mul
            for t, w in g[s]:
                # DFS 沿有向边累乘边权并取模
                dfs(t, mul * w % mod)

        mod = 10**9 + 7
        n = len(conversions) + 1
        g = [[] for _ in range(n)]
        for s, t, w in conversions:
            # 构建有向树邻接表
            g[s].append((t, w))
        res = [0] * n
        dfs(0, 1)
        ans = []
        for x, y in queries:
            # 利用内置 pow 与费马小定理求 res[x] 的模逆元
            ans.append(res[y] * pow(res[x], mod - 2, mod) % mod)
        return ans
