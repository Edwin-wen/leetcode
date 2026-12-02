# ============================================================================
# 1728. 猫和老鼠 II - 方法一：逆向拓扑排序（博弈论状态图）
#
# 【算法思路】
# 将二维网格展平为一维编号 v = i * n + j，分别预处理老鼠和猫从每个合法格子可一步跳达的邻接表 gMouse 与 gCat。
# 定义博弈状态 (m, c, t)：老鼠在 m、猫在 c、当前轮到 t 移动（0 表示鼠，1 表示猫）；ans[m][c][t] 为 1 表示鼠胜，2 表示猫胜，0 表示未决；degree[m][c][t] 记录该状态的合法后继状态数。
# 从所有已知终局（鼠先到食物、猫先到食物、猫鼠同格）入队出发做逆向拓扑排序：若前驱状态的行动方与当前胜方一致，则前驱状态立即必胜；否则将前驱状态出度减 1，若出度归零说明所有走法皆导致对方胜，故前驱状态必败。
#
# 【图示推演】
# 终局初始化（入队）：
#   (food, i, 1) -> ans=1（鼠刚跳到食物，鼠胜）
#   (i, food, 0) -> ans=2（猫刚跳到食物，猫胜）
#   (i, i, 0/1)  -> ans=2（猫鼠同格，猫胜）
# 逆推前驱 (pm, pc, pt) <- (m, c, t)（胜方 res）：
#   若 pt == res - 1：行动方可主动走到必胜态 -> ans[pm][pc][pt] = res 入队
#   否则：degree[pm][pc][pt]--，归 0 时说明无路可逃 -> ans[pm][pc][pt] = res 入队
# 最终判断初始态 ans[mouseStart][catStart][0] == 1
#
# 【复杂度分析】
# - 时间复杂度：O(m^2 * n^2 * (m + n))，状态总数为 2 * (m*n)^2，每个状态最多沿四个方向扩展 O(m + n) 条边。
# - 空间复杂度：O(m^2 * n^2)，用于存储 degree、ans 状态表及拓扑队列。
# ============================================================================

class Solution:
    def canMouseWin(self, grid: list[str], catJump: int, mouseJump: int) -> bool:
        m, n = len(grid), len(grid[0])
        cat_start = mouse_start = food = 0
        dirs = (-1, 0, 1, 0, -1)
        g_mouse = [[] for _ in range(m * n)]
        g_cat = [[] for _ in range(m * n)]

        for i, row in enumerate(grid):
            for j, c in enumerate(row):
                if c == "#":
                    continue
                v = i * n + j
                if c == "C":
                    cat_start = v
                elif c == "M":
                    mouse_start = v
                elif c == "F":
                    food = v
                for a, b in pairwise(dirs):
                    # 沿四个方向预处理老鼠与猫在跳跃范围内可达的邻接点
                    for k in range(mouseJump + 1):
                        x, y = i + k * a, j + k * b
                        if not (0 <= x < m and 0 <= y < n and grid[x][y] != "#"):
                            break
                        g_mouse[v].append(x * n + y)
                    for k in range(catJump + 1):
                        x, y = i + k * a, j + k * b
                        if not (0 <= x < m and 0 <= y < n and grid[x][y] != "#"):
                            break
                        g_cat[v].append(x * n + y)
        return self.calc(g_mouse, g_cat, mouse_start, cat_start, food) == 1

    def calc(
        self,
        g_mouse: list[list[int]],
        g_cat: list[list[int]],
        mouse_start: int,
        cat_start: int,
        hole: int,
    ) -> int:
        def get_prev_states(state):
            m, c, t = state
            pt = t ^ 1
            pre = []
            if pt == 1:
                for pc in g_cat[c]:
                    if ans[m][pc][1] == 0:
                        pre.append((m, pc, pt))
            else:
                for pm in g_mouse[m]:
                    if ans[pm][c][0] == 0:
                        pre.append((pm, c, 0))
            return pre

        n = len(g_mouse)
        degree = [[[0, 0] for _ in range(n)] for _ in range(n)]
        for i in range(n):
            for j in range(n):
                degree[i][j][0] = len(g_mouse[i])
                degree[i][j][1] = len(g_cat[j])

        ans = [[[0, 0] for _ in range(n)] for _ in range(n)]
        q = deque()
        for i in range(n):
            # 初始化所有终局状态（鼠到食物、猫到食物、猫鼠同格）并入队
            ans[hole][i][1] = 1
            ans[i][hole][0] = 2
            ans[i][i][1] = ans[i][i][0] = 2
            q.append((hole, i, 1))
            q.append((i, hole, 0))
            q.append((i, i, 0))
            q.append((i, i, 1))
        while q:
            state = q.popleft()
            t = ans[state[0]][state[1]][state[2]]
            for prev_state in get_prev_states(state):
                pm, pc, pt = prev_state
                # 前驱行动方与当前胜方一致则直接必胜
                if pt == t - 1:
                    ans[pm][pc][pt] = t
                    q.append(prev_state)
                else:
                    # 否则扣减出度，出度归 0 说明全为必败分支，标记为对方胜
                    degree[pm][pc][pt] -= 1
                    if degree[pm][pc][pt] == 0:
                        ans[pm][pc][pt] = t
                        q.append(prev_state)
        return ans[mouse_start][cat_start][0]
