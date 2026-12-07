# ============================================================================
# 707. 设计链表 - 方法一：指针引用实现单链表
#
# 【题目描述】
# 你可以选择使用单链表或者双链表，设计并实现自己的链表。
#
# 单链表中的节点应该具备两个属性：val 和 next 。val 是当前节点的值，next 是指向下一个节点的指针/引用。
#
# 如果是双向链表，则还需要属性 prev 以指示链表中的上一个节点。假设链表中的所有节点下标从 0 开始。
#
# 实现 MyLinkedList 类：
#
# - MyLinkedList() 初始化 MyLinkedList 对象。
#
# - int get(int index) 获取链表中下标为 index 的节点的值。如果下标无效，则返回 -1 。
#
# - void addAtHead(int val) 将一个值为 val 的节点插入到链表中第一个元素之前。在插入完成后，新节点会成为链表的第一个节点。
#
# - void addAtTail(int val) 将一个值为 val 的节点追加到链表中作为链表的最后一个元素。
#
# - void addAtIndex(int index, int val) 将一个值为 val 的节点插入到链表中下标为 index 的节点之前。如果 index 等于链表的长度，那么该节点会被追加到链表的末尾。如果 index 比长度更大，该节点将 不会插入 到链表中。
#
# - void deleteAtIndex(int index) 如果下标有效，则删除链表中下标为 index 的节点。
#
# 示例：
#
# 输入
# ["MyLinkedList", "addAtHead", "addAtTail", "addAtIndex", "get", "deleteAtIndex", "get"]
# [[], [1], [3], [1, 2], [1], [1], [1]]
# 输出
# [null, null, null, null, 2, null, 3]
#
# 解释
# MyLinkedList myLinkedList = new MyLinkedList();
# myLinkedList.addAtHead(1);
# myLinkedList.addAtTail(3);
# myLinkedList.addAtIndex(1, 2); // 链表变为 1->2->3
# myLinkedList.get(1); // 返回 2
# myLinkedList.deleteAtIndex(1); // 现在，链表变为 1->3
# myLinkedList.get(1); // 返回 3
#
# 提示：
#
# - 0 <= index, val <= 1000
#
# - 请不要使用内置的 LinkedList 库。
#
# - 调用 get、addAtHead、addAtTail、addAtIndex 和 deleteAtIndex 的次数不超过 2000 。
#
# 【算法思路】
# 为了避免在头部插入或删除第 0 个节点时单独修改真实头指针，引入虚拟头节点（哨兵节点）dummy，并维护链表当前节点总数 cnt。
# 通过 cnt 可以在 O(1) 时间内拦截越界下标，同时使 addAtHead(val) 统一复用 addAtIndex(0, val)、addAtTail(val) 统一复用 addAtIndex(cnt, val)。
# 定位下标 index 时，只需从 dummy 出发向后走 index 步停在目标位置的前驱节点 pre（对于 get 则从 dummy->next 走 index 步到达目标节点），随后改写指针并维护 cnt 即可。
#
# 【图示推演】
# 示例：addAtHead(1) -> addAtTail(3) -> addAtIndex(1, 2) -> deleteAtIndex(1)
#   初始: dummy -> null (cnt=0)
#   addAtHead(1):    dummy -> 1 -> null (cnt=1)
#   addAtTail(3):    dummy -> 1 -> 3 -> null (cnt=2)
#   addAtIndex(1,2): pre 停在 1 -> dummy -> 1 -> 2 -> 3 -> null (cnt=3)
#   deleteAtIndex(1): pre 停在 1，绕过 2 -> dummy -> 1 -> 3 -> null (cnt=2)
#
# 【复杂度分析】
# - 时间复杂度：addAtHead 为 O(1)；get、addAtTail、addAtIndex、deleteAtIndex 均为 O(n)，其中 n 为当前链表长度。
# - 空间复杂度：O(n)，链表节点动态分配并随元素数量增长。
# ============================================================================

class MyLinkedList:
    def __init__(self):
        self.dummy = ListNode()
        self.cnt = 0

    def get(self, index: int) -> int:
        # 判断索引是否越界
        if index < 0 or index >= self.cnt:
            return -1
        cur = self.dummy.next
        for _ in range(index):
            cur = cur.next
        return cur.val

    def addAtHead(self, val: int) -> None:
        self.addAtIndex(0, val)

    def addAtTail(self, val: int) -> None:
        self.addAtIndex(self.cnt, val)

    def addAtIndex(self, index: int, val: int) -> None:
        if index > self.cnt:
            return
        # 定位到第 index 个节点的前驱节点 pre
        pre = self.dummy
        for _ in range(index):
            pre = pre.next
        # 将新节点插入 pre 之后并更新长度计数
        pre.next = ListNode(val, pre.next)
        self.cnt += 1

    def deleteAtIndex(self, index: int) -> None:
        if index >= self.cnt:
            return
        pre = self.dummy
        for _ in range(index):
            pre = pre.next
        # 令 pre.next 跨过目标节点 t 以完成删除
        t = pre.next
        pre.next = t.next
        t.next = None
        self.cnt -= 1


# Your MyLinkedList object will be instantiated and called as such:
# obj = MyLinkedList()
# param_1 = obj.get(index)
# obj.addAtHead(val)
# obj.addAtTail(val)
# obj.addAtIndex(index,val)
# obj.deleteAtIndex(index)
