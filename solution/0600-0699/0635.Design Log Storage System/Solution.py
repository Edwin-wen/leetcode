# ============================================================================
# 635. 设计日志存储系统 - 方法一：字符串比较
#
# 【算法思路】
# 日志时间戳固定为 YYYY:MM:DD:HH:MM:SS（共 19 位定长、补零对齐），其字典序与时间先后顺序完全一致。
# 预先将各时间粒度映射到对应的前缀截断长度（Year->4, Month->7, Day->10, Hour->13, Minute->16, Second->19）。put 直接追加记录；retrieve 时只需按粒度截取 start、end 及每条日志的前缀，判断 start[:i] <= ts[:i] <= end[:i] 即可。
#
# 【图示推演】
# 日志: id=1 「2017:01:01:23:59:59」, id=2 「2017:01:02:00:00:00」
# retrieve(「2017:01:01:00:00:00」, 「2017:01:01:23:59:59」, 「Day」):
#   granularity=「Day」 -> 截断长度 i = 10
#   区间前缀: [「2017:01:01」, 「2017:01:01」]
#   id=1 前缀 「2017:01:01」 命中; id=2 前缀 「2017:01:02」 越界 => 返回 [1]
#
# 【复杂度分析】
# 时间复杂度：put 为 O(1)，retrieve 为 O(n)；空间复杂度 O(n)，其中 n 为日志条数。
# ============================================================================

class LogSystem:
    def __init__(self):
        self.logs = []
        # 映射每种时间粒度到时间戳字符串的切片长度
        self.d = {
            "Year": 4,
            "Month": 7,
            "Day": 10,
            "Hour": 13,
            "Minute": 16,
            "Second": 19,
        }

    def put(self, id: int, timestamp: str) -> None:
        # 将 (id, timestamp) 元组存入日志列表
        self.logs.append((id, timestamp))

    def retrieve(self, start: str, end: str, granularity: str) -> list[int]:
        i = self.d[granularity]
        # 按粒度切片后直接做链式字符串字典序比较筛选
        return [id for id, ts in self.logs if start[:i] <= ts[:i] <= end[:i]]


# Your LogSystem object will be instantiated and called as such:
# obj = LogSystem()
# obj.put(id,timestamp)
# param_2 = obj.retrieve(start,end,granularity)
