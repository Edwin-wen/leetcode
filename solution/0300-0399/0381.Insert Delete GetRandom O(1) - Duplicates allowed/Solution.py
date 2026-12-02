# ============================================================================
# 381. O(1) 时间插入、删除和获取随机元素 - 允许重复 - 方法一：哈希表（映射下标集合）+ 动态数组
#
# 【算法思路】
# 与第 380 题相比，本题允许同一数值多次出现。因此用动态数组 l 顺序存储所有元素（允许重复），
# 并用哈希表 m 将每个数值 val 映射到它在 l 中所有出现位置的下标集合（Set<Integer>）。
# 1）insert(val)：将当前数组长度 l.size() 加入 m[val] 的下标集合，再将 val 追加到 l 末尾；若插入后集合大小为 1，说明此前不含 val，返回 true。
# 2）remove(val)：若 val 不在 m 中返回 false；否则从 m[val] 中任取一个下标 idx，用 l 末尾元素覆盖 l[idx]，
#    从 m[val] 移除 idx，并更新末尾元素在 m 中的下标集合（移除 lastIdx；若 idx < lastIdx 再补入 idx）；最后弹出 l 末尾，若 m[val] 变空则删除该键。
# 3）getRandom()：在数组 l 上等概率随机抽取一个下标，重复元素占多个下标，被抽中的概率自然与频次成正比。
#
# 【图示推演】
# 操作：insert(1), insert(1), insert(2), remove(1)：
#   三次 insert 后：l = [1, 1, 2], m = {1:{0,1}, 2:{2}}
#   remove(1)：从 m[1] 取 idx=0，lastIdx=2（末尾值 2）
#     l[0] = 2 -> l = [2, 1, 2]；m[1].remove(0) -> {1}
#     m[2].remove(2), 因 0 < 2 故 m[2].add(0) -> m[2]={0}
#     弹出 l 末尾 -> l = [2, 1], m = {1:{1}, 2:{0}}。
#
# 【复杂度分析】
# 时间复杂度：insert、remove、getRandom 均为均摊 O(1)；空间复杂度：O(n)，其中 n 为集合中元素总个数。
# ============================================================================

import random


class RandomizedCollection:
    def __init__(self):
        """
        Initialize your data structure here.
        """
        self.m = {}
        self.l = []

    def insert(self, val: int) -> bool:
        """
        Inserts a value to the collection. Returns true if the collection did not already contain the specified element.
        """
        # 获取或新建 val 的下标集合，登记新插入位置 len(self.l)
        idx_set = self.m.get(val, set())
        idx_set.add(len(self.l))
        self.m[val] = idx_set
        self.l.append(val)
        return len(idx_set) == 1

    def remove(self, val: int) -> bool:
        """
        Removes a value from the collection. Returns true if the collection contained the specified element.
        """
        if val not in self.m:
            return False
        idx_set = self.m[val]
        # 从 val 的下标集合中取出一个待删位置 idx
        idx = next(iter(idx_set))
        last_idx = len(self.l) - 1
        self.l[idx] = self.l[last_idx]
        idx_set.remove(idx)

        # 同步维护原末尾元素下标集合（删除 last_idx；若 idx < last_idx 则补入 idx）
        last_idx_set = self.m[self.l[last_idx]]
        if last_idx in last_idx_set:
            last_idx_set.remove(last_idx)
        if idx < last_idx:
            last_idx_set.add(idx)
        # 若该值已无剩余下标，将其从字典中清理
        if not idx_set:
            self.m.pop(val)
        self.l.pop()
        return True

    def getRandom(self) -> int:
        """
        Get a random element from the collection.
        """
        return -1 if len(self.l) == 0 else random.choice(self.l)


# Your RandomizedCollection object will be instantiated and called as such:
# obj = RandomizedCollection()
# param_1 = obj.insert(val)
# param_2 = obj.remove(val)
# param_3 = obj.getRandom()
