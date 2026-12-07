# ============================================================================
# 3535. 单位转换 II - 方法二：显式栈 + 模逆元
# 【算法思路】
# 转换关系构成以 0 为根的有向树，为避免链状树导致递归 DFS 栈溢出，改用显式栈迭代遍历求出每个单位相对于单位 0 的转换倍数 res[i]。
# 栈中存放 (单位 s, 累计因子 mul)，初始压入 (0, 1)；每次弹出后写入 res[s]，并将后继 (t, mul * w % MOD) 压栈。
# 处理查询 (unitA, unitB) 时，利用费马小定理快速幂计算 res[unitB] * res[unitA]^(MOD - 2) % MOD。
# 【图示推演】
# 以 conversions = [[0, 1, 2], [0, 2, 6]] 为例：
# 1. 初始栈 [(0, 1)] -> 弹出 (0, 1)，res[0]=1，压入 (1, 2), (2, 6)
# 2. 依次弹出得 res[2]=6, res[1]=2
# 3. 查询 [1, 2] 得 6 * inv(2) % MOD = 3；查询 [1, 0] 得 1 * inv(2) % MOD = 500000004
# 【复杂度分析】
# 时间复杂度：O(n + q log MOD)，显式栈遍历 O(n)，每次查询快速幂求逆元 O(log MOD)。
# 空间复杂度：O(n)，邻接表、res 数组与显式栈共占用 O(n) 空间。
# ============================================================================

class Solution:
    def queryConversions(
        self, conversions: list[list[int]], queries: list[list[int]]
    ) -> list[int]:
        mod = 10**9 + 7
        n = len(conversions) + 1
        g = [[] for _ in range(n)]
        for s, t, w in conversions:
            g[s].append((t, w))
        res = [0] * n
        # 使用显式栈迭代遍历，避免 Python 递归深度限制
        stk = [(0, 1)]
        while stk:
            s, mul = stk.pop()
            res[s] = mul
            for t, w in g[s]:
                # 将后继单位及累乘取模后的因子压入栈
                stk.append((t, mul * w % mod))
        ans = []
        for x, y in queries:
            # 利用 pow(res[x], mod - 2, mod) 求模逆元计算答案
            ans.append(res[y] * pow(res[x], mod - 2, mod) % mod)
        return ans
