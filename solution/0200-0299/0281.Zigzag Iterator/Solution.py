# ============================================================================
# 281. 锯齿迭代器 - 方法一：循环指针与下标数组
#
# 【算法思路】
# 题目要求交替返回两个向量中的元素，并在其中一个向量耗尽后继续输出另一个向量的剩余元素。
# 维护向量列表 vectors、各向量的当前读取下标数组 indexes，以及当前轮到的向量编号 cur（共 size 个向量）。
# 调用 next() 时直接取出 vectors[cur][indexes[cur]]，将对应下标加 1，再按 cur = (cur + 1) % size 切换到下一向量；调用 hasNext() 时若当前向量已读完，则循环切换 cur 直到找到仍有剩余元素的向量或回到起点 start。
#
# 【图示推演】
# 示例：v1 = [1, 2], v2 = [3, 4, 5, 6], indexes = [0, 0], cur = 0
# hasNext() -> v1[0] 有效 -> next() 返回 1, indexes=[1, 0], cur=1
# hasNext() -> v2[0] 有效 -> next() 返回 3, indexes=[1, 1], cur=0
# hasNext() -> v1[1] 有效 -> next() 返回 2, indexes=[2, 1], cur=1
# hasNext() -> v2[1] 有效 -> next() 返回 4 -> ... -> v1 已满时自动跳过 v1 仅输出 5, 6
#
# 【复杂度分析】
# - 时间复杂度：初始化、next() 与 hasNext() 均为均摊 O(k)，本题 k = 2 即 O(1)。
# - 空间复杂度：O(k)，仅需存储 k 个向量引用与对应读取下标（若计入输入存储则为 O(1) 额外空间）。
# ============================================================================

class ZigzagIterator:
    def __init__(self, v1: list[int], v2: list[int]):
        self.cur = 0
        self.size = 2
        self.indexes = [0] * self.size
        self.vectors = [v1, v2]

    def next(self) -> int:
        # 从当前向量 cur 读取元素并将该向量的下标加 1
        vector = self.vectors[self.cur]
        index = self.indexes[self.cur]
        res = vector[index]
        self.indexes[self.cur] = index + 1
        # 将当前向量指针轮转到下一个向量
        self.cur = (self.cur + 1) % self.size
        return res

    def hasNext(self) -> bool:
        start = self.cur
        # 当前向量已读完时不断切换向量，直到找到可用向量或转回起点
        while self.indexes[self.cur] == len(self.vectors[self.cur]):
            self.cur = (self.cur + 1) % self.size
            # 回到初始位置 start 表示全部向量均已耗尽
            if self.cur == start:
                return False
        return True


# Your ZigzagIterator object will be instantiated and called as such:
# i, v = ZigzagIterator(v1, v2), []
# while i.hasNext(): v.append(i.next())
