# ============================================================================
# 749. 隔离病毒 - 方法一：多轮 DFS 连通块分析 + 模拟扩散
#
# 【算法思路】
# 按天模拟病毒扩散与围墙隔离过程，用网格状态区分：0 未感染、1 活跃感染、-1 已被防火墙永久隔离。
# 每一天执行以下步骤：
# 1. 通过 DFS 找出所有活跃病毒（值为 1）连通块 areas[t]，同时统计隔离该连通块所需的防火墙数 c[t]（即面向值为 0 邻格的共享边数），以及该块下一晚将感染的去重未感染格子集合 boundaries[t]。
# 2. 若不存在活跃连通块则结束；否则找出 boundaries[idx].size() 最大（威胁最大）的连通块 idx，将 c[idx] 累加到总墙数 ans，并把该连通块格子标记为 -1（已隔离）。
# 3. 其余未被隔离的活跃连通块向四周值为 0 的相邻格子扩散一圈（置为 1），随后进入下一天。
#
# 【图示推演】
# 示例 2: grid = [[1,1,1],[1,0,1],[1,1,1]]
# 第 1 天: 仅 1 个环状活跃连通块，面向中心 0 有 4 条共享边 (c[0]=4, boundaries={(1,1)})
# 选该唯一连通块封墙: ans += 4, 全部 1 改为 -1
# 第 2 天: 无活跃病毒连通块 -> 循环终止，返回 4
#
# 【复杂度分析】
# 时间复杂度 O(m * n * (m + n))（最多进行 O(m + n) 轮模拟，每轮全图遍历复杂度 O(mn)），空间复杂度 O(mn)。
# ============================================================================

class Solution:
    def containVirus(self, isInfected: list[list[int]]) -> int:
        def dfs(i, j):
            vis[i][j] = True
            areas[-1].append((i, j))
            for a, b in [[0, -1], [0, 1], [-1, 0], [1, 0]]:
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n:
                    if isInfected[x][y] == 1 and not vis[x][y]:
                        dfs(x, y)
                    # 遇到邻接的 0 格子时所需墙数 c[-1] 加 1，并加入去重威胁集合 boundaries[-1]
                    elif isInfected[x][y] == 0:
                        c[-1] += 1
                        boundaries[-1].add((x, y))

        m, n = len(isInfected), len(isInfected[0])
        ans = 0
        while 1:
            vis = [[False] * n for _ in range(m)]
            areas = []
            c = []
            boundaries = []
            for i, row in enumerate(isInfected):
                for j, v in enumerate(row):
                    if v == 1 and not vis[i][j]:
                        areas.append([])
                        boundaries.append(set())
                        c.append(0)
                        dfs(i, j)
            if not areas:
                break
            # 选取边界集合元素最多的病毒区作为今日隔离目标
            idx = boundaries.index(max(boundaries, key=len))
            ans += c[idx]
            for k, area in enumerate(areas):
                if k == idx:
                    for i, j in area:
                        # 把被隔离区域的单元格标记为 -1，终止其扩散
                        isInfected[i][j] = -1
                else:
                    for i, j in area:
                        for a, b in [[0, -1], [0, 1], [-1, 0], [1, 0]]:
                            x, y = i + a, j + b
                            # 其余未被隔离的病毒块向四周 0 格子传播一格
                            if 0 <= x < m and 0 <= y < n and isInfected[x][y] == 0:
                                isInfected[x][y] = 1
        return ans
