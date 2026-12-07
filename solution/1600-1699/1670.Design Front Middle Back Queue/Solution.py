# ============================================================================
# 1670. 设计前中后队列 - 方法一：两个双端队列
#
# 【题目描述】
# 请你设计一个队列，支持在前，中，后三个位置的 push 和 pop 操作。
#
# 请你完成 FrontMiddleBack 类：
#
# - FrontMiddleBack() 初始化队列。
#
# - void pushFront(int val) 将 val 添加到队列的 最前面 。
#
# - void pushMiddle(int val) 将 val 添加到队列的 正中间 。
#
# - void pushBack(int val) 将 val 添加到队里的 最后面 。
#
# - int popFront() 将 最前面 的元素从队列中删除并返回值，如果删除之前队列为空，那么返回 -1 。
#
# - int popMiddle() 将 正中间 的元素从队列中删除并返回值，如果删除之前队列为空，那么返回 -1 。
#
# - int popBack() 将 最后面 的元素从队列中删除并返回值，如果删除之前队列为空，那么返回 -1 。
#
# 请注意当有 两个 中间位置的时候，选择靠前面的位置进行操作。比方说：
#
# - 将 6 添加到 [1, 2, 3, 4, 5] 的中间位置，结果数组为 [1, 2, 6, 3, 4, 5] 。
#
# - 从 [1, 2, 3, 4, 5, 6] 的中间位置弹出元素，返回 3 ，数组变为 [1, 2, 4, 5, 6] 。
#
# 示例 1：
#
# 输入：
# ["FrontMiddleBackQueue", "pushFront", "pushBack", "pushMiddle", "pushMiddle", "popFront", "popMiddle", "popMiddle", "popBack", "popFront"]
# [[], [1], [2], [3], [4], [], [], [], [], []]
# 输出：
# [null, null, null, null, null, 1, 3, 4, 2, -1]
#
# 解释：
# FrontMiddleBackQueue q = new FrontMiddleBackQueue();
# q.pushFront(1); // [1]
# q.pushBack(2); // [1, 2]
# q.pushMiddle(3); // [1, 3, 2]
# q.pushMiddle(4); // [1, 4, 3, 2]
# q.popFront(); // 返回 1 -> [4, 3, 2]
# q.popMiddle(); // 返回 3 -> [4, 2]
# q.popMiddle(); // 返回 4 -> [2]
# q.popBack(); // 返回 2 -> []
# q.popFront(); // 返回 -1 -> [] （队列为空）
#
# 提示：
#
# - 1
#
# - 最多调用 1000 次 pushFront， pushMiddle， pushBack， popFront， popMiddle 和 popBack 。
#
# 【算法思路】
# 将队列拆分为前半部分 q1 和后半部分两个双端队列 q2，并通过 rebalance 始终维持不变式：
# len(q1) <= len(q2) <= len(q1) + 1（即 q2 比 q1 最多多 1 个元素）。
# pushFront/pushMiddle 分别插到 q1 首/尾，pushBack 插到 q2 尾，每次操作后调用 rebalance。
# popMiddle 时：若两队列等长则弹出 q1 尾（靠前中点），否则弹出 q2 头；popFront/popBack 分别从 q1 首（空则 q2 首）与 q2 尾弹出。
#
# 【图示推演】
#   pushFront(1): q1=[1], q2=[] -> rebalance -> q1=[], q2=[1]
#   pushBack(2):  q1=[], q2=[1,2] -> rebalance -> q1=[1], q2=[2]
#   pushMiddle(3): q1=[1,3], q2=[2] -> rebalance -> q1=[1], q2=[3,2]
#   popMiddle():  len(q1)<len(q2) -> 弹出 q2 头 3 -> q1=[1], q2=[2]
#
# 【复杂度分析】
# 时间复杂度：所有 push / pop 操作均为 O(1)。
# 空间复杂度：O(n)，其中 n 为队列中元素总数。
# ============================================================================

class FrontMiddleBackQueue:
    def __init__(self):
        self.q1 = deque()
        self.q2 = deque()

    def pushFront(self, val: int) -> None:
        self.q1.appendleft(val)
        self.rebalance()

    def pushMiddle(self, val: int) -> None:
        self.q1.append(val)
        self.rebalance()

    def pushBack(self, val: int) -> None:
        self.q2.append(val)
        self.rebalance()

    def popFront(self) -> int:
        if not self.q1 and not self.q2:
            return -1
        if self.q1:
            val = self.q1.popleft()
        else:
            val = self.q2.popleft()
        self.rebalance()
        return val

    def popMiddle(self) -> int:
        if not self.q1 and not self.q2:
            return -1
        # 等长时弹出 q1 队尾，否则弹出 q2 队首
        if len(self.q1) == len(self.q2):
            val = self.q1.pop()
        else:
            val = self.q2.popleft()
        self.rebalance()
        return val

    def popBack(self) -> int:
        if not self.q2:
            return -1
        val = self.q2.pop()
        self.rebalance()
        return val

    def rebalance(self):
        # 若 q1 比 q2 长，将 q1 尾元素移到 q2 头部
        if len(self.q1) > len(self.q2):
            self.q2.appendleft(self.q1.pop())
        # 若 q2 比 q1 多超 1 个，将 q2 头元素移到 q1 尾部
        if len(self.q2) > len(self.q1) + 1:
            self.q1.append(self.q2.popleft())


# Your FrontMiddleBackQueue object will be instantiated and called as such:
# obj = FrontMiddleBackQueue()
# obj.pushFront(val)
# obj.pushMiddle(val)
# obj.pushBack(val)
# param_4 = obj.popFront()
# param_5 = obj.popMiddle()
# param_6 = obj.popBack()
