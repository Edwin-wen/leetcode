# ============================================================================
# 3369. 设计数组统计跟踪器 - 方法一：队列 + 哈希表 + 有序结构
# 【题目描述】
# 设计一个数据结构来跟踪它其中的值，并回答一些有关其平均值、中位数和众数的询问。
#
# 实现 StatisticsTracker 类。
#
# - StatisticsTracker()：用空数组初始化 StatisticsTracker 对象。
#
# - void addNumber(int number)：将 number 添加到数据结构中。
#
# - void removeFirstAddedNumber()：从数据结构删除最早添加的数字。
#
# - int getMean()：返回数据结构中数字向下取整的 平均值。
#
# - int getMedian()：返回数据结构中数字的 中位数。
#
# - int getMode()：返回数据结构中数字的 众数。如果有多个众数，返回最小的那个。
#
# 注意：
#
# - 数组的 平均值 是所有值的和除以数组中值的数量。
#
# - 数组的 中位数 是在非递减顺序排序后数组的中间元素。如果中位数有两个选择，则取两个值中较大的一个。
#
# - 数组的 众数 是数组中出现次数最多的元素。
#
# 示例 1：
#
# 输入：
#
# ["StatisticsTracker", "addNumber", "addNumber", "addNumber", "addNumber", "getMean", "getMedian", "getMode", "removeFirstAddedNumber", "getMode"]
#
# [[], [4], [4], [2], [3], [], [], [], [], []]
#
# 输出：
#
# [null, null, null, null, null, 3, 4, 4, null, 2]
#
# 解释：
#
# StatisticsTracker statisticsTracker = new StatisticsTracker();
#
# statisticsTracker.addNumber(4); // 现在数据结构中有 [4]
#
# statisticsTracker.addNumber(4); // 现在数据结构中有 [4, 4]
#
# statisticsTracker.addNumber(2); // 现在数据结构中有 [4, 4, 2]
#
# statisticsTracker.addNumber(3); // 现在数据结构中有 [4, 4, 2, 3]
#
# statisticsTracker.getMean(); // return 3
#
# statisticsTracker.getMedian(); // return 4
#
# statisticsTracker.getMode(); // return 4
#
# statisticsTracker.removeFirstAddedNumber(); // 现在数据结构中有 [4, 2, 3]
#
# statisticsTracker.getMode(); // return 2
#
# 示例 2：
#
# 输入：
#
# ["StatisticsTracker", "addNumber", "addNumber", "getMean", "removeFirstAddedNumber", "addNumber", "addNumber", "removeFirstAddedNumber", "getMedian", "addNumber", "getMode"]
#
# [[], [9], [5], [], [], [5], [6], [], [], [8], []]
#
# 输出：
#
# [null, null, null, 7, null, null, null, null, 6, null, 5]
#
# 解释：
#
# StatisticsTracker statisticsTracker = new StatisticsTracker();
#
# statisticsTracker.addNumber(9); // 现在数据结构中有 [9]
#
# statisticsTracker.addNumber(5); // 现在数据结构中有 [9, 5]
#
# statisticsTracker.getMean(); // return 7
#
# statisticsTracker.removeFirstAddedNumber(); // 现在数据结构中有 [5]
#
# statisticsTracker.addNumber(5); // 现在数据结构中有 [5, 5]
#
# statisticsTracker.addNumber(6); // 现在数据结构中有 [5, 5, 6]
#
# statisticsTracker.removeFirstAddedNumber(); // 现在数据结构中有 [5, 6]
#
# statisticsTracker.getMedian(); // return 6
#
# statisticsTracker.addNumber(8); // 现在数据结构中有 [5, 6, 8]
#
# statisticsTracker.getMode(); // return 5
#
# 提示：
#
# - 1 <= number <= 10^9
#
# - addNumber，removeFirstAddedNumber，getMean，getMedian 和 getMode 的总调用次数最多为 10^5。
#
# - removeFirstAddedNumber，getMean，getMedian 和 getMode 只会在数据结构中至少有一个元素时被调用。
#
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
