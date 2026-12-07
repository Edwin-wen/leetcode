# ============================================================================
# 827. 最大人工岛 - 方法一：DFS 岛屿编号 + 枚举填海
# 【题目描述】
# 给你一个大小为 n x n 二进制矩阵 grid 。最多 只能将一格 0 变成 1 。
#
# 返回执行此操作后，grid 中最大的岛屿面积是多少？
#
# 岛屿 由一组上、下、左、右四个方向相连的 1 形成。
#
# 示例 1:
#
# 输入: grid = [[1, 0], [0, 1]]
# 输出: 3
# 解释: 将一格0变成1，最终连通两个小岛得到面积为 3 的岛屿。
#
# 示例 2:
#
# 输入: grid = [[1, 1], [1, 0]]
# 输出: 4
# 解释: 将一格0变成1，岛屿的面积扩大为 4。
#
# 示例 3:
#
# 输入: grid = [[1, 1], [1, 1]]
# 输出: 4
# 解释: 没有0可以让我们变成1，面积依然为 4。
#
# 提示：
#
# - n == grid.length
#
# - n == grid[i].length
#
# - 1 <= n <= 500
#
# - grid[i][j] 为 0 或 1
#
# 【算法思路】
# 先遍历整个网格，用 DFS 给每座岛屿分配唯一编号 root（从 1 开始），在二维数组 p[i][j] 中记录每个陆地格子所属的岛屿编号，同时在 cnt[root] 中统计该岛屿的面积，并用最大单岛面积初始化答案 ans（处理全为 1 的情况）。
# 再遍历网格中每个值为 0 的水域格子，收集其上下左右四个相邻格子所属的岛屿编号放入哈希集合 s 去重（避免同一座岛屿被重复累加）。
# 将集合中所有相邻不同岛屿的面积相加再加 1（当前 0 变为 1），更新全局最大面积 ans。
# 【图示推演】
# 以 grid = [[1, 0], [0, 1]] 为例：
#   1. DFS 编号: (0,0) 属岛 1 (cnt[1]=1)，(1,1) 属岛 2 (cnt[2]=1)，初始 ans=1
#   2. 枚举 (0,1)=0: 四邻所属岛屿集合 s = {1, 2} -> 面积 = 1 + cnt[1] + cnt[2] = 3
#   3. 枚举 (1,0)=0: 四邻所属岛屿集合 s = {1, 2} -> 面积 = 3
#   最终返回 ans = 3。
# 【复杂度分析】
# 时间复杂度：O(n^2)，每个格子在 DFS 和枚举阶段各访问常数次。
# 空间复杂度：O(n^2)，用于岛屿编号矩阵 p、面积数组 cnt 和 DFS 递归栈。
# ============================================================================

class Solution:
    def largestIsland(self, grid: list[list[int]]) -> int:
        def dfs(i: int, j: int):
            # DFS 为当前岛屿打上编号 root 并累加面积
            p[i][j] = root
            cnt[root] += 1
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if 0 <= x < n and 0 <= y < n and grid[x][y] and p[x][y] == 0:
                    dfs(x, y)

        n = len(grid)
        cnt = Counter()
        p = [[0] * n for _ in range(n)]
        dirs = (-1, 0, 1, 0, -1)
        root = 0
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                if x and p[i][j] == 0:
                    root += 1
                    dfs(i, j)
        # 初始化答案为现有最大岛屿面积（兼容全 1 网格）
        ans = max(cnt.values() or [0])
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                if x == 0:
                    s = set()
                    for a, b in pairwise(dirs):
                        x, y = i + a, j + b
                        if 0 <= x < n and 0 <= y < n:
                            s.add(p[x][y])
                    # 合并四邻不同岛屿的面积并加上当前填海的 1 格
                    ans = max(ans, sum(cnt[root] for root in s) + 1)
        return ans
