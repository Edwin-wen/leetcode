# ============================================================================
# 2102. 序列顺序查询 - 方法一：有序集合（顺序统计树）
#
# 【算法思路】
# 1. 景点排序规则为「评分高者优先，同分名字字典序小者优先」，将 (-score, name) 作为排序键即可直接按升序排列，从好到坏依次存放。
# 2. 使用支持按排名（下标）O(log n) 查询的有序集合（C++ pb_ds 红黑树 / Python SortedList）维护所有已添加景点，并用计数器 i 记录当前查询次数（初始 -1）。
# 3. add 时插入 (-score, name)；get 时先将 i 自增 1，再直接返回有序集合中第 i 个元素的景点名。
#
# 【图示推演】
# add(「bradford」, 2) -> [(-2, 「bradford」)]
# add(「branford」, 3) -> [(-3, 「branford」), (-2, 「bradford」)]
# get() (i=0) -> 「branford」
# add(「alps」, 2)     -> [(-3, 「branford」), (-2, 「alps」), (-2, 「bradford」)]
# get() (i=1) -> 「alps」
#
# 【复杂度分析】
# 时间复杂度：单次 add 与 get 均为 O(log n)，其中 n 为已添加景点数。
# 空间复杂度：O(n)，有序集合存储全部已添加景点。
# ============================================================================

class SORTracker:
    def __init__(self):
        # SortedList 维护按 (-score, name) 升序排列的景点列表
        self.sl = SortedList()
        self.i = -1

    def add(self, name: str, score: int) -> None:
        # 评分取负插入，保证最好景点排在最前
        self.sl.add((-score, name))

    def get(self) -> str:
        self.i += 1
        # 查询下标递增并直接返回第 i 好的景点名称
        return self.sl[self.i][1]


# Your SORTracker object will be instantiated and called as such:
# obj = SORTracker()
# obj.add(name,score)
# param_2 = obj.get()
