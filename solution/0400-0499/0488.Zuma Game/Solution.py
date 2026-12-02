# ============================================================================
# 488. 祖玛游戏 - 方法一：广度优先搜索（BFS）
#
# 【算法思路】
# 将当前桌面字符串与剩余手球视为搜索状态，从初始桌面出发执行 BFS，每层向桌面插入一颗手球并触发连锁三消，首次清空桌面时的层数即为最少用球数。
# 为减少分支与重复搜索，每一步对当前手球按颜色去重，消除函数循环使用正则匹配并移除所有长度 >= 3 的同色连续段，并用 visited 集合对去重后的桌面状态判重。
#
# 【图示推演】
# 以 board = 「WWRRBBWW」, hand = 「WRBRW」 为例：
# 第 0 层：状态 (「WWRRBBWW」, 「WRBRW」)
# 第 1 层：插入 'R' 得「WWRRRBBWW」-> 消去 RRR -> 「WWBBWW」，手球剩「WBRW」
# 第 2 层：插入 'B' 得「WWBBBWW」-> 消去 BBB -> 「WWWW」-> 消去 WWWW -> 「」空串，返回 2
#
# 【复杂度分析】
# 设手球数为 H、桌面长度为 B，状态数受限且随搜索剪枝指数级收敛，时间与空间复杂度取决于可达状态数。
# ============================================================================

class Solution:
    def findMinStep(self, board: str, hand: str) -> int:
        def remove(s):
            while len(s):
                # 循环利用正则消去长度不少于 3 的同色连续段，直到串长不再变化
                next = re.sub(r'B{3,}|G{3,}|R{3,}|W{3,}|Y{3,}', '', s)
                if len(next) == len(s):
                    break
                s = next
            return s

        visited = set()
        q = deque([(board, hand)])
        while q:
            state, balls = q.popleft()
            # BFS 首次遇到空桌面时，已消耗球数 len(hand) - len(balls) 即为最少步数
            if not state:
                return len(hand) - len(balls)
            # 使用 set(balls) 对手球按颜色去重，避免同色球重复插入同一位置
            for ball in set(balls):
                b = balls.replace(ball, '', 1)
                for i in range(1, len(state) + 1):
                    s = state[:i] + ball + state[i:]
                    s = remove(s)
                    # 对消除后的桌面字符串判重，避免重复状态入队
                    if s not in visited:
                        visited.add(s)
                        q.append((s, b))
        return -1
