# ============================================================================
# 1825. 求出 MK 平均值 - 方法二：单有序结构 + 增量维护中间和
#
# 【算法思路】
# 使用队列 q 维护长度为 m 的滑动窗口，并用单一有序结构（SortedList 或值域树状数组）维护窗口内元素的有序分布。
# 窗口首次达到长度 m 时一次性建表并累加排名在 [k, m - k - 1] 内的元素之和 s；
# 之后每加入新元素 num 和弹出队首元素 x 时，根据二者在有序结构中的排名 i 与 k、m - k 的关系，
# O(log m) 增量更新中间和 s，从而 calculateMKAverage 直接 O(1) 返回 s / (m - 2k)。
#
# 【图示推演】
# 窗口满 m 后，新元素 num 排名 i:
#   i < k: num 挤入最小 k 个，原第 k-1 小被挤入中间 -> s += kth(k-1)
#   k <= i <= m-k: num 直接落入中间 -> s += num
#   i > m-k: num 挤入最大 k 个，原第 m-k 小被挤入中间 -> s += kth(m-k)。
#
# 【复杂度分析】
# 时间复杂度：addElement 为 O(log V) 或 O(log m)，calculateMKAverage 为 O(1)。
# 空间复杂度：O(m + V)（树状数组）或 O(m)（SortedList）。
# ============================================================================

class MKAverage:
    def __init__(self, m: int, k: int):
        self.m = m
        self.k = k
        self.sl = SortedList()
        self.q = deque()
        self.s = 0

    def addElement(self, num: int) -> None:
        self.q.append(num)
        if len(self.q) == self.m:
            self.sl = SortedList(self.q)
            self.s = sum(self.sl[self.k : -self.k])
        elif len(self.q) > self.m:
            # 根据新元素在有序列表中的插入位置增量更新中间和 s
            i = self.sl.bisect_left(num)
            if i < self.k:
                self.s += self.sl[self.k - 1]
            elif self.k <= i <= self.m - self.k:
                self.s += num
            else:
                self.s += self.sl[self.m - self.k]
            self.sl.add(num)

            x = self.q.popleft()
            # 根据弹出元素在有序列表中的位置增量扣减中间和 s
            i = self.sl.bisect_left(x)
            if i < self.k:
                self.s -= self.sl[self.k]
            elif self.k <= i <= self.m - self.k:
                self.s -= x
            else:
                self.s -= self.sl[self.m - self.k]
            self.sl.remove(x)

    def calculateMKAverage(self) -> int:
        # 窗口不足 m 返回 -1，否则直接返回中间平均值
        return -1 if len(self.sl) < self.m else self.s // (self.m - self.k * 2)


# Your MKAverage object will be instantiated and called as such:
# obj = MKAverage(m, k)
# obj.addElement(num)
# param_2 = obj.calculateMKAverage()
