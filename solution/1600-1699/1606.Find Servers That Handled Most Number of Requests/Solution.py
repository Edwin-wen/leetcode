# ============================================================================
# 1606. 找到处理最多请求的服务器 - 方法一：有序集合 + 优先队列
#
# 【算法思路】
# 使用有序集合 free 维护当前所有空闲服务器的编号，使用小根堆（优先队列）busy 维护正在处理任务的 (结束时间, 服务器编号)，使用数组 cnt 统计每台服务器处理的请求数。
# 当第 i 个请求在时刻 start = arrival[i] 到达时，先将 busy 中所有结束时间 <= start 的任务弹出，把对应服务器重新放回 free 中。
# 若 free 为空则丢弃该请求；否则在 free 中二分查找 >= (i % k) 的最小编号，若不存在则环绕取 free 中最小编号。分配后更新 cnt、busy 与 free，最终返回 cnt 达到最大值的所有服务器编号。
#
# 【图示推演】
# 以 k = 3, arrival = [1, 2, 3, 4, 5], load = [5, 2, 3, 3, 3] 为例：
#   i=0 (t=1): free={0,1,2} -> 选 0 (end=6), busy=[(6,0)], cnt=[1,0,0]
#   i=1 (t=2): free={1,2}   -> 选 1 (end=4), busy=[(4,1),(6,0)], cnt=[1,1,0]
#   i=2 (t=3): free={2}     -> 选 2 (end=6), busy=[(4,1),(6,0),(6,2)], cnt=[1,1,1]
#   i=3 (t=4): 释放 1 -> free={1} -> 选 1 (end=7), cnt=[1,2,1]
#   i=4 (t=5): free={} 丢弃。最终最大次数为 2，返回 [1]。
#
# 【复杂度分析】
# 时间复杂度：O((n + k) log k)，每个请求至多入堆出堆及在有序集合中增删查各一次。
# 空间复杂度：O(k)，有序集合、优先队列和计数数组大小均不超过 k。
# ============================================================================

class Solution:
    def busiestServers(self, k: int, arrival: list[int], load: list[int]) -> list[int]:
        free = SortedList(range(k))
        busy = []
        cnt = [0] * k
        for i, (start, t) in enumerate(zip(arrival, load)):
            # 弹出所有已完成的任务，将对应服务器归还空闲有序列表
            while busy and busy[0][0] <= start:
                free.add(busy[0][1])
                heappop(busy)
            if not free:
                continue
            # 二分查找 >= i%k 的首个空闲服务器，越界则环绕取第 0 个
            j = free.bisect_left(i % k)
            if j == len(free):
                j = 0
            server = free[j]
            cnt[server] += 1
            # 将新任务的 (结束时间, 服务器编号) 压入小根堆并移出空闲列表
            heappush(busy, (start + t, server))
            free.remove(server)

        mx = max(cnt)
        return [i for i, v in enumerate(cnt) if v == mx]
