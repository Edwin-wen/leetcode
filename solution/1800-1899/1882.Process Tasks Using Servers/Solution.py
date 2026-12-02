# ============================================================================
# 1882. 使用服务器处理任务 - 方法一：双优先队列（小根堆）模拟
#
# 【算法思路】
# 维护两个小根堆：空闲堆 idle 按 (权重, 下标) 排序，忙碌堆 busy 按 (恢复空闲时刻, 权重, 下标) 排序。初始时所有服务器均在 idle 中。
# 按时间 j = 0, 1, ..., m-1 依次处理第 j 项任务：先把 busy 中所有恢复时刻 <= j 的服务器弹出并放回 idle。
# 若 idle 非空，取出最优空闲服务器处理任务，其新恢复时刻为 j + tasks[j]；若 idle 为空，则从 busy 取出最早恢复的服务器，紧接着处理该任务，其新恢复时刻为原恢复时刻 + tasks[j]。
#
# 【图示推演】
# 示例: servers = [3, 3, 2], tasks = [1, 2, 3]
# 初始 idle = [(2,2), (3,0), (3,1)], busy = []
# j=0 (t=1): 选 idle 堆顶 (2,2) -> ans[0]=2, busy=[(1,2,2)]
# j=1 (t=2): busy 堆顶 1<=1 归还 idle -> 选 (2,2) -> ans[1]=2, busy=[(3,2,2)]
# j=2 (t=3): busy 堆顶 3>2 无归还 -> 选 idle 堆顶 (3,0) -> ans[2]=0, busy=[(3,2,2),(5,3,0)]
#
# 【复杂度分析】
# - 时间复杂度：O((n + m) log n)，其中 n 为服务器数，m 为任务数。
# - 空间复杂度：O(n)，两个堆中总共始终保存 n 台服务器。
# ============================================================================

class Solution:
    def assignTasks(self, servers: list[int], tasks: list[int]) -> list[int]:
        idle = [(x, i) for i, x in enumerate(servers)]
        heapify(idle)
        busy = []
        ans = []
        for j, t in enumerate(tasks):
            # 将恢复时间 <= j 的服务器从忙碌堆移回空闲堆
            while busy and busy[0][0] <= j:
                _, s, i = heappop(busy)
                heappush(idle, (s, i))
            # 有空闲服务器则取堆顶分配，结束时间为 j + t
            if idle:
                s, i = heappop(idle)
                heappush(busy, (j + t, s, i))
            else:
                # 无空闲服务器则取最早结束者，结束时间顺延为 w + t
                w, s, i = heappop(busy)
                heappush(busy, (w + t, s, i))
            ans.append(i)
        return ans
