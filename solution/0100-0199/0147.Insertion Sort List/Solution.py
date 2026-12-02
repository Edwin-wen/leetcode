# ============================================================================
# 147. 对链表进行插入排序 - 方法一：哑节点 + 有序尾指针优化
#
# 【算法思路】
# 维护一个哑节点 dummy 指向已排序前缀，并用 pre 始终指向已排序前缀的最后一个节点，cur 为当前待插入节点。
# 1. 若 pre->val <= cur->val，说明 cur 本身就在有序尾部之后，直接将 pre、cur 整体后移一位即可（有序段自然延长）；
# 2. 否则从 dummy 出发向后扫描，找到首个满足 p->next->val > cur->val 的前驱位置 p，
#    将 cur 从 pre 之后摘下并插入到 p 之后，pre->next 接管 cur->next 维持未排序部分的连接。
#
# 【图示推演】
# 以 head = [4, 2, 1, 3] 为例（dummy 初始值设为 4，指向 4）：
# 1) pre=dummy(4), cur=4: 4<=4 -> pre=4, cur=2
# 2) pre=4, cur=2 (4>2): 从 dummy 找插入点 p=dummy -> 摘下 2 插到 dummy 后 -> [2, 4, 1, 3], pre=4, cur=1
# 3) pre=4, cur=1 (4>1): 从 dummy 找插入点 p=dummy -> 摘下 1 插到 dummy 后 -> [1, 2, 4, 3], pre=4, cur=3
# 4) pre=4, cur=3 (4>3): p 停在 2 -> 摘下 3 插到 2 后 -> [1, 2, 3, 4], cur=null 结束
#
# 【复杂度分析】
# 时间复杂度：O(n^2)，最坏逆序情况下每次需遍历已排序前缀；若输入接近有序则接近 O(n)。
# 空间复杂度：O(1)，原地重接链表指针，仅使用常数辅助变量。
# ============================================================================

# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def insertionSortList(self, head: ListNode) -> ListNode:
        if head is None or head.next is None:
            return head
        # 建立哑节点避免插入表头时的特殊分支
        dummy = ListNode(head.val, head)
        pre, cur = dummy, head
        while cur:
            # 已排序部分末尾值不超过当前值时直接步进
            if pre.val <= cur.val:
                pre, cur = cur, cur.next
                continue
            p = dummy
            # 从 dummy 开始查找首个后继值大于 cur.val 的位置 p
            while p.next.val <= cur.val:
                p = p.next
            # 将 cur 从 pre 后摘下并插入 p 后
            t = cur.next
            cur.next = p.next
            p.next = cur
            pre.next = t
            cur = t
        return dummy.next
