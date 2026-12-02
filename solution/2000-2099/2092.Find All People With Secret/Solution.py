# ============================================================================
# 2092. 找出知晓秘密的所有专家 - 方法一：按时间分组 + BFS 图遍历
#
# 【算法思路】
# 1. 秘密共享在同一时刻是瞬时且可传递的，但不同时刻之间不会逆向传播。因此先将所有会议按时间 time 升序排序。
# 2. 维护布尔数组 vis 表示每位专家是否已知晓秘密，初始 vis[0] = vis[firstPerson] = true。
# 3. 双指针 [i, j] 切分出同一时刻的所有会议，建立该时刻的临时无向图 g 并收集参与者集合 s；将 s 中所有已知情者入队，执行 BFS 将同一连通分量内的专家全部标记为知情，再推进到下一时刻。
#
# 【图示推演】
# n = 6, firstPerson = 1, 初始 vis = {0, 1}
# 按时间分组处理 meetings:
#   t = 5:  边 (1,2)   -> 1 已知情 -> BFS 传播至 2, vis = {0, 1, 2}
#   t = 8:  边 (2,3)   -> 2 已知情 -> BFS 传播至 3, vis = {0, 1, 2, 3}
#   t = 10: 边 (1,5)   -> 1 已知情 -> BFS 传播至 5, vis = {0, 1, 2, 3, 5}
#
# 【复杂度分析】
# 时间复杂度：O(m log m + n)，其中 m 为会议数、n 为专家数，排序耗时 O(m log m)，每条会议边建图与 BFS 仅处理常数次。
# 空间复杂度：O(m + n)，用于存储临时图、队列及访问数组。
# ============================================================================

class Solution:
    def findAllPeople(
        self, n: int, meetings: list[list[int]], firstPerson: int
    ) -> list[int]:
        vis = [False] * n
        vis[0] = vis[firstPerson] = True
        # 按会议时间升序排列，便于按时刻分组模拟
        meetings.sort(key=lambda x: x[2])
        i, m = 0, len(meetings)
        while i < m:
            j = i
            # 找出同一时刻的全部会议区间 [i, j]
            while j + 1 < m and meetings[j + 1][2] == meetings[i][2]:
                j += 1
            s = set()
            g = defaultdict(list)
            for x, y, _ in meetings[i : j + 1]:
                g[x].append(y)
                g[y].append(x)
                s.update([x, y])
            # 将本时刻参与会议且已知情的专家作为多源 BFS 起点
            q = deque([u for u in s if vis[u]])
            # BFS 扩展同一时刻的连通分量，更新知情状态
            while q:
                u = q.popleft()
                for v in g[u]:
                    if not vis[v]:
                        vis[v] = True
                        q.append(v)
            i = j + 1
        return [i for i, v in enumerate(vis) if v]
