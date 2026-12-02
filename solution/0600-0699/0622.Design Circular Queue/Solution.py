# ============================================================================
# 622. 设计循环队列 - 方法一：数组模拟
#
# 【算法思路】
# 使用定长数组 q 存储队列元素，并维护队首指针 front、当前元素个数 size 和总容量 capacity。
# 通过模运算将线性的下标映射到环形空间：入队位置为 (front + size) % capacity，队尾位置为 (front + size - 1) % capacity；引入 size 变量彻底消除队空与队满时头尾指针重合的歧义。
#
# 【图示推演】
# 容量 k = 3, 初始 front = 0, size = 0:
#   enQueue(1): idx=(0+0)%3=0, q=[1, _, _], size=1
#   enQueue(2): idx=(0+1)%3=1, q=[1, 2, _], size=2
#   deQueue() : front=(0+1)%3=1, size=1 (逻辑队首移至下标 1)
#   enQueue(3): idx=(1+1)%3=2, q=[_, 2, 3], size=2
#   enQueue(4): idx=(1+2)%3=0, q=[4, 2, 3], size=3 (循环复用下标 0)
#
# 【复杂度分析】
# 时间复杂度：所有操作均为 O(1)；空间复杂度 O(k)，其中 k 为循环队列容量。
# ============================================================================

class MyCircularQueue:
    def __init__(self, k: int):
        self.q = [0] * k
        self.size = 0
        self.capacity = k
        self.front = 0

    def enQueue(self, value: int) -> bool:
        # 队列已满时返回 False
        if self.isFull():
            return False
        # 将新值写入队尾空闲槽位并累加 size
        self.q[(self.front + self.size) % self.capacity] = value
        self.size += 1
        return True

    def deQueue(self) -> bool:
        if self.isEmpty():
            return False
        # 队首索引环形前移一位并减少元素个数
        self.front = (self.front + 1) % self.capacity
        self.size -= 1
        return True

    def Front(self) -> int:
        return -1 if self.isEmpty() else self.q[self.front]

    def Rear(self) -> int:
        if self.isEmpty():
            return -1
        # 队非空时返回 (front + size - 1) % capacity 处的队尾值
        return self.q[(self.front + self.size - 1) % self.capacity]

    def isEmpty(self) -> bool:
        return self.size == 0

    def isFull(self) -> bool:
        return self.size == self.capacity


# Your MyCircularQueue object will be instantiated and called as such:
# obj = MyCircularQueue(k)
# param_1 = obj.enQueue(value)
# param_2 = obj.deQueue()
# param_3 = obj.Front()
# param_4 = obj.Rear()
# param_5 = obj.isEmpty()
# param_6 = obj.isFull()
