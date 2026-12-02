# ============================================================================
# 1114. 按序打印 - 方法二：三信号量
# 【算法思路】
# 使用三个信号量 a、b、c 控制执行顺序，初始许可数分别为 1、0、0，保证只有 first 能够率先获得许可执行。
# first 获取 a 后打印并释放 b；second 获取 b 后打印并释放 c；third 获取 c 后打印并释放 a，形成严格的环形同步顺序。
# 【图示推演】
# 初始许可：a=1, b=0, c=0
# first():  wait(a) [1->0] -> 打印 「first」  -> post(b) [0->1]
# second(): wait(b) [1->0] -> 打印 「second」 -> post(c) [0->1]
# third():  wait(c) [1->0] -> 打印 「third」  -> post(a) [0->1]
# 【复杂度分析】
# 时间复杂度：O(1)。
# 空间复杂度：O(1)。
# ============================================================================

from threading import Semaphore


class Foo:
    def __init__(self):
        # 初始化三个信号量，仅 a 初始可用
        self.a = Semaphore(1)
        self.b = Semaphore(0)
        self.c = Semaphore(0)

    def first(self, printFirst: 'Callable[[], None]') -> None:
        # 获取 a 许可后打印 first
        self.a.acquire()
        # printFirst() outputs "first". Do not change or remove this line.
        printFirst()
        # 释放 b 许可，唤醒 second
        self.b.release()

    def second(self, printSecond: 'Callable[[], None]') -> None:
        # 获取 b 许可后打印 second
        self.b.acquire()
        # printSecond() outputs "second". Do not change or remove this line.
        printSecond()
        # 释放 c 许可，唤醒 third
        self.c.release()

    def third(self, printThird: 'Callable[[], None]') -> None:
        # 获取 c 许可后打印 third
        self.c.acquire()
        # printThird() outputs "third". Do not change or remove this line.
        printThird()
        self.a.release()
