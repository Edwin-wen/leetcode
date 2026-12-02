# ============================================================================
# 716. 最大栈 - 方法一：双向链表 + 有序集合
#
# 【算法思路】
# 最大栈既需要像普通栈一样 O(1) 访问/弹出栈顶，又需要在 O(log n) 时间内查询当前最大值并在 popMax 时从栈中任意位置摘除「最靠近栈顶的」最大值。
# 因此将两套结构协同绑定：
# 1) 双向链表 stk 按入栈时间顺序串联所有节点，支持在 O(1) 时间内尾插、尾删及根据节点引用直接从中间摘除任意节点；
# 2) 有序映射/集合按节点数值从小到大索引这些链表节点（当存在多个相同最大值时，按入栈先后保存或定位到最晚入栈的节点），支持 O(log n) 插入、删除与提取最大值。
# 任何弹出操作（pop 或 popMax）均同步从双向链表与有序集合中删除同一节点，保持两者严格一致。
#
# 【图示推演】
# 示例：push(5) -> push(1) -> push(5) -> top() -> popMax() -> top() -> peekMax() -> pop()
#   push(5, 1, 5): 链表 [5(A) <-> 1 <-> 5(B)]；有序集合 {1: [1], 5: [5(A), 5(B)]}
#   top()    -> 链表尾 5(B) -> 返回 5
#   popMax() -> 取有序集合最大键 5 的最晚节点 5(B)，从链表与集合同步摘除 -> 返回 5
#   此时链表 [5(A) <-> 1]，top() 返回 1，peekMax() 返回 5
#   pop()    -> 弹出链表尾 1，同时从集合移除 1 -> 返回 1
#
# 【复杂度分析】
# - 时间复杂度：top 为 O(1)；push、pop、peekMax（若 O(1) 取尾元素则 peekMax 为 O(1) 或 O(log n)）、popMax 均为 O(log n)。
# - 空间复杂度：O(n)，双向链表与有序集合各存 n 个节点引用。
#
# 【语言实现说明】
# Python 实现手写双向链表并借助 sortedcontainers.SortedList 维护按节点 val 排序的节点引用，同值节点按插入先后排列。
# ============================================================================

class Node:
    def __init__(self, val=0):
        self.val = val
        self.prev: Union[Node, None] = None
        self.next: Union[Node, None] = None


class DoubleLinkedList:
    def __init__(self):
        self.head = Node()
        self.tail = Node()
        self.head.next = self.tail
        self.tail.prev = self.head

    def append(self, val) -> Node:
        node = Node(val)
        node.next = self.tail
        node.prev = self.tail.prev
        self.tail.prev = node
        node.prev.next = node
        return node

    @staticmethod
    # 静态方法实现双向链表 O(1) 移除指定节点
    def remove(node) -> Node:
        node.prev.next = node.next
        node.next.prev = node.prev
        return node

    def pop(self) -> Node:
        return self.remove(self.tail.prev)

    def peek(self):
        return self.tail.prev.val


class MaxStack:
    def __init__(self):
        self.stk = DoubleLinkedList()
        self.sl = SortedList(key=lambda x: x.val)

    def push(self, x: int) -> None:
        # 将新节点追加至链表末尾并加入 SortedList
        node = self.stk.append(x)
        self.sl.add(node)

    def pop(self) -> int:
        # 弹出栈顶节点后同步从 SortedList 中移除
        node = self.stk.pop()
        self.sl.remove(node)
        return node.val

    def top(self) -> int:
        return self.stk.peek()

    def peekMax(self) -> int:
        return self.sl[-1].val

    def popMax(self) -> int:
        # 从 SortedList 末尾弹出最大值最晚入栈节点，并从双向链表中摘除
        node = self.sl.pop()
        DoubleLinkedList.remove(node)
        return node.val


# Your MaxStack object will be instantiated and called as such:
# obj = MaxStack()
# obj.push(x)
# param_2 = obj.pop()
# param_3 = obj.top()
# param_4 = obj.peekMax()
# param_5 = obj.popMax()
