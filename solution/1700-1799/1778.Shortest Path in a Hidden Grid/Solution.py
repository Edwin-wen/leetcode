# ============================================================================
# 1778. 未知网格中的最短路径 - 方法一：DFS 建图 + BFS 求最短路
#
# 【算法思路】
# 网格布局未知，只能通过 GridMaster 接口逐步探测。设机器人初始位置为相对坐标 (0, 0)。
# 第一阶段使用 DFS 探索所有可达格子：向四个方向尝试 canMove，未访问则 move 过去递归探索，返回时向相反方向 (k + 2) % 4 移动实现回溯，将所有可达坐标存入集合 vis 并记录终点 target。
# 第二阶段若未发现终点则返回 -1；否则在已知可达集合 vis 上从 (0, 0) 出发执行按层 BFS，首次到达 target 的层数即为最短路径长度。
#
# 【图示推演】
# 相对坐标探测过程示例：
#   起点 (0,0) -> canMove('R') 为真 -> move('R') 到 (0,1) 加入 vis
#   若 (0,1) 处 isTarget() 为真 -> 记录 target=(0,1)
#   回溯 move('L') 返回 (0,0)，继续探索其余方向
#   建图完成后从 (0,0) 在 vis 上 BFS -> 第 1 层即达 target，返回 1
#
# 【复杂度分析】
# 时间复杂度：O(m * n)，DFS 探索与 BFS 搜索每个可达格子最多各访问一次。
# 空间复杂度：O(m * n)，用于存储可达集合 vis、DFS 递归栈及 BFS 队列。
# ============================================================================

# """
# This is GridMaster's API interface.
# You should not implement it, or speculate about its implementation
# """
# class GridMaster(object):
#    def canMove(self, direction: str) -> bool:
#
#
#    def move(self, direction: str) -> bool:
#
#
#    def isTarget(self) -> None:
#
#


class Solution(object):
    def findShortestPath(self, master: "GridMaster") -> int:
        def dfs(i: int, j: int):
            if master.isTarget():
                nonlocal target
                target = (i, j)
                return
            for k, c in enumerate(s):
                x, y = i + dirs[k], j + dirs[k + 1]
                if master.canMove(c) and (x, y) not in vis:
                    vis.add((x, y))
                    # DFS 探测相邻可达格，递归结束后沿反方向 (k+2)%4 回溯
                    master.move(c)
                    dfs(x, y)
                    master.move(s[(k + 2) % 4])

        s = "URDL"
        dirs = (-1, 0, 1, 0, -1)
        target = None
        vis = set()
        # 先通过 DFS 建图并寻找终点，不可达则直接返回 -1
        dfs(0, 0)
        if target is None:
            return -1
        vis.discard((0, 0))
        q = deque([(0, 0)])
        ans = -1
        while q:
            ans += 1
            for _ in range(len(q)):
                i, j = q.popleft()
                # 按层 BFS 求从 (0,0) 到 target 的最短步数
                if (i, j) == target:
                    return ans
                for a, b in pairwise(dirs):
                    x, y = i + a, j + b
                    if (x, y) in vis:
                        vis.remove((x, y))
                        q.append((x, y))
        return -1
