# ============================================================================
# 752. 打开转盘锁 - 方法二：双向 BFS
# 【算法思路】
# 单向 BFS 在最坏情况下可能扩展近半个状态空间；由于起点 「0000」 和终点 target 均已知，可同时从两端出发进行双向 BFS，在中间相遇时即可拼出最短路径。
# 维护两个队列 q1、q2 及对应的距离哈希表 m1、m2，每轮优先选择元素数量更少的队列向外扩展一层。若扩展出的合法邻居已出现在另一方向的哈希表中，则两方向步数之和加 1 即为最短旋转次数。
# 【图示推演】
# 以起点 「0000」、终点 「0202」 为例：
#   正向 q1: 「0000」(0) -> 「1000」(1) -> 「1100」(2) -> 「1200」(3)
#   反向 q2: 「0202」(0) -> 「1202」(1) -> 「1201」(2) -> 「1200」(3)
#   状态 「1200」 在 m1 和 m2 中相遇，总步数 = 3 + 3 = 6。
# 【复杂度分析】
# 时间复杂度：O(b^d * d^2 + m * d)，双向扩展显著减少实际访问的状态数，其中 b = 10, d = 4。
# 空间复杂度：O(b^d * d + m * d)，用于存储双端队列、距离哈希表与死亡数字集合。
# ============================================================================

class Solution:
    def openLock(self, deadends: list[str], target: str) -> int:
        def next(s):
            res = []
            s = list(s)
            for i in range(4):
                c = s[i]
                s[i] = '9' if c == '0' else str(int(c) - 1)
                res.append(''.join(s))
                s[i] = '0' if c == '9' else str(int(c) + 1)
                res.append(''.join(s))
                s[i] = c
            return res

        # 将队列 q 向外扩展一层，并检测是否与对侧相遇
        def extend(m1, m2, q):
            for _ in range(len(q)):
                p = q.popleft()
                step = m1[p]
                for t in next(p):
                    if t in s or t in m1:
                        continue
                    # 命中另一方向的访问表，返回最短总步数
                    if t in m2:
                        return step + 1 + m2[t]
                    m1[t] = step + 1
                    q.append(t)
            return -1

        def bfs():
            m1, m2 = {"0000": 0}, {target: 0}
            q1, q2 = deque(['0000']), deque([target])
            while q1 and q2:
                # 优先扩展长度较小的队列以平衡搜索空间
                t = extend(m1, m2, q1) if len(q1) <= len(q2) else extend(m2, m1, q2)
                if t != -1:
                    return t
            return -1

        if target == '0000':
            return 0
        s = set(deadends)
        if '0000' in s:
            return -1
        return bfs()
