# ============================================================================
# 305. 岛屿数量 II - 方法一：并查集动态维护连通分量
#
# 【算法思路】
# 网格初始全为水，随着 addLand 操作逐步将坐标 (i, j) 变成陆地，需要实时返回当前岛屿连通块数量 cnt。
# 使用并查集（带路径压缩与按集合大小合并）维护所有陆地格子（将二维坐标 (i, j) 映射为一维编号 i * n + j）。
# 每次操作处理坐标 (i, j)：
# 1. 若 grid[i][j] 已是陆地，则重复添加不改变连通结构，直接记录当前 cnt；
# 2. 否则标记 grid[i][j] = 1，新陆地自成一岛令 cnt++，随后检查上下左右四个邻居：若邻格在界内且也是陆地，尝试用并查集合并两者；每成功合并两个原本不同的连通块，岛屿数 cnt--。
#
# 【图示推演】
# 示例：m = 3, n = 3, positions = [[0,0], [0,1], [1,2], [2,1]]
# add(0,0): cnt=1, 无陆地邻居 -> ans=[1]
# add(0,1): cnt=2, 邻格(0,0)是陆地且合并成功 -> cnt=1 -> ans=[1, 1]
# add(1,2): cnt=2, 四邻无陆地 -> ans=[1, 1, 2]
# add(2,1): cnt=3, 四邻无陆地 -> ans=[1, 1, 2, 3]
#
# 【复杂度分析】
# - 时间复杂度：O(k * α(mn))，k 为 positions 长度，每次最多触发 4 次并查集操作，α 为反阿克曼函数。
# - 空间复杂度：O(mn)，网格标记数组与并查集父指针、大小数组均需 O(mn) 空间。
# ============================================================================

class UnionFind:
    def __init__(self, n: int):
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x: int):
        # 路径压缩查找根节点
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    # 合并两个编号所在连通块，按规模大小将小树挂到大树下
    def union(self, a: int, b: int) -> bool:
        pa, pb = self.find(a - 1), self.find(b - 1)
        if pa == pb:
            return False
        if self.size[pa] > self.size[pb]:
            self.p[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.p[pa] = pb
            self.size[pb] += self.size[pa]
        return True


class Solution:
    def numIslands2(self, m: int, n: int, positions: list[list[int]]) -> list[int]:
        uf = UnionFind(m * n)
        grid = [[0] * n for _ in range(m)]
        ans = []
        dirs = (-1, 0, 1, 0, -1)
        cnt = 0
        for i, j in positions:
            # 重复填海同一位置时不新增岛屿，直接记录当前 cnt
            if grid[i][j]:
                ans.append(cnt)
                continue
            grid[i][j] = 1
            cnt += 1
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                # 与四邻已有陆地执行并查集合并，合并成功则岛屿数减 1
                if (
                    0 <= x < m
                    and 0 <= y < n
                    and grid[x][y]
                    and uf.union(i * n + j, x * n + y)
                ):
                    cnt -= 1
            ans.append(cnt)
        return ans
