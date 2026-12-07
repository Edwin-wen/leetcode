# ============================================================================
# 3225. 网格图操作后的最大分数 - 方法一：动态规划 + 前缀和
# 【算法思路】
# 设第 j 列从顶部染黑的格数为 k[j] ∈ [0, n]。第 j 列的白色格子若其左邻或右邻为黑格则计分，因此第 j 列总贡献为 max(0, s[j][max(k[j-1], k[j+1])] - s[j][k[j]])，其中 s[j][h] 为第 j 列前 h 行的前缀和。
# 设 f[h1][h2] 表示处理到第 j 列且 k[j]=h1、k[j-1]=h2 时的最大分数。枚举下一列高度 hp=k[j+1] 时，按 h2 <= hp 与 h2 > hp 分别用前缀最大值 pre 和后缀最大值 suf 优化，将每列转移从 O(n^3) 降至 O(n^2)。
# 【图示推演】
# 第 j 列高度 h1，左列高度 h2，右列高度 hp：
#   若 h2 <= hp：max(h2, hp) = hp -> 贡献固定为 max(0, s[j][hp]-s[j][h1])，取 pre[hp] = max_{h2<=hp} f[h1][h2]
#   若 h2 > hp：max(h2, hp) = h2 -> 贡献随 h2 变化，取 suf[hp+1] = max_{h2>hp} (f[h1][h2] + max(0, s[j][h2]-s[j][h1]))
# 转移：g[hp][h1] = max(pre[hp] + add, suf[hp+1])，最后补算第 n-1 列贡献。
# 【复杂度分析】
# 时间复杂度 O(n^3)，空间复杂度 O(n^2)，其中 n 为网格边长。
# ============================================================================

class Solution:
    def maximumScore(self, grid: list[list[int]]) -> int:
        n = len(grid)
        s = [[0] * (n + 1) for _ in range(n)]
        for j in range(n):
            for i, x in enumerate(grid):
                # 预处理各列前缀和 s[j][i+1]
                s[j][i + 1] = s[j][i] + x[j]
        f = [[-inf] * (n + 1) for _ in range(n + 1)]
        for h in range(n + 1):
            f[h][0] = 0
        for j in range(n - 1):
            g = [[-inf] * (n + 1) for _ in range(n + 1)]
            for h1 in range(n + 1):
                pre = [-inf] * (n + 2)
                pre[0] = f[h1][0]
                for h2 in range(1, n + 1):
                    # pre 维护 h2 <= hp 时的最大状态值
                    pre[h2] = max(pre[h2 - 1], f[h1][h2])
                suf = [-inf] * (n + 2)
                for h2 in range(n, -1, -1):
                    v = -inf
                    if f[h1][h2] != -inf:
                        v = f[h1][h2] + max(0, s[j][h2] - s[j][h1])
                    # suf 维护 h2 > hp 时计入第 j 列得分的后缀最大值
                    suf[h2] = max(suf[h2 + 1], v)
                for hp in range(n + 1):
                    add = max(0, s[j][hp] - s[j][h1])
                    v1 = -inf if pre[hp] == -inf else pre[hp] + add
                    # 取两种情况最大值更新下一列状态 g[hp][h1]
                    g[hp][h1] = max(v1, suf[hp + 1])
            f = g
        ans = 0
        for h1 in range(n + 1):
            for h2 in range(n + 1):
                if f[h1][h2] != -inf:
                    ans = max(ans, f[h1][h2] + max(0, s[-1][h2] - s[-1][h1]))
        return ans
