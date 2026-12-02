# ============================================================================
# 2338. 统计理想数组的数目 - 方法一：动态规划 + 组合计数（隔板法）
# 【算法思路】
# 理想数组中相邻两项满足整除关系；若去掉连续重复项，得到一条严格倍增的整除链，由于 maxValue <= 10^4 < 2^14，链长 j 至多为 14（取上限 15）。
# 定义 f[i][j] 表示以 i 结尾、包含 j 个不同元素的严格整除链数目：初值 f[i][1] = 1，枚举倍数 k >= 2 转移 f[k*i][j+1] += f[i][j]。
# 将一条含 j 个不同元素的链扩展为长度为 n 的理想数组，等价于在 n-1 个间隔中选 j-1 个切分点（隔板法），方案数为 C(n-1, j-1)；预处理组合数表 c 后累加 f[i][j] * c[n-1][j-1] 取模。
# 【图示推演】
# n = 2, maxValue = 5:
# 链长 j=1: f[1..5][1] = 1，各乘 C(1, 0)=1 -> 贡献 5 (如 [1,1]..[5,5])
# 链长 j=2: 1->2,3,4,5 (4条), 2->4 (1条)，共 5 条，各乘 C(1, 1)=1 -> 贡献 5
# 总计 = 5 + 5 = 10
# 【复杂度分析】
# 时间复杂度：O((n + M log M) * log M)，M = maxValue，调和级数枚举倍数为 O(M log M)。
# 空间复杂度：O((n + M) * log M)，组合数表 c 与 DP 表 f 各占 16 列。
# ============================================================================

class Solution:
    def idealArrays(self, n: int, maxValue: int) -> int:
        c = [[0] * 16 for _ in range(n)]
        mod = 10**9 + 7
        for i in range(n):
            for j in range(min(16, i + 1)):
                # 预处理组合数 C(i, j) 供后续隔板法使用
                c[i][j] = 1 if j == 0 else (c[i - 1][j] + c[i - 1][j - 1]) % mod
        f = [[0] * 16 for _ in range(maxValue + 1)]
        for i in range(1, maxValue + 1):
            f[i][1] = 1
        for j in range(1, 15):
            for i in range(1, maxValue + 1):
                k = 2
                while k * i <= maxValue:
                    # 枚举倍数 k >= 2 转移严格整除链计数
                    f[k * i][j + 1] = (f[k * i][j + 1] + f[i][j]) % mod
                    k += 1
        ans = 0
        for i in range(1, maxValue + 1):
            for j in range(1, 16):
                # 每条长 j 的链乘以隔板法方案数 C(n-1, j-1)
                ans = (ans + f[i][j] * c[-1][j - 1]) % mod
        return ans
