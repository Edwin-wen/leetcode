# ============================================================================
# 725. 分隔链表 - 方法一：两次遍历模拟切分
#
# 【算法思路】
# 第一遍遍历链表统计总节点数 n，据此算出每段基础长度 cnt = n / k 与余数 mod = n % k。
# 为保证任意两段长度差不超过 1 且较长段靠前，前 mod 段长度为 cnt + 1，其余段长度为 cnt。
# 第二遍按每段长度 m 推进指针，在每段第 m 个节点处断开 next 指针并将段头写入结果数组。
#
# 【图示推演】
# head = 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7, k = 3, n = 7
# cnt = 7 / 3 = 2, mod = 7 % 3 = 1 -> 各段长度分别为 [3, 2, 2]
# 第 0 段 (m=3): 1 -> 2 -> 3 -x-> 4   记录 [1,2,3], cur 移至 4
# 第 1 段 (m=2): 4 -> 5 -x-> 6        记录 [4,5],   cur 移至 6
# 第 2 段 (m=2): 6 -> 7 -x-> null     记录 [6,7],   cur 移至 null
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(k)（不计返回链表节点本身，仅结果数组占 O(k)）。
# ============================================================================

# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def splitListToParts(
        self, head: Optional[ListNode], k: int
    ) -> list[Optional[ListNode]]:
        n = 0
        cur = head
        # 遍历链表统计节点总个数 n
        while cur:
            n += 1
            cur = cur.next
        # 利用 divmod 同时求出基础长度 cnt 与余数 mod
        cnt, mod = divmod(n, k)
        ans = [None] * k
        cur = head
        for i in range(k):
            if cur is None:
                break
            ans[i] = cur
            # 前 mod 段各取 cnt + 1 个节点，之后取 cnt 个节点
            m = cnt + int(i < mod)
            for _ in range(1, m):
                cur = cur.next
            # 保存下一段头节点并切断当前段末尾链接
            nxt = cur.next
            cur.next = None
            cur = nxt
        return ans
