# ============================================================================
# 2850. 将石头分散到网格图的最少移动次数 - 方法一：朴素 BFS
#
# 【算法思路】
# 将 3 × 3 网格序列化为长度为 9 的字符串（或元组）作为状态节点，目标状态为 「111111111」。
# 从初始状态出发进行广度优先搜索（BFS）：每次将任意石头数 > 1 的格子移动 1 颗石头到相邻石头数 < 2 的格子，
# 用哈希集合 vis 去重。首次到达目标状态时的搜索层数即为最少移动次数。
#
# 【图示推演】
# 以 grid = [[1,1,0],[1,1,1],[1,2,1]] 为例：
#   第 0 层： 「110111121」
#   第 1 层： (2,1)->(2,2) 得 「110111112」
#   第 2 层： (2,2)->(1,2) 得 「110112111」
#   第 3 层： (1,2)->(0,2) 得 「111111111」 => 返回 3
#
# 【复杂度分析】
# 时间复杂度：O(S)，其中 S 为可达网格状态数（3×3 和为 9 的状态总数不超过 C(17, 8) = 24310）。
# 空间复杂度：O(S)，用于存储 BFS 队列与已访问状态集合。
# ============================================================================

class Solution:
    def minimumMoves(self, grid: list[list[int]]) -> int:
        q = deque([tuple(tuple(row) for row in grid)])
        vis = set(q)
        ans = 0
        dirs = (-1, 0, 1, 0, -1)
        while 1:
            for _ in range(len(q)):
                cur = q.popleft()
                # 所有格子均不为 0（即全为 1）时返回当前步数
                if all(x for row in cur for x in row):
                    return ans
                for i in range(3):
                    for j in range(3):
                        # 从石头数大于 1 的格子向四邻域移动一颗石头
                        if cur[i][j] > 1:
                            for a, b in pairwise(dirs):
                                x, y = i + a, j + b
                                if 0 <= x < 3 and 0 <= y < 3 and cur[x][y] < 2:
                                    nxt = [list(row) for row in cur]
                                    nxt[i][j] -= 1
                                    nxt[x][y] += 1
                                    nxt = tuple(tuple(row) for row in nxt)
                                    # 状态去重并加入队列
                                    if nxt not in vis:
                                        vis.add(nxt)
                                        q.append(nxt)
            ans += 1
