# ============================================================================
# 731. 我的日程安排表 II - 方法一：有序差分 + 前缀和校验
#
# 【算法思路】
# 把半开区间 [startTime, endTime) 的预订转化为差分事件：起点 startTime 处计数 +1，终点 endTime 处计数 -1。
# 每次尝试预订时先写入差分更新，再按时间点升序扫描所有非零事件做前缀和累加。
# 若中途前缀和 s > 2 说明出现三重预订，立即对 startTime 和 endTime 撤销本次差分修改并返回 false。
#
# 【图示推演】
# 1. book(10, 20): {10:+1, 20:-1} -> 前缀和峰值 1 <= 2 -> true
# 2. book(50, 60): {10:+1, 20:-1, 50:+1, 60:-1} -> 峰值 1 <= 2 -> true
# 3. book(10, 40): {10:+2, 20:-1, 40:-1, 50:+1, 60:-1} -> 峰值 2 <= 2 -> true
# 4. book(5, 15):  试探 {5:+1, 10:+2, 15:-1...} -> 在 10 处前缀和 1+2=3 > 2 -> 回滚返回 false
#
# 【复杂度分析】
# 时间复杂度 O(n^2)（每次 book 扫描当前所有关键点耗时 O(n)），空间复杂度 O(n)，其中 n 为预订次数。
# ============================================================================

class MyCalendarTwo:
    def __init__(self):
        self.sd = SortedDict()

    def book(self, startTime: int, endTime: int) -> bool:
        # 在有序字典 SortedDict 中写入起点 +1、终点 -1 的差分变化
        self.sd[startTime] = self.sd.get(startTime, 0) + 1
        self.sd[endTime] = self.sd.get(endTime, 0) - 1
        s = 0
        # 按时间顺序遍历所有差分值维护当前并发预订数 s
        for v in self.sd.values():
            s += v
            # 若并发数 s > 2，说明产生三重预订，回滚修改并返回 False
            if s > 2:
                self.sd[startTime] -= 1
                self.sd[endTime] += 1
                return False
        return True


# Your MyCalendarTwo object will be instantiated and called as such:
# obj = MyCalendarTwo()
# param_1 = obj.book(startTime,endTime)
