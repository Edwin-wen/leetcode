# ============================================================================
# 225. 用队列实现栈 - 方法一：两个队列
#
# 【算法思路】
# 队列遵循先入先出（FIFO），而栈要求后入先出（LIFO）。可以通过在 push 时主动调整元素顺序，使主队列 q1 的队首永远保持为最新压入的栈顶元素。
# 具体做法：入栈时先把新元素 x 放入辅助空队列 q2，再将 q1 中原有元素逐个出队并依次追加到 q2 尾部，最后交换 q1 与 q2，使新元素排在 q1 队首、其余元素保持原有相对逆序；pop、top 与 empty 直接在 q1 队首 O(1) 完成。
#
# 【图示推演】
# 依次执行 push(1), push(2), push(3)：
#   push(1): q2=[1], q1=[]     --交换--> q1=[1], q2=[]
#   push(2): q2=[2], q1=[1]    --搬运--> q2=[2, 1]    --交换--> q1=[2, 1], q2=[]
#   push(3): q2=[3], q1=[2, 1] --搬运--> q2=[3, 2, 1] --交换--> q1=[3, 2, 1], q2=[]
#   此时 top() = q1.front() = 3，pop() 弹出 3，完全符合 LIFO 语义。
#
# 【复杂度分析】
# 时间复杂度：push 操作 O(n)，其余操作（pop、top、empty）均为 O(1)，其中 n 为栈内元素个数。
# 空间复杂度：O(n)，两个队列共存储栈中的 n 个元素。
# ============================================================================

class MyStack:
    def __init__(self):
        self.q1 = deque()
        self.q2 = deque()

    def push(self, x: int) -> None:
        # 新压入的元素先进入辅助队列 q2 队头
        self.q2.append(x)
        # 把主队列 q1 中的旧元素依次弹出并接到 q2 末尾
        while self.q1:
            self.q2.append(self.q1.popleft())
        # 交换 q1 与 q2，保持 q1 队首永远为当前栈顶
        self.q1, self.q2 = self.q2, self.q1

    def pop(self) -> int:
        # 直接弹出 q1 左端队首即完成栈顶出栈
        return self.q1.popleft()

    def top(self) -> int:
        return self.q1[0]

    def empty(self) -> bool:
        return len(self.q1) == 0


# Your MyStack object will be instantiated and called as such:
# obj = MyStack()
# obj.push(x)
# param_2 = obj.pop()
# param_3 = obj.top()
# param_4 = obj.empty()
