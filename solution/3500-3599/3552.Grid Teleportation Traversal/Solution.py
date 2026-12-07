# ============================================================================
# 3552. 网格传送门旅游 - 方法一：0-1 BFS
# 【算法思路】
# 网格中向四邻域移动的边权为 1，同字母传送门之间传送的边权为 0，且每个字母的传送门最多使用一次。这是典型的边权仅为 0 和 1 的最短路问题，适合使用双端队列 0-1 BFS。
# 先预处理哈希表 g，将每个大写字母对应的所有网格坐标分组保存。从 (0, 0) 出发，维护最短距离数组 dist。
# 每次从队头弹出 (i, j)：若到达终点直接返回；若该位置是尚未使用的传送门字母 c，则将 g[c] 中所有更优位置以距离 d 压入队头并删除 g[c]（防止重复传送）；再向四个方向扩展非障碍物邻居，以距离 d + 1 压入队尾。
# 【图示推演】
# 以 matrix = [「A..」, 「.A.」, 「...」] 为例：
# 1. 初始队头弹出 (0, 0) (d=0)，为传送门 'A' -> 零代价传送至 (1, 1) (d=0) 压入队头，并删除 'A'
# 2. 队头弹出 (1, 1) (d=0) -> 普通移动扩展 (1, 2) (d=1), (2, 1) (d=1) 压入队尾
# 3. 弹出 (1, 2) (d=1) -> 扩展终点 (2, 2) (d=2)，最终返回 2
# 【复杂度分析】
# 时间复杂度：O(m * n)，每个格子和每个传送门字母最多被松弛处理常数次。
# 空间复杂度：O(m * n)，距离数组、双端队列与传送门映射表均占 O(m * n) 空间。
# ============================================================================

class Solution:
    def minMoves(self, matrix: list[str]) -> int:
        m, n = len(matrix), len(matrix[0])
        g = defaultdict(list)
        for i, row in enumerate(matrix):
            for j, c in enumerate(row):
                if c.isalpha():
                    # 按字母分组记录所有传送门坐标
                    g[c].append((i, j))
        dirs = (-1, 0, 1, 0, -1)
        dist = [[inf] * n for _ in range(m)]
        dist[0][0] = 0
        q = deque([(0, 0)])
        while q:
            i, j = q.popleft()
            d = dist[i][j]
            if i == m - 1 and j == n - 1:
                return d
            c = matrix[i][j]
            if c in g:
                for x, y in g[c]:
                    if d < dist[x][y]:
                        dist[x][y] = d
                        # 边权为 0 的传送门转移压入队头，并删除该字母
                        q.appendleft((x, y))
                del g[c]
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if (
                    0 <= x < m
                    and 0 <= y < n
                    and matrix[x][y] != "#"
                    and d + 1 < dist[x][y]
                ):
                    dist[x][y] = d + 1
                    # 边权为 1 的四方向普通移动压入队尾
                    q.append((x, y))
        return -1
