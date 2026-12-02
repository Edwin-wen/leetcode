# ============================================================================
# 1825. 求出 MK 平均值 - 方法一：三有序集合 + 队列
#
# 【算法思路】
# 维护一个长度不超过 m 的队列 q 记录窗口内元素顺序，以及三个有序集合 lo、mid、hi：
# lo 维护最小的 k 个元素，hi 维护最大的 k 个元素，mid 维护中间 m - 2k 个元素并用 s 实时记录 mid 的元素和。
# 每次 addElement 先按值插入对应集合并入队；若队列长度超过 m 则弹出队首并从所属集合删除；
# 最后通过四组 while 循环在 lo/hi 与 mid 之间搬移极值元素，使 lo 与 hi 大小重新恢复为 k。查询直接返回 s / (m - 2k)。
#
# 【图示推演】
# 示例: m = 3, k = 1
#   加入 3, 1, 10 -> 平衡后 lo={1}, mid={3}(s=3), hi={10} -> MKAverage = 3
#   加入 5, 弹出 3 -> 平衡后 lo={1}, mid={5}(s=5), hi={10} -> MKAverage = 5。
#
# 【复杂度分析】
# 时间复杂度：addElement 为 O(log m)，calculateMKAverage 为 O(1)。
# 空间复杂度：O(m)，队列与三个有序集合共存储 m 个元素。
# ============================================================================

class MKAverage:
    def __init__(self, m: int, k: int):
        self.m = m
        self.k = k
        self.s = 0
        self.q = deque()
        self.lo = SortedList()
        self.mid = SortedList()
        self.hi = SortedList()

    def addElement(self, num: int) -> None:
        # 按值域将新元素插入对应有序列表并维护中间和 s
        if not self.lo or num <= self.lo[-1]:
            self.lo.add(num)
        elif not self.hi or num >= self.hi[0]:
            self.hi.add(num)
        else:
            self.mid.add(num)
            self.s += num
        self.q.append(num)
        # 窗口超长时弹出队首元素并从所属有序列表中移除
        if len(self.q) > self.m:
            x = self.q.popleft()
            if x in self.lo:
                self.lo.remove(x)
            elif x in self.hi:
                self.hi.remove(x)
            else:
                self.mid.remove(x)
                self.s -= x
        # 在 lo、hi 与 mid 之间搬移极值元素使两端大小恢复为 k
        while len(self.lo) > self.k:
            x = self.lo.pop()
            self.mid.add(x)
            self.s += x
        while len(self.hi) > self.k:
            x = self.hi.pop(0)
            self.mid.add(x)
            self.s += x
        while len(self.lo) < self.k and self.mid:
            x = self.mid.pop(0)
            self.lo.add(x)
            self.s -= x
        while len(self.hi) < self.k and self.mid:
            x = self.mid.pop()
            self.hi.add(x)
            self.s -= x

    def calculateMKAverage(self) -> int:
        return -1 if len(self.q) < self.m else self.s // (self.m - 2 * self.k)


# Your MKAverage object will be instantiated and called as such:
# obj = MKAverage(m, k)
# obj.addElement(num)
# param_2 = obj.calculateMKAverage()
