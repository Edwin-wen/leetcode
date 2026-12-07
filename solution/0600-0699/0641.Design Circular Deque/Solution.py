# ============================================================================
# 641. 设计循环双端队列 - 方法一：数组
#
# 【题目描述】
# 设计实现双端队列。
#
# 实现 MyCircularDeque 类:
#
# - MyCircularDeque(int k) ：构造函数,双端队列最大为 k 。
#
# - boolean insertFront()：将一个元素添加到双端队列头部。 如果操作成功返回 true ，否则返回 false 。
#
# - boolean insertLast() ：将一个元素添加到双端队列尾部。如果操作成功返回 true ，否则返回 false 。
#
# - boolean deleteFront() ：从双端队列头部删除一个元素。 如果操作成功返回 true ，否则返回 false 。
#
# - boolean deleteLast() ：从双端队列尾部删除一个元素。如果操作成功返回 true ，否则返回 false 。
#
# - int getFront() )：从双端队列头部获得一个元素。如果双端队列为空，返回 -1 。
#
# - int getRear() ：获得双端队列的最后一个元素。 如果双端队列为空，返回 -1 。
#
# - boolean isEmpty() ：若双端队列为空，则返回 true ，否则返回 false 。
#
# - boolean isFull() ：若双端队列满了，则返回 true ，否则返回 false 。
#
# 示例 1：
#
# 输入
# ["MyCircularDeque", "insertLast", "insertLast", "insertFront", "insertFront", "getRear", "isFull", "deleteLast", "insertFront", "getFront"]
# [[3], [1], [2], [3], [4], [], [], [], [4], []]
# 输出
# [null, true, true, true, false, 2, true, true, true, 4]
#
# 解释
# MyCircularDeque circularDeque = new MycircularDeque(3); // 设置容量大小为3
# circularDeque.insertLast(1); // 返回 true
# circularDeque.insertLast(2); // 返回 true
# circularDeque.insertFront(3); // 返回 true
# circularDeque.insertFront(4); // 已经满了，返回 false
# circularDeque.getRear(); // 返回 2
# circularDeque.isFull(); // 返回 true
# circularDeque.deleteLast(); // 返回 true
# circularDeque.insertFront(4); // 返回 true
# circularDeque.getFront(); // 返回 4
#
# 提示：
#
# - 1 <= k <= 1000
#
# - 0 <= value <= 1000
#
# - insertFront, insertLast, deleteFront, deleteLast, getFront, getRear, isEmpty, isFull 调用次数不大于 2000 次
#
# 【算法思路】
# 用定长数组 q 结合队首下标 front、当前元素数 size 与总容量 capacity 实现 O(1) 双端队列。
# 头插时若队列非空将 front 环形前移一位 (front - 1 + capacity) % capacity 再写入；尾插则写入 (front + size) % capacity；头删将 front 后移一位并减 size，尾删直接减 size；读取队尾时访问 (front + size - 1) % capacity。
#
# 【图示推演】
# 容量 k = 3, 初始 front = 0, size = 0:
#   insertLast(1)  -> idx=(0+0)%3=0, q[0]=1, size=1
#   insertLast(2)  -> idx=(0+1)%3=1, q[1]=2, size=2
#   insertFront(3) -> front=(0-1+3)%3=2, q[2]=3, size=3
#   getFront() -> q[2]=3; getRear() -> q[(2+3-1)%3]=q[1]=2
#
# 【复杂度分析】
# 时间复杂度：所有操作均为 O(1)；空间复杂度 O(k)，其中 k 为双端队列容量。
# ============================================================================

class MyCircularDeque:
    def __init__(self, k: int):
        """
        Initialize your data structure here. Set the size of the deque to be k.
        """
        self.q = [0] * k
        self.front = 0
        self.size = 0
        self.capacity = k

    def insertFront(self, value: int) -> bool:
        """
        Adds an item at the front of Deque. Return true if the operation is successful.
        """
        if self.isFull():
            return False
        # 队列不为空时先将队头下标环形左移再写入新值
        if not self.isEmpty():
            self.front = (self.front - 1 + self.capacity) % self.capacity
        self.q[self.front] = value
        self.size += 1
        return True

    def insertLast(self, value: int) -> bool:
        """
        Adds an item at the rear of Deque. Return true if the operation is successful.
        """
        if self.isFull():
            return False
        # 通过 (front + size) % capacity 计算尾插位置
        idx = (self.front + self.size) % self.capacity
        self.q[idx] = value
        self.size += 1
        return True

    def deleteFront(self) -> bool:
        """
        Deletes an item from the front of Deque. Return true if the operation is successful.
        """
        if self.isEmpty():
            return False
        # 头删时环形前移 front 指针并递减元素计数
        self.front = (self.front + 1) % self.capacity
        self.size -= 1
        return True

    def deleteLast(self) -> bool:
        """
        Deletes an item from the rear of Deque. Return true if the operation is successful.
        """
        if self.isEmpty():
            return False
        # 尾删直接将有效长度 size 减 1
        self.size -= 1
        return True

    def getFront(self) -> int:
        """
        Get the front item from the deque.
        """
        if self.isEmpty():
            return -1
        return self.q[self.front]

    def getRear(self) -> int:
        """
        Get the last item from the deque.
        """
        if self.isEmpty():
            return -1
        # 由 front 与 size 推算当前队尾元素所在下标
        idx = (self.front + self.size - 1) % self.capacity
        return self.q[idx]

    def isEmpty(self) -> bool:
        """
        Checks whether the circular deque is empty or not.
        """
        return self.size == 0

    def isFull(self) -> bool:
        """
        Checks whether the circular deque is full or not.
        """
        return self.size == self.capacity


# Your MyCircularDeque object will be instantiated and called as such:
# obj = MyCircularDeque(k)
# param_1 = obj.insertFront(value)
# param_2 = obj.insertLast(value)
# param_3 = obj.deleteFront()
# param_4 = obj.deleteLast()
# param_5 = obj.getFront()
# param_6 = obj.getRear()
# param_7 = obj.isEmpty()
# param_8 = obj.isFull()
