# ============================================================================
# 838. 推多米诺 - 方法一：多源 BFS
# 【算法思路】
# 将所有初始受力的骨牌（'L' 或 'R'）视为多源 BFS 的起点，初始受力时间 time[i] = 0，受力方向列表 force[i] = [dominoes[i]]，全部入队。
# 按时间层级出队扩展：只有当 force[i] 中恰好只有 1 个方向 f 时，骨牌 i 才会真正倒向 f，并尝试推动相邻骨牌 j（'L' 推 i-1，'R' 推 i+1）。
# 对于相邻骨牌 j：若 time[j] == -1 说明首次受力，记录 time[j] = time[i] + 1 并入队；若 time[j] == time[i] + 1 说明同一时刻收到来自另一侧的力，追加到 force[j] 中形成平衡（后续出队时因长度不为 1 而保持竖直 '.'）。
# 【图示推演】
# 以 dominoes = 「R.L」 为例：
#   t=0 初始入队: 0('R', t=0), 2('L', t=0)
#   弹出 0('R'): 推 1 -> time[1]=1, force[1]=['R'], 1 入队
#   弹出 2('L'): 推 1 -> time[1]==1 -> force[1]=['R','L']（两力对冲）
#   弹出 1: len(force[1])==2 != 1 -> 保持 '.'，最终返回 「R.L」。
# 【复杂度分析】
# 时间复杂度：O(n)，每张骨牌最多入队和出队一次。
# 空间复杂度：O(n)，用于队列、时间数组 time 和受力列表 force。
# ============================================================================

class Solution:
    def pushDominoes(self, dominoes: str) -> str:
        n = len(dominoes)
        q = deque()
        time = [-1] * n
        force = defaultdict(list)
        for i, f in enumerate(dominoes):
            if f != '.':
                # 所有初始受力点入队，开启多源 BFS
                q.append(i)
                time[i] = 0
                force[i].append(f)
        ans = ['.'] * n
        while q:
            i = q.popleft()
            # 仅受单一方向的力才会倒向该方向并推动相邻骨牌
            if len(force[i]) == 1:
                ans[i] = f = force[i][0]
                j = i - 1 if f == 'L' else i + 1
                if 0 <= j < n:
                    t = time[i]
                    if time[j] == -1:
                        q.append(j)
                        time[j] = t + 1
                        force[j].append(f)
                    # 同一时刻收到相反推力，追加以标记平衡
                    elif time[j] == t + 1:
                        force[j].append(f)
        return ''.join(ans)
