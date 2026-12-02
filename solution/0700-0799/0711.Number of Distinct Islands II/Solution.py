# ============================================================================
# 711. 不同岛屿的数量 II - 方法一：DFS + 八种对称变换规范化
#
# 【算法思路】
# 与 694 题仅支持平移不同，本题中两个岛屿只要经过「旋转（0/90/180/270 度）」或「镜像翻转（左右/上下）」后能够通过平移重合，即视为同一形状。
# 先用 DFS 找出每座岛屿的所有陆地坐标集合 shape（同时原地置 0 标记已访问）。
# 为了得到与方向、位置无关的唯一规范化签名（Canonical Form）：对每个点 (i, j) 生成二面体群 D4 的全部 8 种正交变换坐标：(±i, ±j) 与 (±j, ±i)。将这 8 组点集各自内部按坐标升序排序，并统一减去各自首个点坐标使之平移到原点 (0, 0)；最后从这 8 个标准点集中选取字典序最小的一个作为该岛屿的唯一签名存入集合去重。
#
# 【图示推演】
# 示例：grid = [[1,1,0,0,0],[1,0,0,0,0],[0,0,0,0,1],[0,0,0,1,1]]
# 岛 A 坐标：[(0,0), (0,1), (1,0)]
#   8 种变换平移归零后包含：[(0,0),(0,1),(1,0)]、[(0,0),(0,1),(1,1)] 等 -> 最小字典序为 [(0,0),(0,1),(1,0)]
# 岛 B 坐标：[(2,4), (3,3), (3,4)]
#   经 (-i, -j)（旋转 180 度）得 [(-2,-4), (-3,-3), (-3,-4)] -> 排序后平移归零同样得 [(0,0),(0,1),(1,0)]
# 两岛签名相同，集合去重后返回 1
#
# 【复杂度分析】
# - 时间复杂度：O(m * n * log(m * n))，每座岛屿需对 8 组共 8 * |island| 个点排序，所有岛屿总点数不超过 m * n。
# - 空间复杂度：O(m * n)，递归栈、变换数组与哈希集合共占用 O(m * n) 空间。
# ============================================================================

class Solution:
    def numDistinctIslands2(self, grid: list[list[int]]) -> int:
        def dfs(i, j, shape):
            # DFS 收集四连通陆地坐标并原地置 0 标记已访问
            shape.append([i, j])
            grid[i][j] = 0
            for a, b in [[1, 0], [-1, 0], [0, 1], [0, -1]]:
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n and grid[x][y] == 1:
                    dfs(x, y, shape)

        def normalize(shape):
            shapes = [[] for _ in range(8)]
            for i, j in shape:
                # 生成 8 种对称变换对应的坐标集合
                shapes[0].append([i, j])
                shapes[1].append([i, -j])
                shapes[2].append([-i, j])
                shapes[3].append([-i, -j])
                shapes[4].append([j, i])
                shapes[5].append([j, -i])
                shapes[6].append([-j, i])
                # 逐一排序并平移减去首点坐标，消除平移自由度
                shapes[7].append([-j, -i])
            for e in shapes:
                e.sort()
                for i in range(len(e) - 1, -1, -1):
                    e[i][0] -= e[0][0]
                    e[i][1] -= e[0][1]
            # 挑选字典序最小的变换序列转为不可变元组用于集合去重
            shapes.sort()
            return tuple(tuple(e) for e in shapes[0])

        m, n = len(grid), len(grid[0])
        s = set()
        for i in range(m):
            for j in range(n):
                if grid[i][j]:
                    shape = []
                    dfs(i, j, shape)
                    s.add(normalize(shape))
        return len(s)
