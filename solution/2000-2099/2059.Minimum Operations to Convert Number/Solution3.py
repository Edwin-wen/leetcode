# ============================================================================
# 2059. 转化数字的最小运算数 - 方法三：双向 BFS
# 【算法思路】
# 加、减、异或三种运算互为可逆操作，因此可从 start 和 goal 两端同时执行分层 BFS，分别用哈希表 m1、m2 记录两端到达各状态的步数。
# 每轮优先扩展队列较短的一侧以控制搜索树规模；若扩展出的状态 y 已在另一侧哈希表中出现，则两端相遇，直接返回 step + 1 + m2[y]；否则仅将落在 [0, 1000] 内的未访问状态入队。
# 【图示推演】
# 示例：nums = [2, 4, 12], start = 2, goal = 12
#   初始：m1={2:0}, q1=[2]；m2={12:0}, q2=[12]
#   扩展 q1：2+12=14 入队，m1[14]=1
#   扩展 q2：12+2=14 命中 m1[14]=1 -> 返回 0 + 1 + 1 = 2。
# 【复杂度分析】
# 时间复杂度：O(M * n)，双向扩展在平均情况下显著减少实际访问的状态数。
# 空间复杂度：O(M + n)，用于存储双向队列与距离哈希表。
# ============================================================================

class Solution:
    def minimumOperations(self, nums: list[int], start: int, goal: int) -> int:
        def next(x):
            res = []
            for num in nums:
                res.append(x + num)
                res.append(x - num)
                res.append(x ^ num)
            return res

        def extend(m1, m2, q):
            for _ in range(len(q)):
                x = q.popleft()
                step = m1[x]
                for y in next(x):
                    if y in m1:
                        continue
                    # 状态 y 在另一侧距离表中存在，双向相遇并返回总步数
                    if y in m2:
                        return step + 1 + m2[y]
                    # 仅将 [0, 1000] 范围内的中间状态入队
                    if 0 <= y <= 1000:
                        m1[y] = step + 1
                        q.append(y)
            return -1

        m1, m2 = {start: 0}, {goal: 0}
        q1, q2 = deque([start]), deque([goal])
        while q1 and q2:
            # 每次选择较短队列进行单层扩展
            t = extend(m1, m2, q1) if len(q1) <= len(q2) else extend(m2, m1, q2)
            if t != -1:
                return t
        return -1
