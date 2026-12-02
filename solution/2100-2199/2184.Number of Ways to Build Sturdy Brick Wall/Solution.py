# ============================================================================
# 2184. 建造坚实的砖墙的方法数 - 方法一：DFS + 动态规划
# 【算法思路】
# 由于 width <= 10，单层砖块的合法排列总数较少。先通过 DFS 枚举所有总宽度恰好为 width 的砖块排列存入数组。
# 接着两两检查排列是否相容：用双指针比较两排砖块的前缀和（即内部砖缝位置），若除首尾外不存在相同砖缝，则在邻接表 g 中连边。最后使用动态规划，dp[i][j] 表示第 i 层使用第 j 种排列的方案数，从上一层所有相容状态转移累加并取模。
# 【图示推演】
# 以 height = 2, width = 3, bricks = [1, 2] 为例：
# DFS 得到单层合法排列：0:[1,1,1] (缝1,2), 1:[1,2] (缝1), 2:[2,1] (缝2)
# 相容关系 g：0 与谁都不相容(含缝1和2)；1 与 2 相容；2 与 1 相容
# 第 0 层：dp[0] = [1, 1, 1]
# 第 1 层：dp[1][0]=0, dp[1][1]=dp[0][2]=1, dp[1][2]=dp[0][1]=1
# 总方案数：0 + 1 + 1 = 2
# 【复杂度分析】
# 时间复杂度：O(height * n^2)，其中 n 为单层合法排列数（width <= 10 时 n <= 512）。
# 空间复杂度：O(n^2 + height * n)，用于存储相容图 g 和 DP 表。
# ============================================================================

class Solution:
    def buildWall(self, height: int, width: int, bricks: list[int]) -> int:
        def dfs(v):
            if v > width:
                return
            # 当前宽度恰好等于 width，记录一种合法单层排列
            if v == width:
                s.append(t[:])
                return
            for x in bricks:
                t.append(x)
                dfs(v + x)
                t.pop()

        def check(a, b):
            s1, s2 = a[0], b[0]
            i = j = 1
            # 双指针比较两排砖块前缀和，若出现相等内部砖缝则不相容
            while i < len(a) and j < len(b):
                if s1 == s2:
                    return False
                if s1 < s2:
                    s1 += a[i]
                    i += 1
                else:
                    s2 += b[j]
                    j += 1
            return True

        mod = 10**9 + 7
        s = []
        t = []
        dfs(0)
        g = defaultdict(list)
        n = len(s)
        # 两两检查排列相容性，构建无向邻接表 g
        for i in range(n):
            if check(s[i], s[i]):
                g[i].append(i)
            for j in range(i + 1, n):
                if check(s[i], s[j]):
                    g[i].append(j)
                    g[j].append(i)
        dp = [[0] * n for _ in range(height)]
        for j in range(n):
            # 初始化第 0 层每种排列的方案数为 1
            dp[0][j] = 1
        for i in range(1, height):
            for j in range(n):
                for k in g[j]:
                    # 动态规划累加所有相容上一层排列的方案数并取模
                    dp[i][j] += dp[i - 1][k]
                    dp[i][j] %= mod
        return sum(dp[-1]) % mod
