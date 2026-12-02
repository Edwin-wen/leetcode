# ============================================================================
# 981. 基于时间的键值存储 - 方法一：哈希表 + 二分查找 / 有序映射
#
# 【算法思路】
# 题目保证每次 set 操作的时间戳严格递增，因此同一个 key 对应的 (timestamp, value) 历史记录列表天然按时间戳升序排列。
# set(key, value, timestamp)：直接以 O(1) 均摊时间将 (timestamp, value) 追加到 ktv[key] 末尾。
# get(key, timestamp)：在 ktv[key] 中二分查找最后一个时间戳 <= timestamp 的记录（等价于查找第一个时间戳 > timestamp 的上界位置 i，取其前驱 i - 1）；若 i == 0 或 key 不存在则返回空串。
#
# 【图示推演】
# 操作序列：set(foo, bar, 1) -> get(foo, 1) -> get(foo, 3) -> set(foo, bar2, 4) -> get(foo, 4)：
#   set(foo, bar, 1):   ktv[foo] = [(1, bar)]
#   get(foo, 1):        upper_bound(>1) 下标 i=1 -> 取 i-1=(1, bar) -> 返回 bar
#   get(foo, 3):        upper_bound(>3) 下标 i=1 -> 取 i-1=(1, bar) -> 返回 bar
#   set(foo, bar2, 4):  ktv[foo] = [(1, bar), (4, bar2)]
#   get(foo, 4):        upper_bound(>4) 下标 i=2 -> 取 i-1=(4, bar2) -> 返回 bar2。
#
# 【复杂度分析】
# set 时间复杂度 O(1)（使用有序树映射则为 O(log n)）；get 时间复杂度 O(log n)；总空间复杂度 O(n)，n 为 set 调用次数。
# ============================================================================

class TimeMap:
    def __init__(self):
        self.ktv = defaultdict(list)

    def set(self, key: str, value: str, timestamp: int) -> None:
        # 利用时间戳严格递增性质直接追加二元组
        self.ktv[key].append((timestamp, value))

    def get(self, key: str, timestamp: int) -> str:
        if key not in self.ktv:
            return ''
        tv = self.ktv[key]
        # 用 chr(127) 作为最大可打印 ASCII 哨兵值，使 bisect_right 越过所有同时间戳项
        i = bisect_right(tv, (timestamp, chr(127)))
        # 若上界索引 i > 0 则取前一个元素的值，否则返回空串
        return tv[i - 1][1] if i else ''


# Your TimeMap object will be instantiated and called as such:
# obj = TimeMap()
# obj.set(key,value,timestamp)
# param_2 = obj.get(key,timestamp)
