# ============================================================================
# 2034. 股票价格波动 - 方法一：哈希表 + 有序集合
#
# 【算法思路】
# 使用哈希表 d 记录每个时间戳 timestamp 对应的最新价格，变量 last 维护出现过的最大时间戳，有序多重集合（或红黑树/TreeMap）ls 维护当前所有有效价格。
# update(timestamp, price) 时，若 timestamp 已存在则先从 ls 中移除其旧价格，再写入新价格并更新 last = max(last, timestamp)。
# current() 直接返回 d[last]；maximum() 与 minimum() 直接取 ls 的最大值与最小值。
#
# 【图示推演】
# 操作序列：update(1,10), update(2,5), update(1,3)：
#   (1,10) -> d={1:10}, ls=[10], last=1
#   (2,5)  -> d={1:10, 2:5}, ls=[5,10], last=2 (current=5, max=10)
#   (1,3)  -> 删旧价10, 插新价3 -> ls=[3,5] (max=5, min=3)
#
# 【复杂度分析】
# 时间复杂度：update 为 O(log n)，current 为 O(1)，maximum/minimum 为 O(1) 或 O(log n)。
# 空间复杂度：O(n)，其中 n 为 update 次数。
# ============================================================================

class StockPrice:
    def __init__(self):
        self.d = {}
        self.ls = SortedList()
        self.last = 0

    def update(self, timestamp: int, price: int) -> None:
        if timestamp in self.d:
            # 若时间戳已存在，先从有序列表 ls 中移除旧价格
            self.ls.remove(self.d[timestamp])
        self.d[timestamp] = price
        self.ls.add(price)
        # 维护最大时间戳 last 以便 O(1) 查询最新价
        self.last = max(self.last, timestamp)

    def current(self) -> int:
        return self.d[self.last]

    def maximum(self) -> int:
        # 有序列表末尾与开头分别为最高价和最低价
        return self.ls[-1]

    def minimum(self) -> int:
        return self.ls[0]


# Your StockPrice object will be instantiated and called as such:
# obj = StockPrice()
# obj.update(timestamp,price)
# param_2 = obj.current()
# param_3 = obj.maximum()
# param_4 = obj.minimum()
