# ============================================================================
# 3311. 构造符合图结构的二维矩阵 - 方法一：按度数构造首行 + 逐行递推
# 【算法思路】
# 网格图中每个节点的度数直接刻画了其位置：度为 1 必为单列/单行网格的端点；若无度为 1 且无度为 4，则是两列（或两行）网格，两个相邻的度为 2 节点构成首行；否则存在内部 4 度点，从一个 2 度角出发沿度数 < 4 的边界点走到下一个 2 度角即得首行。
# 确定首行 row 后，后续每一行中每个格子正下方的节点恰好是上一行对应节点尚未访问过的唯一邻居，因此标记当前行已访问并逐行向下推导，即可在 O(n) 时间内构造出完整矩阵。
# 【图示推演】
# n = 9 (3x3 网格): 度为 2 的角点有 4 个，度为 3 的边点有 4 个，度为 4 的中心点有 1 个
# 构造首行: 从某 2 度角 8 出发 -> 沿度 < 4 的边走到 6 (度3) -> 到达另一 2 度角 3 => row = [8, 6, 3]
# 第 2 行: 分别取 8, 6, 3 未访问的唯一邻居 -> [7, 4, 2]
# 第 3 行: 分别取 7, 4, 2 未访问的唯一邻居 -> [1, 0, 5]
# 【复杂度分析】
# 时间复杂度：O(n)，网格图边数小于 2n，建图与逐行构造均为线性。
# 空间复杂度：O(n)，用于存储邻接表、访问标记和结果矩阵。
# ============================================================================

class Solution:
    def constructGridLayout(self, n: int, edges: list[list[int]]) -> list[list[int]]:
        g = [[] for _ in range(n)]
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)
        deg = [-1] * 5
        # 按度数记录代表节点，用于判断网格是单列、双列还是多列
        for x, ys in enumerate(g):
            deg[len(ys)] = x
        # 分三种情况构造第一行 row
        if deg[1] != -1:
            row = [deg[1]]
        elif deg[4] == -1:
            x = deg[2]
            for y in g[x]:
                if len(g[y]) == 2:
                    row = [x, y]
                    break
        else:
            x = deg[2]
            row = [x]
            pre = x
            x = g[x][0]
            while len(g[x]) > 2:
                row.append(x)
                for y in g[x]:
                    if y != pre and len(g[y]) < 4:
                        pre = x
                        x = y
                        break
            row.append(x)

        ans = [row]
        vis = [False] * n
        # 逐行向下扩展：每行节点未访问的邻居构成下一行
        for _ in range(n // len(row) - 1):
            for x in row:
                vis[x] = True
            nxt = []
            for x in row:
                for y in g[x]:
                    if not vis[y]:
                        nxt.append(y)
                        break
            ans.append(nxt)
            row = nxt
        return ans
