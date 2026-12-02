# ============================================================================
# 733. 图像渲染 - 方法二：广度优先搜索 (BFS)
#
# 【算法思路】
# 先检查初始颜色 oc = image[sr][sc] 是否已等于 color，若相等直接返回避免死循环。
# 将起点 (sr, sc) 染色为 color 并入队，随后不断弹出队首坐标，检查上下左右四个邻居。
# 若邻居在网格范围内且颜色仍为 oc，则在入队前立刻将其染色为 color（入队即标记，防止同一格子被多次入队）。
#
# 【图示推演】
# image = [[1,1,1],[1,1,0],[1,0,1]], (1,1) 染 2 入队
# 第 1 层弹出 (1,1): 同色邻居 (0,1), (1,0) 染 2 入队
# 第 2 层弹出 (0,1),(1,0): 邻居 (0,0), (0,2), (2,0) 染 2 入队
# 第 3 层弹出剩余节点无新同色邻居，队列清空 -> [[2,2,2],[2,2,0],[2,0,1]]
#
# 【复杂度分析】
# 时间复杂度 O(mn)，空间复杂度 O(mn)（队列空间），其中 m、n 为图像行数和列数。
# ============================================================================

class Solution:
    def floodFill(
        self, image: list[list[int]], sr: int, sc: int, color: int
    ) -> list[list[int]]:
        # 起点已为目标色时直接返回，避免无限循环
        if image[sr][sc] == color:
            return image
        q = deque([(sr, sc)])
        oc = image[sr][sc]
        # 将起点提前改色为 color 后加入 BFS 队列
        image[sr][sc] = color
        dirs = (-1, 0, 1, 0, -1)
        while q:
            i, j = q.popleft()
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                # 四邻域中未越界且颜色为 oc 的像素入队并立即染色
                if 0 <= x < len(image) and 0 <= y < len(image[0]) and image[x][y] == oc:
                    q.append((x, y))
                    image[x][y] = color
        return image
