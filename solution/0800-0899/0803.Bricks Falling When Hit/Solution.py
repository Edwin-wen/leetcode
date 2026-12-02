# ============================================================================
# 803. 打砖块 - 方法一：逆序补砖 + 并查集
# 【算法思路】
# 正序敲砖会不断拆分连通块，而并查集擅长合并而非拆分；因此将整个过程逆转：先在副本网格 g 上敲掉所有 hits 位置的砖块，建立初始并查集，并设立虚拟屋顶节点 m * n 与顶行所有剩余砖块相连。
# 接着按逆序遍历 hits：若原网格 grid[i][j] 本身就是 0，说明敲了空气，掉落数为 0；否则将 g[i][j] 恢复为 1，记录补砖前与屋顶相连的砖块数 prev。
# 将该砖块与四周相邻砖块（若在顶行则与屋顶）合并，记合并后屋顶连通块大小为 curr，则此次敲击实际掉落的砖块数为 max(0, curr - prev - 1)（减 1 是扣除被敲掉的砖块自身）。
# 【图示推演】
# 以 grid = [[1,0,0,0],[1,1,1,0]], hits = [[1,0]] 为例：
#   1. 预敲掉 (1,0): g = [[1,0,0,0],[0,1,1,0]]，屋顶连通块仅含 (0,0) 与屋顶，size = 2
#   2. 逆序补回 (1,0): prev = 2；合并 (1,0) 与上方 (0,0) 及右侧 (1,1)-(1,2)
#   3. 合并后屋顶连通块包含屋顶+(0,0)+(1,0)+(1,1)+(1,2)，curr = 5
#   4. 掉落数 = max(0, 5 - 2 - 1) = 2。
# 【复杂度分析】
# 时间复杂度：O((m * n + Q) * α(m * n))，其中 Q 为 hits 长度，α 为反阿克曼函数。
# 空间复杂度：O(m * n)，用于副本网格和并查集的父指针与连通块大小数组。
# ============================================================================

class Solution:
    def hitBricks(self, grid: list[list[int]], hits: list[list[int]]) -> list[int]:
        def find(x):
            if p[x] != x:
                p[x] = find(p[x])
            return p[x]

        def union(a, b):
            pa, pb = find(a), find(b)
            if pa != pb:
                size[pb] += size[pa]
                p[pa] = pb

        m, n = len(grid), len(grid[0])
        p = list(range(m * n + 1))
        size = [1] * len(p)
        g = deepcopy(grid)
        for i, j in hits:
            # 先在副本中敲掉全部 hits 位置，再逆序补回
            g[i][j] = 0
        for j in range(n):
            if g[0][j] == 1:
                # 将顶行砖块连接到虚拟屋顶节点 m*n
                union(j, m * n)
        for i in range(1, m):
            for j in range(n):
                if g[i][j] == 0:
                    continue
                if g[i - 1][j] == 1:
                    union(i * n + j, (i - 1) * n + j)
                if j > 0 and g[i][j - 1] == 1:
                    union(i * n + j, i * n + j - 1)
        ans = []
        for i, j in hits[::-1]:
            if grid[i][j] == 0:
                ans.append(0)
                continue
            g[i][j] = 1
            prev = size[find(m * n)]
            if i == 0:
                union(j, m * n)
            for a, b in [(-1, 0), (1, 0), (0, 1), (0, -1)]:
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n and g[x][y] == 1:
                    union(i * n + j, x * n + y)
            curr = size[find(m * n)]
            # 屋顶连通块新增砖块数减 1 即为此次敲击掉落的砖块数
            ans.append(max(0, curr - prev - 1))
        return ans[::-1]
