# ============================================================================
# 1116. 打印零与奇偶数 - 方法一：多线程 + 信号量
# 【算法思路】
# 使用三个信号量 z、e、o 协调三个线程的执行顺序，初始许可数分别为 z=1、e=0、o=0，确保 zero 线程率先打印 0。
# zero 线程循环 n 次，每次获取 z 许可打印 0 后，按轮次奇偶释放 o（偶数轮唤醒奇数）或 e（奇数轮唤醒偶数）；odd 与 even 打印完对应数字后均释放 z，将控制权交还 zero。
# 【图示推演】
# 示例：n = 4，初始 z=1, e=0, o=0
# i=0: zero 获 z 打印 0 -> 放 o -> odd  获 o 打印 1 -> 放 z
# i=1: zero 获 z 打印 0 -> 放 e -> even 获 e 打印 2 -> 放 z
# i=2: zero 获 z 打印 0 -> 放 o -> odd  获 o 打印 3 -> 放 z
# i=3: zero 获 z 打印 0 -> 放 e -> even 获 e 打印 4 -> 放 z
# 最终输出序列：01020304
# 【复杂度分析】
# 时间复杂度：O(n)，共输出 2n 个数字。
# 空间复杂度：O(1)，仅使用三个信号量。
# ============================================================================

from threading import Semaphore


class ZeroEvenOdd:
    def __init__(self, n):
        self.n = n
        # 初始化信号量 z=1, e=0, o=0
        self.z = Semaphore(1)
        self.e = Semaphore(0)
        self.o = Semaphore(0)

    # printNumber(x) outputs "x", where x is an integer.
    def zero(self, printNumber: 'Callable[[int], None]') -> None:
        for i in range(self.n):
            # 获取 z 许可并输出 0
            self.z.acquire()
            printNumber(0)
            # 偶数轮释放 o 唤醒奇数，奇数轮释放 e 唤醒偶数
            if i % 2 == 0:
                self.o.release()
            else:
                self.e.release()

    def even(self, printNumber: 'Callable[[int], None]') -> None:
        for i in range(2, self.n + 1, 2):
            self.e.acquire()
            printNumber(i)
            # 偶数输出完毕，释放 z
            self.z.release()

    def odd(self, printNumber: 'Callable[[int], None]') -> None:
        for i in range(1, self.n + 1, 2):
            self.o.acquire()
            printNumber(i)
            # 奇数输出完毕，释放 z
            self.z.release()
