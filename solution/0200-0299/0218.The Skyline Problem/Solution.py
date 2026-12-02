# ============================================================================
# 218. 天际线问题 - 方法一：扫描线 + 大根堆（优先队列）
#
# 【算法思路】
# 天际线高度只会出现在建筑物的左边界或右边界横坐标处。收集所有建筑物的左右边界放入数组 lines 并升序排序，作为扫描线事件。
# 由于 buildings 默认已按左边界升序排列，维护单调指针 city：当扫描到位置 line 时，将左边界 <= line 的建筑加入大根堆（保存高度与右边界）。
# 先弹出堆顶所有右边界 <= line 的过期建筑（右侧开区间不包含 right），此时堆顶高度（堆空则为 0）即为该处的天际线高度；若与前一个关键点高度不同则输出。
#
# 【图示推演】
# 例：buildings = [[2,9,10], [3,7,15], [5,12,12]]
#   边界事件：[2, 3, 5, 7, 9, 12]
#   line=2:  入(10,9) -> 最高 10 -> 输出 [2,10]
#   line=3:  入(15,7) -> 最高 15 -> 输出 [3,15]
#   line=5:  入(12,12) -> 最高仍 15 (与上一点同高，合并跳过)
#   line=7:  (15,7) 过期弹出 -> 堆顶 (12,12) -> 输出 [7,12]
#   line=9:  最高仍 12 (跳过)；line=12: 全弹出 -> 最高 0 -> 输出 [12,0]
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序边界点及每座建筑至多入堆出堆一次。
# 空间复杂度：O(n)，存储边界线数组和优先队列。
#
# 【语言实现说明】
# Python PriorityQueue 为小根堆，通过存入负高度 -h 模拟大根堆，且先将所有 left <= line 的建筑入堆后再由弹出循环清理过期建筑。
# ============================================================================

from queue import PriorityQueue


class Solution:
    def getSkyline(self, buildings: list[list[int]]) -> list[list[int]]:
        skys, lines, pq = [], [], PriorityQueue()
        for build in buildings:
            lines.extend([build[0], build[1]])
        lines.sort()
        city, n = 0, len(buildings)
        for line in lines:
            # 将左边界已到达扫描线 line 的建筑按负高度压入小根堆（等价大根堆）
            while city < n and buildings[city][0] <= line:
                pq.put([-buildings[city][2], buildings[city][0], buildings[city][1]])
                city += 1
            # 弹出堆顶右边界不超过 line 的失效建筑
            while not pq.empty() and pq.queue[0][2] <= line:
                pq.get()
            high = 0
            if not pq.empty():
                high = -pq.queue[0][0]
            # 高度未发生变化时跳过，合并连续等高线段
            if len(skys) > 0 and skys[-1][1] == high:
                continue
            skys.append([line, high])
        return skys
