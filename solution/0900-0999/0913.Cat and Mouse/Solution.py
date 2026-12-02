# ============================================================================
# 913. 猫和老鼠 - 方法一：拓扑排序
#
# 【算法思路】
# 1. 用三元组 (m, c, t) 表示游戏状态：老鼠在 m、猫在 c、当前轮到 t（0 为鼠、1 为猫）行动；ans[m][c][t] 记录胜负（默认 0 平局），degree[m][c][t] 记录该状态的合法出度（猫不能进入洞 0）。
# 2. 边界终局入队：老鼠在洞 (0, j, *) 必为鼠胜；猫鼠同格 (i, i, *) 必为猫胜。
# 3. 逆向拓扑排序：从已知胜负的状态 (m, c, t) 反推前驱状态 (pm, pc, pt)。若前驱行动方 pt 与当前胜者相同，则前驱直接必胜并入队；否则将前驱出度减 1，若出度归零说明所有出路均必败，前驱判为对方胜并入队。
# 4. 队列清空后，未被确定的状态即为平局，返回初始状态 ans[1][2][MOUSE_TURN]。
#
# 【图示推演】
# 状态转移逆向推导示意：
#   终局 (0, c, CAT_TURN) [鼠胜] <--- 前驱 (pm, c, MOUSE_TURN)
#     └─ 前驱轮到鼠行动且能一步入洞 -> 直接标记为鼠胜并入队
#   终局 (i, i, MOUSE_TURN) [猫胜] <--- 前驱 (i, pc, CAT_TURN)
#     └─ 前驱轮到猫行动且能一步抓鼠 -> 直接标记为猫胜并入队
#   若某前驱所有后继均被判定为对方胜，出度降为 0 时标记为对方胜。
#
# 【复杂度分析】
# - 时间复杂度：O(n^3)，状态数为 O(n^2)，每个状态最多入队一次并遍历 O(n) 个前驱。
# - 空间复杂度：O(n^2)，用于存储 ans、degree 与 BFS 队列。
# ============================================================================

HOLE, MOUSE_START, CAT_START = 0, 1, 2
MOUSE_TURN, CAT_TURN = 0, 1
MOUSE_WIN, CAT_WIN, TIE = 1, 2, 0


class Solution:
    def catMouseGame(self, graph: list[list[int]]) -> int:
        def get_prev_states(state):
            m, c, t = state
            pt = t ^ 1
            pre = []
            if pt == CAT_TURN:
                for pc in graph[c]:
                    if pc != HOLE:
                        pre.append((m, pc, pt))
            else:
                for pm in graph[m]:
                    pre.append((pm, c, pt))
            return pre

        n = len(graph)
        ans = [[[0, 0] for _ in range(n)] for _ in range(n)]
        degree = [[[0, 0] for _ in range(n)] for _ in range(n)]
        for i in range(n):
            for j in range(1, n):
                # 初始化各状态出度，猫不能进入洞 0 故减去与洞相邻的边
                degree[i][j][MOUSE_TURN] = len(graph[i])
                degree[i][j][CAT_TURN] = len(graph[j])
            for j in graph[HOLE]:
                degree[i][j][CAT_TURN] -= 1
        q = deque()
        for j in range(1, n):
            # 边界终局入队：老鼠进洞必胜，猫鼠同格猫必胜
            ans[0][j][MOUSE_TURN] = ans[0][j][CAT_TURN] = MOUSE_WIN
            q.append((0, j, MOUSE_TURN))
            q.append((0, j, CAT_TURN))
        for i in range(1, n):
            ans[i][i][MOUSE_TURN] = ans[i][i][CAT_TURN] = CAT_WIN
            q.append((i, i, MOUSE_TURN))
            q.append((i, i, CAT_TURN))
        while q:
            state = q.popleft()
            t = ans[state[0]][state[1]][state[2]]
            for prev_state in get_prev_states(state):
                pm, pc, pt = prev_state
                if ans[pm][pc][pt] == TIE:
                    # 前驱行动方与当前胜者一致时，前驱直接必胜
                    win = (t == MOUSE_WIN and pt == MOUSE_TURN) or (
                        t == CAT_WIN and pt == CAT_TURN
                    )
                    if win:
                        ans[pm][pc][pt] = t
                        q.append(prev_state)
                    else:
                        # 否则前驱出度减 1，出度归零说明无路可走、判为对方胜
                        degree[pm][pc][pt] -= 1
                        if degree[pm][pc][pt] == 0:
                            ans[pm][pc][pt] = t
                            q.append(prev_state)
        return ans[MOUSE_START][CAT_START][MOUSE_TURN]
