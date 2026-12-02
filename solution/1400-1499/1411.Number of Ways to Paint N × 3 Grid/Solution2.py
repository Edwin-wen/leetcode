# ============================================================================
# 1411. 给 N x 3 网格图涂色的方案数 - 方法二：状态压缩 + 动态规划
# 【算法思路】
# 将一行的 3 个格子编码为 0~26 的三进制数，先用 f1 筛选出行内相邻不同色的合法状态集合 valid，再用 f2 预处理每个合法状态可转移到的下一行相容状态表 d。
# 使用滚动数组 f 维护当前行各状态的方案数，每新增一行即按邻接表 d 累加转移并取模，最终对所有状态求和。
# 【图示推演】
# 三进制编码（0=红, 1=黄, 2=绿），共 3^3 = 27 种状态：
# f1 过滤掉相邻同色状态 -> 保留 12 个合法状态，初值 f[i] = 1
# f2 建图：若状态 i 与 j 在 3 列上均不同色，则连边 i -> j
# 迭代 n - 1 轮：g[j] = sum(f[i]) % mod -> 最终 sum(f) % mod
# 【复杂度分析】
# 时间复杂度：O(n * 12 * 5) = O(n)（通用列数 m 为 O((m + n) * 3^(2m))）；空间复杂度：O(3^m) = O(1)。
# ============================================================================

class Solution:
    def numOfWays(self, n: int) -> int:
        # f1：检查三进制状态 x 的行内相邻格是否异色
        def f1(x: int) -> bool:
            last = -1
            for _ in range(3):
                if x % 3 == last:
                    return False
                last = x % 3
                x //= 3
            return True

        # f2：检查上下两行状态 x、y 同列是否均异色
        def f2(x: int, y: int) -> bool:
            for _ in range(3):
                if x % 3 == y % 3:
                    return False
                x //= 3
                y //= 3
            return True

        mod = 10**9 + 7
        m = 27
        valid = {i for i in range(m) if f1(i)}
        d = defaultdict(list)
        for i in valid:
            for j in valid:
                if f2(i, j):
                    d[i].append(j)
        f = [int(i in valid) for i in range(m)]
        for _ in range(n - 1):
            g = [0] * m
            for i in valid:
                for j in d[i]:
                    # 滚动数组累加相容状态的方案数
                    g[j] = (g[j] + f[i]) % mod
            f = g
        return sum(f) % mod
