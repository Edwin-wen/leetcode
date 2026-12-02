# ============================================================================
# 1942. 最小未被占据椅子的编号 - 方法一：排序 + 双优先队列（小根堆）
#
# 【算法思路】
# 为每位朋友绑定原始编号后，按到达时间 arrival 升序排序。
# 维护两个小根堆：idle 存储当前所有空闲椅子编号（初始为 0..n-1），busy 存储 (离开时间 leaving, 椅子编号 chair)。
# 按到达顺序处理每位朋友：先将 busy 中所有 leaving <= arrival 的已离开朋友弹出并归还椅子到 idle，再从 idle 堆顶取出最小编号椅子分配给当前朋友，若为 targetFriend 则直接返回。
#
# 【图示推演】
# 以 times = [[1,4],[2,3],[4,6]], targetFriend = 1 为例：
#   初始 idle = {0, 1, 2}, busy = {}
#   朋友 0 (到达 1, 离开 4)：取椅子 0 → busy={(4,0)}, idle={1,2}
#   朋友 1 (到达 2, 离开 3)：busy 堆顶 4 > 2 无归还，取椅子 1 → 命中 targetFriend，返回 1。
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序与每张椅子的入堆/出堆操作均为 O(n log n)。
# 空间复杂度：O(n)，两个优先队列最多各存储 n 个元素。
# ============================================================================

class Solution:
    def smallestChair(self, times: list[list[int]], targetFriend: int) -> int:
        n = len(times)
        for i in range(n):
            times[i].append(i)
        # 按到达时间升序排序
        times.sort()
        idle = list(range(n))
        heapify(idle)
        busy = []
        for arrival, leaving, i in times:
            # 将离开时间 <= 当前到达时间的椅子全部归还 idle 堆
            while busy and busy[0][0] <= arrival:
                heappush(idle, heappop(busy)[1])
            # 弹出最小编号空闲椅子，若为目标朋友直接返回
            j = heappop(idle)
            if i == targetFriend:
                return j
            heappush(busy, (leaving, j))
