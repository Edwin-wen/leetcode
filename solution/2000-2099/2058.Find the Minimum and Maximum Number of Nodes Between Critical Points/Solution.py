# ============================================================================
# 2058. 找出临界点之间的最小和最大距离 - 方法一：直接遍历
# 【算法思路】
# 一次遍历链表，每次观察连续三个节点的值 (a, b, c)，若 b < min(a, c) 或 b > max(a, c)，则中间节点 b 为临界点。
# 维护第一个临界点位置 first 与上一个临界点位置 last：最大距离一定在首尾临界点之间（last - first），最小距离一定在相邻两个临界点之间（i - last）。遍历结束后若 first == last 说明临界点不足两个，返回 [-1, -1]。
# 【图示推演】
# 示例：head = [5, 3, 1, 2, 5, 1, 2]
#   i=1 (3,1,2)：1 为极小值 -> first=1, last=1
#   i=3 (2,5,1)：5 为极大值 -> minDist=3-1=2, last=3, maxDist=3-1=2
#   i=4 (5,1,2)：1 为极小值 -> minDist=min(2, 4-3)=1, last=4, maxDist=4-1=3
# 返回 [1, 3]。
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为链表长度，单次遍历即可完成。
# 空间复杂度：O(1)。
# ============================================================================

# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def nodesBetweenCriticalPoints(self, head: Optional[ListNode]) -> list[int]:
        ans = [inf, -inf]
        first = last = -1
        i = 0
        while head.next.next:
            a, b, c = head.val, head.next.val, head.next.next.val
            # 判断中间节点 b 是否为局部极小值或极大值
            if a > b < c or a < b > c:
                if last == -1:
                    first = last = i
                else:
                    # 更新最小相邻距离 ans[0] 与最大首尾距离 ans[1]
                    ans[0] = min(ans[0], i - last)
                    last = i
                    ans[1] = max(ans[1], last - first)
            i += 1
            head = head.next
        # 临界点不足两个时返回 [-1, -1]
        return [-1, -1] if first == last else ans
