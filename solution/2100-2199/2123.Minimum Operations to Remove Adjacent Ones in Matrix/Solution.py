# ============================================================================
# 2123. 使矩阵中的 1 互不相邻的最小操作数 - 方法一：匈牙利算法
# 【算法思路】
# 将矩阵中所有值为 1 的格子视为顶点，四连通相邻的 1 之间连边；按坐标和 (i + j) 的奇偶性可将顶点划分为左右两部，构成二分图。
# 消除所有相邻的 1 等价于求二分图的最小点覆盖，由 König 定理知最小点覆盖数等于最大匹配数；使用匈牙利算法对左侧（奇偶和为 1）的每个 1 寻找增广路，最大匹配数即为最少操作数。
# 【图示推演】
# 以 grid = [[1,1,0],[0,1,1],[1,1,1]] 为例，按 (i+j)%2 划分二分图：
#   左部 (奇数格 1): (0,1)=1, (1,2)=5, (2,1)=7
#   右部 (偶数格 1): (0,0)=0, (1,1)=4, (2,0)=6, (2,2)=8
#   匈牙利算法增广匹配: 1-0, 5-4, 7-6 -> 最大匹配数 = 3，最少操作 3 次
# 【复杂度分析】
# 时间复杂度：O(V * E)，空间复杂度：O(V + E)，其中 V 为矩阵中 1 的个数，E 为相邻 1 对的边数。
# ============================================================================

class Solution:
    def minimumOperations(self, grid: list[list[int]]) -> int:
        def find(i: int) -> int:
            for j in g[i]:
                if j not in vis:
                    vis.add(j)
                    # 若右部点 j 未匹配或其原匹配点能找到新增广路，则更新匹配
                    if match[j] == -1 or find(match[j]):
                        match[j] = i
                        return 1
            return 0

        g = defaultdict(list)
        m, n = len(grid), len(grid[0])
        for i, row in enumerate(grid):
            for j, v in enumerate(row):
                # 仅从 (i + j) 为奇数的 1 出发向相邻的 1 连边，构建二分图
                if (i + j) % 2 and v:
                    x = i * n + j
                    if i < m - 1 and grid[i + 1][j]:
                        g[x].append(x + n)
                    if i and grid[i - 1][j]:
                        g[x].append(x - n)
                    if j < n - 1 and grid[i][j + 1]:
                        g[x].append(x + 1)
                    if j and grid[i][j - 1]:
                        g[x].append(x - 1)

        match = [-1] * (m * n)
        ans = 0
        for i in g.keys():
            vis = set()
            # 依次为每个左部点寻找增广路并累加最大匹配数
            ans += find(i)
        return ans
