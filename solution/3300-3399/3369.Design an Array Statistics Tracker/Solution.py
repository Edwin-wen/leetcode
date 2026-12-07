# ============================================================================
# 3369. 设计数组统计跟踪器 - 方法一：队列 + 哈希表 + 有序结构
# 【算法思路】
# 使用先进先出队列 q 维护元素添加顺序以支持 O(1) 删除最早元素，同时用总和 s 支持 O(1) 计算均值，用哈希表 cnt 统计每个数的出现频次。
# 用有序结构维护所有元素以支持 O(1) 或 O(log n) 查询中位数（偶数个时取较大者），再用按 (-频次, 数值) 排序的有序集合维护众数，每次频次变化时先删旧二元组再插新二元组。
# 【图示推演】
# 操作序列: add(4), add(4), add(2), add(3)
# 队列 q: [4, 4, 2, 3], 总和 s=13 -> getMean() = 13 / 4 = 3
# 有序元素: [2, 3, 4, 4] -> getMedian() 取索引 4/2=2 -> 4
# 频次有序集: [(-2, 4), (-1, 2), (-1, 3)] -> getMode() = 4
# removeFirst() 移除 4 -> 频次集变为 [(-1, 2), (-1, 3), (-1, 4)] -> getMode() = 2
# 【复杂度分析】
# 时间复杂度：addNumber / removeFirstAddedNumber 为 O(log n)，getMean / getMedian / getMode 为 O(1)。空间复杂度：O(n)。
# ============================================================================

class StatisticsTracker:
    def __init__(self):
        self.q = deque()
        self.s = 0
        self.cnt = defaultdict(int)
        # sl 维护有序元素以支持下标取中位数，sl2 按 (-频次, 数值) 维护众数
        self.sl = SortedList()
        self.sl2 = SortedList(key=lambda x: (-x[1], x[0]))

    def addNumber(self, number: int) -> None:
        self.q.append(number)
        self.sl.add(number)
        # 先删除旧频次二元组，递增计数后再插入新二元组
        self.sl2.discard((number, self.cnt[number]))
        self.cnt[number] += 1
        self.sl2.add((number, self.cnt[number]))
        self.s += number

    def removeFirstAddedNumber(self) -> None:
        number = self.q.popleft()
        self.sl.remove(number)
        self.sl2.discard((number, self.cnt[number]))
        self.cnt[number] -= 1
        self.sl2.add((number, self.cnt[number]))
        self.s -= number

    def getMean(self) -> int:
        return self.s // len(self.q)

    def getMedian(self) -> int:
        # 偶数个时取靠右中位数，直接访问下标 len(q) // 2
        return self.sl[len(self.q) // 2]

    def getMode(self) -> int:
        return self.sl2[0][0]


# Your StatisticsTracker object will be instantiated and called as such:
# obj = StatisticsTracker()
# obj.addNumber(number)
# obj.removeFirstAddedNumber()
# param_3 = obj.getMean()
# param_4 = obj.getMedian()
# param_5 = obj.getMode()
