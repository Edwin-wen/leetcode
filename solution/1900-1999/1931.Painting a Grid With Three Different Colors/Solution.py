# ============================================================================
# 1931. 用三种不同颜色为网格涂色 - 方法一：状态压缩 + 动态规划
#
# 【算法思路】
# 网格行数 m <= 5，每一列的涂色方案可用 m 位三进制数（0..3^m - 1）表示。
# 先筛选出列内相邻行颜色均不同的合法状态集合 valid，再预处理合法相邻列状态转移表 d（两列对应行颜色均不同）。
# 设 f[i] 为当前列处于状态 i 的涂色方案数，初始首列所有合法状态为 1，按列滚动转移 n - 1 轮，最终求和取模。
#
# 【图示推演】
# 以 m = 1, n = 2 为例（3^1 = 3 种状态：0=红, 1=绿, 2=蓝）：
#   合法单列状态 valid = {0, 1, 2}，转移表 d[0]={1,2}, d[1]={0,2}, d[2]={0,1}
#   第 1 列：f = [1, 1, 1]
#   第 2 列：g[0]=f[1]+f[2]=2, g[1]=2, g[2]=2 → 总方案数 = 2 + 2 + 2 = 6。
#
# 【复杂度分析】
# 时间复杂度：O(n * S^2 + m * 3^m)，其中 S <= 3 * 2^(m-1) 为合法单列状态数（m=5 时 S=48）。
# 空间复杂度：O(S^2 + 3^m)，用于存储转移表 d 与滚动 DP 数组。
# ============================================================================

class Solution:
    def colorTheGrid(self, m: int, n: int) -> int:
        def f1(x: int) -> bool:
            last = -1
            for _ in range(m):
                # 检验三进制状态 x 内部相邻两行是否同色
                if x % 3 == last:
                    return False
                last = x % 3
                x //= 3
            return True

        def f2(x: int, y: int) -> bool:
            for _ in range(m):
                # 检验相邻两列状态 x, y 对应行是否同色
                if x % 3 == y % 3:
                    return False
                x, y = x // 3, y // 3
            return True

        mod = 10**9 + 7
        mx = 3**m
        valid = {i for i in range(mx) if f1(i)}
        d = defaultdict(list)
        for x in valid:
            for y in valid:
                if f2(x, y):
                    d[x].append(y)
        f = [int(i in valid) for i in range(mx)]
        for _ in range(n - 1):
            g = [0] * mx
            for i in valid:
                for j in d[i]:
                    # 按列滚动转移，累加兼容前驱状态的方案数并取模
                    g[i] = (g[i] + f[j]) % mod
            f = g
        return sum(f) % mod
