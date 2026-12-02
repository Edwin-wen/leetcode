# ============================================================================
# 2502. 设计内存分配器 - 方法一：数组直接模拟
# 【算法思路】
# 使用长度为 n 的整型数组 m 模拟内存空间，0 表示空闲，正整数表示占用的 mID。
# allocate(size, mID)：从左到右扫描数组并累计连续空闲单元个数 cnt，遇到已占用单元则重置 cnt = 0；一旦 cnt == size，说明找到最左侧合法区间 [i - size + 1, i]，将其全部填充为 mID 并返回起始下标。
# freeMemory(mID)：遍历数组，将所有等于 mID 的位置清零并统计释放的单元总数。
# 【图示推演】
# n = 10, 初始 m = [0,0,0,0,0,0,0,0,0,0]
# allocate(1,1)->0, allocate(1,2)->1, allocate(1,3)->2 => m=[1,2,3,0,0,0,0,0,0,0]
# freeMemory(2)->1                                     => m=[1,0,3,0,0,0,0,0,0,0]
# allocate(3,4)->3 (最左连续3个0为[3..5])              => m=[1,0,3,4,4,4,0,0,0,0]
# 【复杂度分析】
# 时间复杂度：单次 allocate 与 freeMemory 均为 O(n)，q 次操作总时间复杂度 O(nq)。
# 空间复杂度：O(n)，内存数组占用 O(n) 空间。
# ============================================================================

class Allocator:
    def __init__(self, n: int):
        self.m = [0] * n

    def allocate(self, size: int, mID: int) -> int:
        cnt = 0
        for i, v in enumerate(self.m):
            # 当前单元已占用，重置连续空闲长度 cnt
            if v:
                cnt = 0
            else:
                cnt += 1
                if cnt == size:
                    # 找到最左侧连续 size 个空闲单元，批量赋值为 mID
                    self.m[i - size + 1 : i + 1] = [mID] * size
                    return i - size + 1
        return -1

    def freeMemory(self, mID: int) -> int:
        ans = 0
        for i, v in enumerate(self.m):
            # 释放所有属于 mID 的单元并统计数量
            if v == mID:
                self.m[i] = 0
                ans += 1
        return ans


# Your Allocator object will be instantiated and called as such:
# obj = Allocator(n)
# param_1 = obj.allocate(size,mID)
# param_2 = obj.freeMemory(mID)
