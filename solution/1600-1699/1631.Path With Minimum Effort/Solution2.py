# ============================================================================
# 1631. 最小体力消耗路径 - 方法二：二分答案 + BFS
# 【算法思路】
# 若存在最大高度差不超过 h 的路径，则对任意更大阈值也必然存在，可行性关于 h 具有单调性。
# 在 [0, 10^6] 上二分体力消耗上限 mid：每次通过 BFS 仅沿高度差 <= mid 的边从 (0, 0) 搜索，若能到达 (m-1, n-1) 则收缩右边界 r = mid，否则收缩左边界 l = mid + 1。
# 【图示推演】
# 以 heights = [[1,2,2],[3,8,2],[5,3,5]] 为例：
# 二分试探 mid = 1：仅走差值 <= 1 的边无法到达 (2, 2) -> l = 2
# 二分试探 mid = 2：路径 (0,0)->(1,0)->(2,0)->(2,1)->(2,2) 差值均 <= 2 -> 可达，r = 2
# 区间收敛 l = r = 2 -> 返回 2
# 【复杂度分析】
# 时间复杂度：O(mn log M)，其中 M = 10^6 为高度差上界，二分 O(log M) 次，每次 BFS 耗时 O(mn)。
# 空间复杂度：O(mn)，BFS 队列与访问标记数组。
# ============================================================================

class Solution:
    def minimumEffortPath(self, heights: list[list[int]]) -> int:
        def check(h: int) -> bool:
            q = deque([(0, 0)])
            vis = {(0, 0)}
            dirs = (-1, 0, 1, 0, -1)
            while q:
                for _ in range(len(q)):
                    i, j = q.popleft()
                    # BFS 抵达右下角即判定当前阈值 h 可行
                    if i == m - 1 and j == n - 1:
                        return True
                    for a, b in pairwise(dirs):
                        x, y = i + a, j + b
                        if (
                            0 <= x < m
                            and 0 <= y < n
                            and (x, y) not in vis
                            # 仅扩展高度差不超过 h 的未访问邻格
                            and abs(heights[i][j] - heights[x][y]) <= h
                        ):
                            q.append((x, y))
                            vis.add((x, y))
            return False

        m, n = len(heights), len(heights[0])
        # 利用 bisect_left 在 [0, 10^6) 中二分最小可行阈值
        return bisect_left(range(10**6), True, key=check)
