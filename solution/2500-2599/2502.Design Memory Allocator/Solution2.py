# ============================================================================
# 2502. 设计内存分配器 - 方法二：有序集合 + 哈希表
# 【算法思路】
# 使用有序集合/红黑树（如 TreeMap / map / SortedList）仅维护所有已占用的区间 [start, end]，并在首尾各加入哨兵区间 [-1, -1] 和 [n, n] 以统一边界处理。
# 同时用哈希表 d 记录每个 mID 对应的所有已分配区间起点（或区间对）。
# allocate(size, mID) 时按顺序遍历相邻占用区间之间的空闲间隙 [s, e]，找到第一个长度 e - s + 1 >= size 的空隙，插入新占用区间 [s, s + size - 1] 并登记到 d[mID]；freeMemory(mID) 时直接从 d[mID] 取出所有区间并从有序集合中删除，累加释放长度。
# 【图示推演】
# 初始有序集合: {[-1,-1], [10,10]}
# allocate(3, 1): 间隙 [0, 9] 长度 10 >= 3 -> 插入 [0, 2], 集合 {[-1,-1], [0,2], [10,10]}
# freeMemory(1):  按 d[1] 删除 [0, 2]，释放长度 2-0+1 = 3。
# 【复杂度分析】
# 时间复杂度：allocate 最坏 O(k)（k 为当前已占用块数），freeMemory 均摊 O(log k) 每块，总时间复杂度优于直接按单元扫描。
# 空间复杂度：O(q)，有序集合与哈希表仅存储已分配的区间。
# ============================================================================

class Allocator:
    def __init__(self, n: int):
        # 有序列表初始化首尾哨兵区间 (-1,-1) 和 (n,n)
        self.sl = SortedList([(-1, -1), (n, n)])
        self.d = defaultdict(list)

    def allocate(self, size: int, mID: int) -> int:
        for (_, s), (e, _) in pairwise(self.sl):
            s, e = s + 1, e - 1
            # 遍历相邻占用块间的空隙 [s, e]，首次适配分配区间
            if e - s + 1 >= size:
                self.sl.add((s, s + size - 1))
                self.d[mID].append((s, s + size - 1))
                return s
        return -1

    def freeMemory(self, mID: int) -> int:
        ans = 0
        for block in self.d[mID]:
            # 从有序列表中移除该 mID 的全部区间并累加释放单元数
            self.sl.remove(block)
            ans += block[1] - block[0] + 1
        del self.d[mID]
        return ans


# Your Allocator object will be instantiated and called as such:
# obj = Allocator(n)
# param_1 = obj.allocate(size,mID)
# param_2 = obj.freeMemory(mID)
