# ============================================================================
# 1114. 按序打印 - 方法一：多线程 + 锁或信号量
# 【算法思路】
# 三个线程可能以任意顺序调用 first、second、third，需通过同步原语建立 first -> second -> third 的单向依赖链。
# 使用两把互斥锁（初始均已加锁）分别阻塞 second 和 third：first 执行完释放第二把锁，second 获取后执行并释放第三把锁，third 获取后执行。
# 【图示推演】
# 初始状态：m2=已锁, m3=已锁
# 线程 A: first()  -> 打印 「first」  -> unlock(m2)
# 线程 B: second() -> lock(m2) [等待A释放] -> 打印 「second」 -> unlock(m3)
# 线程 C: third()  -> lock(m3) [等待B释放] -> 打印 「third」
# 【复杂度分析】
# 时间复杂度：O(1)。
# 空间复杂度：O(1)。
# ============================================================================

class Foo:
    def __init__(self):
        self.l2 = threading.Lock()
        self.l3 = threading.Lock()
        # 构造时先获取 l2 与 l3，阻止 second 和 third 提前执行
        self.l2.acquire()
        self.l3.acquire()

    def first(self, printFirst: 'Callable[[], None]') -> None:
        printFirst()
        # first 打印后释放 l2，放行 second
        self.l2.release()

    def second(self, printSecond: 'Callable[[], None]') -> None:
        # 阻塞等待 l2 释放后再执行 second
        self.l2.acquire()
        printSecond()
        # second 打印后释放 l3，放行 third
        self.l3.release()

    def third(self, printThird: 'Callable[[], None]') -> None:
        # 阻塞等待 l3 释放后再执行 third
        self.l3.acquire()
        printThird()
