# ============================================================================
# 346. 数据流中的移动平均值 - 方法一：循环数组
#
# 【题目描述】
# 给定一个整数数据流和一个窗口大小，根据该滑动窗口的大小，计算其所有整数的移动平均值。
#
# 实现 MovingAverage 类：
#
# - MovingAverage(int size) 用窗口大小 size 初始化对象。
#
# - double next(int val) 计算并返回数据流中最后 size 个值的移动平均值。
#
# 示例：
#
# 输入：
# ["MovingAverage", "next", "next", "next", "next"]
# [[3], [1], [10], [3], [5]]
# 输出：
# [null, 1.0, 5.5, 4.66667, 6.0]
#
# 解释：
# MovingAverage movingAverage = new MovingAverage(3);
# movingAverage.next(1); // 返回 1.0 = 1 / 1
# movingAverage.next(10); // 返回 5.5 = (1 + 10) / 2
# movingAverage.next(3); // 返回 4.66667 = (1 + 10 + 3) / 3
# movingAverage.next(5); // 返回 6.0 = (10 + 3 + 5) / 3
#
# 提示：
#
# - 1
#
# - -10^5
#
# - 最多调用 next 方法 10^4 次
#
# 【算法思路】
# 维护长度为 size 的定长数组 data、当前窗口元素总和 s 以及累计插入次数 cnt。
# 每次调用 next(val) 时，新元素应当写入循环下标 i = cnt % size（恰好覆盖最早进入窗口的旧元素 data[i]）。
# 直接更新窗口和 s += val - data[i]，写入 data[i] = val 并递增 cnt；当前窗口实际有效元素个数为 min(cnt, size)，据此在 O(1) 时间内返回平均值。
#
# 【图示推演】
# 以 size = 3, 依次输入 [1, 10, 3, 5] 为例：
#   初始: data=[0,0,0], s=0, cnt=0
#   next(1) : i=0, s=0+1-0=1,   data=[1,0,0],  cnt=1 -> 1/1 = 1.0
#   next(10): i=1, s=1+10-0=11, data=[1,10,0], cnt=2 -> 11/2 = 5.5
#   next(3) : i=2, s=11+3-0=14, data=[1,10,3], cnt=3 -> 14/3 = 4.667
#   next(5) : i=0, s=14+5-1=18, data=[5,10,3], cnt=4 -> 18/3 = 6.0
#
# 【复杂度分析】
# 时间复杂度：每次 next() 调用为 O(1)。
# 空间复杂度：O(size)，用于循环数组缓存窗口元素。
# ============================================================================

class MovingAverage:

    def __init__(self, size: int):
        self.s = 0
        self.data = [0] * size
        self.cnt = 0

    def next(self, val: int) -> float:
        # 求模获取循环数组覆盖下标
        i = self.cnt % len(self.data)
        # O(1) 差量更新窗口和
        self.s += val - self.data[i]
        self.data[i] = val
        self.cnt += 1
        # 按实际写入窗口的元素数量求平均
        return self.s / min(self.cnt, len(self.data))


# Your MovingAverage object will be instantiated and called as such:
# obj = MovingAverage(size)
# param_1 = obj.next(val)
