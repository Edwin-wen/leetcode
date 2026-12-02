# ============================================================================
# 2056. 棋盘上有效移动组合的数目 - 方法一：DFS 回溯 + 时空冲突检测
# 【算法思路】
# 棋子数 n <= 4 且棋盘为 8x8，按棋子编号 0..n-1 依次 DFS 枚举每个棋子的「停留原地」或「选定方向与步数」方案。
# 用 dist[i][x][y] 记录第 i 个棋子经过 (x, y) 的时刻，end[i] 记录其终点及到达时刻：每步向前移动前用 checkPass 校验无同时同格且未撞上已停住的棋子；尝试停步前用 checkStop 校验此前所有棋子均不会在 >= t 时刻经过或停留于该格。
# 【图示推演】
# DFS(i) 安排第 i 个棋子：
#   1) 尝试原地不动 (x, y, t=0)：若 checkStop 通过 -> 递归 DFS(i+1)
#   2) 枚举该棋子合法方向 (dx, dy)，步数 nt = 1, 2, ...：
#      - 若越界或 checkPass 失败 -> 终止该方向
#      - 记录 dist[i][nx][ny]=nt, end[i]=(nx,ny,nt)，若 checkStop 通过 -> 递归 DFS(i+1)
# 【复杂度分析】
# 时间复杂度：O((8 * 7)^n) 级别（实际受冲突剪枝远小于上界），其中 n <= 4。
# 空间复杂度：O(n * 8^2)，用于存储各棋子的时空轨迹数组 dist 与终点 end。
# ============================================================================

rook_dirs = [(1, 0), (-1, 0), (0, 1), (0, -1)]
bishop_dirs = [(1, 1), (1, -1), (-1, 1), (-1, -1)]
queue_dirs = rook_dirs + bishop_dirs


def get_dirs(piece: str) -> list[Tuple[int, int]]:
    match piece[0]:
        case "r":
            return rook_dirs
        case "b":
            return bishop_dirs
        case _:
            return queue_dirs


class Solution:
    def countCombinations(self, pieces: list[str], positions: list[list[int]]) -> int:
        def check_stop(i: int, x: int, y: int, t: int) -> bool:
            # 停步检测：此前所有棋子经过 (x, y) 的时间均须严格小于 t
            return all(dist[j][x][y] < t for j in range(i))

        def check_pass(i: int, x: int, y: int, t: int) -> bool:
            for j in range(i):
                # 途经检测：禁止同时同格及撞上已停驻的棋子
                if dist[j][x][y] == t:
                    return False
                if end[j][0] == x and end[j][1] == y and end[j][2] <= t:
                    return False
            return True

        def dfs(i: int) -> None:
            if i >= n:
                nonlocal ans
                ans += 1
                return
            x, y = positions[i]
            dist[i][:] = [[-1] * m for _ in range(m)]
            dist[i][x][y] = 0
            end[i] = (x, y, 0)
            if check_stop(i, x, y, 0):
                dfs(i + 1)
            dirs = get_dirs(pieces[i])
            for dx, dy in dirs:
                dist[i][:] = [[-1] * m for _ in range(m)]
                dist[i][x][y] = 0
                nx, ny, nt = x + dx, y + dy, 1
                # 沿当前方向逐步推进，合法则记录轨迹并尝试停步递归下一个棋子
                while 1 <= nx < m and 1 <= ny < m and check_pass(i, nx, ny, nt):
                    dist[i][nx][ny] = nt
                    end[i] = (nx, ny, nt)
                    if check_stop(i, nx, ny, nt):
                        dfs(i + 1)
                    nx += dx
                    ny += dy
                    nt += 1

        n = len(pieces)
        m = 9
        dist = [[[-1] * m for _ in range(m)] for _ in range(n)]
        end = [(0, 0, 0) for _ in range(n)]
        ans = 0
        dfs(0)
        return ans
