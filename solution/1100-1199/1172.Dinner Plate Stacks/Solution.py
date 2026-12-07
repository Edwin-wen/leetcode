# ============================================================================
# 1172. 餐盘栈 - 方法一：栈数组 + 有序集合
#
# 【题目描述】
# 我们把无限数量 ∞ 的栈排成一行，按从左到右的次序从 0 开始编号。每个栈的的最大容量 capacity 都相同。
#
# 实现一个叫「餐盘」的类 DinnerPlates：
#
# - DinnerPlates(int capacity) - 给出栈的最大容量 capacity。
#
# - void push(int val) - 将给出的正整数 val 推入 从左往右第一个 没有满的栈。
#
# - int pop() - 返回 从右往左第一个 非空栈顶部的值，并将其从栈中删除；如果所有的栈都是空的，请返回 -1。
#
# - int popAtStack(int index) - 返回编号 index 的栈顶部的值，并将其从栈中删除；如果编号 index 的栈是空的，请返回 -1。
#
# 示例：
#
# 输入：
# ["DinnerPlates","push","push","push","push","push","popAtStack","push","push","popAtStack","popAtStack","pop","pop","pop","pop","pop"]
# [[2],[1],[2],[3],[4],[5],[0],[20],[21],[0],[2],[],[],[],[],[]]
# 输出：
# [null,null,null,null,null,null,2,null,null,20,21,5,4,3,1,-1]
#
# 解释：
# DinnerPlates D = DinnerPlates(2); // 初始化，栈最大容量 capacity = 2
# D.push(1);
# D.push(2);
# D.push(3);
# D.push(4);
# D.push(5); // 栈的现状为： 2 4
# 1 3 5
# ﹈ ﹈ ﹈
# D.popAtStack(0); // 返回 2。栈的现状为： 4
# 1 3 5
# ﹈ ﹈ ﹈
# D.push(20); // 栈的现状为： 20 4
# 1 3 5
# ﹈ ﹈ ﹈
# D.push(21); // 栈的现状为： 20 4 21
# 1 3 5
# ﹈ ﹈ ﹈
# D.popAtStack(0); // 返回 20。栈的现状为： 4 21
# 1 3 5
# ﹈ ﹈ ﹈
# D.popAtStack(2); // 返回 21。栈的现状为： 4
# 1 3 5
# ﹈ ﹈ ﹈
# D.pop() // 返回 5。栈的现状为： 4
# 1 3
# ﹈ ﹈
# D.pop() // 返回 4。栈的现状为： 1 3
# ﹈ ﹈
# D.pop() // 返回 3。栈的现状为： 1
# ﹈
# D.pop() // 返回 1。现在没有栈。
# D.pop() // 返回 -1。仍然没有栈。
#
# 提示：
#
# - 1 <= capacity <= 20000
#
# - 1 <= val <= 20000
#
# - 0 <= index <= 100000
#
# - 最多会对 push，pop，和 popAtStack 进行 200000 次调用。
#
# 【算法思路】
# 维护动态栈数组 stacks 与有序集合 notFull（仅记录当前未满栈的下标），从而能在 O(log n) 时间内定位最左侧未满栈。
# push(val)：若 notFull 为空则新建栈并压入 val（容量大于 1 时将该新下标加入 notFull）；否则取 notFull 最小下标压入，若栈满则从 notFull 移除。
# popAtStack(index)：越界或目标栈空时返回 -1；弹出栈顶后，若恰好清空了末尾栈，则持续弹出末尾所有空栈并同步清理 notFull，保证 stacks.back() 始终非空以便 pop() 直接调用 popAtStack(stacks.size()-1)；否则将 index 补回 notFull。
#
# 【图示推演】
# capacity = 2
# push(1), push(2), push(3), push(4), push(5):
#   stacks = [[1,2], [3,4], [5]], notFull = {2}
# popAtStack(0) -> 弹出 2:
#   stacks = [[1], [3,4], [5]], index=0 非末尾 -> notFull = {0, 2}
# push(20) -> 取 notFull 最小下标 0:
#   stacks = [[1,20], [3,4], [5]], 栈 0 满 -> notFull = {2}
# pop() -> 调用 popAtStack(2) 弹出 5，末尾栈变空并收缩:
#   stacks = [[1,20], [3,4]], notFull = {}
#
# 【复杂度分析】
# 时间复杂度 O(n log n)，共 n 次操作，每次有序集合读写耗时 O(log n)，末尾空栈收缩均摊 O(1)；空间复杂度 O(n)。
# ============================================================================

class DinnerPlates:
    def __init__(self, capacity: int):
        self.capacity = capacity
        self.stacks = []
        self.not_full = SortedSet()

    def push(self, val: int) -> None:
        # 无未满栈时新建栈并在末尾追加
        if not self.not_full:
            self.stacks.append([val])
            if self.capacity > 1:
                self.not_full.add(len(self.stacks) - 1)
        else:
            # 利用 SortedSet[0] 定位最左侧未满栈，达到容量上限即剔除
            index = self.not_full[0]
            self.stacks[index].append(val)
            if len(self.stacks[index]) == self.capacity:
                self.not_full.discard(index)

    def pop(self) -> int:
        return self.popAtStack(len(self.stacks) - 1)

    def popAtStack(self, index: int) -> int:
        if index < 0 or index >= len(self.stacks) or not self.stacks[index]:
            return -1
        val = self.stacks[index].pop()
        # 清理尾部连续空栈，确保 pop 始终可直接作用于最后一个非空栈
        if index == len(self.stacks) - 1 and not self.stacks[-1]:
            while self.stacks and not self.stacks[-1]:
                self.not_full.discard(len(self.stacks) - 1)
                self.stacks.pop()
        else:
            self.not_full.add(index)
        return val


# Your DinnerPlates object will be instantiated and called as such:
# obj = DinnerPlates(capacity)
# obj.push(val)
# param_2 = obj.pop()
# param_3 = obj.popAtStack(index)
