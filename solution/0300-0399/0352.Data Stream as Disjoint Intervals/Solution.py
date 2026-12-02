# ============================================================================
# 352. 将数据流变为多个不相交区间 - 方法一：有序映射维护区间
#
# 【算法思路】
# 使用有序映射（C++ map、Java TreeMap、Python SortedDict）以区间左端点为键维护所有互不相交且不相邻的有序区间 [start, end]。
# 每次插入新数字 val 时，在有序映射中定位小于等于 val 的最大左端点区间 l 与大于 val 的最小左端点区间 r，分四种情况处理：
# 1）l.end + 1 == val 且 r.start - 1 == val：val 恰好把左右两段连成一体，合并 l 与 r 并删除 r；
# 2）val <= l.end + 1：val 已被 l 覆盖或紧邻 l 右侧，将 l.end 更新为 max(val, l.end)；
# 3）val >= r.start - 1：val 紧邻 r 左侧（或覆盖），将 r.start 更新为 min(val, r.start)；
# 4）否则与左右区间均不相邻，新建单点区间 [val, val]。
#
# 【图示推演】
# 依次 addNum(1), addNum(3), addNum(7), addNum(2), addNum(6)：
#   add(1): 情况4 -> {[1,1]}
#   add(3): 情况4 -> {[1,1], [3,3]}
#   add(7): 情况4 -> {[1,1], [3,3], [7,7]}
#   add(2): l=[1,1], r=[3,3], 1+1==2 且 3-1==2 -> 情况1合并 -> {[1,3], [7,7]}
#   add(6): l=[1,3], r=[7,7], 6 == 7-1 -> 情况3向左扩展 r -> {[1,3], [6,7]}
#
# 【复杂度分析】
# 时间复杂度：addNum() 为 O(log n)，getIntervals() 为 O(n)，其中 n 为当前区间个数。
# 空间复杂度：O(n)，有序映射存储所有不相交区间。
# ============================================================================

class SummaryRanges:
    def __init__(self):
        self.mp = SortedDict()

    def addNum(self, val: int) -> None:
        n = len(self.mp)
        # 利用 SortedDict 的 bisect_right 找到右侧后继区间 ridx 与左侧前驱区间 lidx
        ridx = self.mp.bisect_right(val)
        lidx = n if ridx == 0 else ridx - 1
        keys = self.mp.keys()
        values = self.mp.values()
        # val 同时贴合左右两段端点，合并为一个连续区间并移除右段
        if (
            lidx != n
            and ridx != n
            and values[lidx][1] + 1 == val
            and values[ridx][0] - 1 == val
        ):
            self.mp[keys[lidx]][1] = self.mp[keys[ridx]][1]
            self.mp.pop(keys[ridx])
        # val 被左区间覆盖或恰好接在其右侧
        elif lidx != n and val <= values[lidx][1] + 1:
            self.mp[keys[lidx]][1] = max(val, self.mp[keys[lidx]][1])
        # val 恰好接在右区间左侧
        elif ridx != n and val >= values[ridx][0] - 1:
            self.mp[keys[ridx]][0] = min(val, self.mp[keys[ridx]][0])
        else:
            # 独立形成新区间 [val, val]
            self.mp[val] = [val, val]

    def getIntervals(self) -> list[list[int]]:
        return list(self.mp.values())


# # Your SummaryRanges object will be instantiated and called as such:
# # obj = SummaryRanges()
# # obj.addNum(val)
# # param_2 = obj.getIntervals()
