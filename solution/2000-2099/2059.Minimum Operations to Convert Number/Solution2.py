# ============================================================================
# 2059. 转化数字的最小运算数 - 方法二：BFS（分层）
# 【算法思路】
# 与方法一相同，有效中间状态限于 [0, 1000]，但改为按层进行 BFS：每进入新一轮外层循环即令步数 ans 加 1，一次性弹出当前层的所有节点进行扩展。
# 队列中仅需存储节点值 x 而无需携带步数，辅助函数 next(x) 统一生成 x+num、x-num、x^num 所有后继状态。
# 【图示推演】
# 示例：nums = [2, 4, 12], start = 2, goal = 12
#   ans=1（第 1 层）：弹出 2 -> 生成 14 等入队
#   ans=2（第 2 层）：弹出 14 -> 生成 14-2=12 == goal -> 返回 2。
#   若队列清空仍未命中 goal，返回 -1。
# 【复杂度分析】
# 时间复杂度：O(M * n)，其中 M = 1001，n 为 nums 长度。
# 空间复杂度：O(M + n)，用于访问标记、队列及单次后继列表。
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

        q = deque([start])
        vis = {start}
        ans = 0
        while q:
            # 分层 BFS，每进入新一轮循环步数加 1
            ans += 1
            for _ in range(len(q)):
                x = q.popleft()
                for y in next(x):
                    # 命中 goal 立即返回步数 ans
                    if y == goal:
                        return ans
                    # 仅将 [0, 1000] 内的未访问状态加入下一层
                    if 0 <= y <= 1000 and y not in vis:
                        vis.add(y)
                        q.append(y)
        return -1
