# ============================================================================
# 2349. 设计数字容器系统 - 方法一：哈希表 + 有序集合
#
# 【算法思路】
# 维护两个映射：哈希表 d 记录「下标 -> 当前数字」，哈希表 g 记录「数字 -> 该数字所有下标组成的有序集合」。
# 执行 change(index, number) 时，若 index 原先已有数字 oldNumber，先从 g[oldNumber] 中删除 index，再更新 d[index] = number 并将 index 插入 g[number]；执行 find(number) 时直接取 g[number] 的最小元素即可。
#
# 【图示推演】
# 操作序列：change(2, 10) -> change(1, 10) -> find(10) -> change(1, 20) -> find(10)
# 1. change(2,10), change(1,10): d={2:10, 1:10}, g[10]={1, 2}
# 2. find(10): 取 g[10] 首元 -> 返回 1
# 3. change(1,20): 从 g[10] 删除 1，d[1]=20，加入 g[20]={1} -> g[10]={2}
# 4. find(10): 取 g[10] 首元 -> 返回 2
#
# 【复杂度分析】
# 时间复杂度：change 为 O(log n)，find 为 O(1)（或 O(log n) 取决于有序集合实现）。
# 空间复杂度：O(n)，其中 n 为插入过的下标数量。
# ============================================================================

class NumberContainers:
    def __init__(self):
        self.d = {}
        self.g = defaultdict(SortedSet)

    def change(self, index: int, number: int) -> None:
        if index in self.d:
            old_number = self.d[index]
            # 下标已有旧数字时，先从旧数字的有序集合中移除
            self.g[old_number].remove(index)
        self.d[index] = number
        # 将下标加入新数字对应的有序集合
        self.g[number].add(index)

    def find(self, number: int) -> int:
        ids = self.g[number]
        # 取有序集合首个元素即最小下标
        return ids[0] if ids else -1


# Your NumberContainers object will be instantiated and called as such:
# obj = NumberContainers()
# obj.change(index,number)
# param_2 = obj.find(number)
