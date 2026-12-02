# ============================================================================
# 382. 链表随机节点 - 方法一：水塘抽样（Reservoir Sampling）
#
# 【算法思路】
# 面对长度未知或极大、且要求 O(1) 额外空间的链表随机抽样，采用水塘抽样算法：
# 从头到尾遍历链表，用计数器 n 记录当前已访问过的节点数（从 1 开始）。
# 当遍历到第 n 个节点时，在 [1, n] 中均匀随机生成一个整数 x：
# 若 x == n（发生概率为 1 / n），则将答案 ans 替换为当前节点的值；否则保留原有答案。
# 数学归纳可知，第 i 个节点最终留作答案的概率为 (1/i) * (1 - 1/(i+1)) * ... * (1 - 1/L) = 1 / L，各节点严格等概率。
#
# 【图示推演】
# 以链表 10 -> 20 -> 30 为例：
#   n=1 (节点10)：在 [1,1] 随机必得 1 == n -> ans = 10（选中概率 1）
#   n=2 (节点20)：在 [1,2] 随机以 1/2 概率替换 -> 10 和 20 各占 1/2
#   n=3 (节点30)：在 [1,3] 随机以 1/3 概率替换 -> 30 占 1/3，10 和 20 各占 (1/2)*(2/3) = 1/3。
#
# 【复杂度分析】
# 时间复杂度：初始化 O(1)，每次 getRandom 为 O(L)（L 为链表长度）；空间复杂度：O(1)。
# ============================================================================

# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def __init__(self, head: Optional[ListNode]):
        self.head = head

    def getRandom(self) -> int:
        n = ans = 0
        head = self.head
        while head:
            # 每走过一个节点，将样本计数 n 加 1
            n += 1
            # 在 [1, n] 闭区间等概率随机取整数 x
            x = random.randint(1, n)
            if n == x:
                # 以 1/n 的概率将当前节点值保留到蓄水池答案中
                ans = head.val
            head = head.next
        return ans


# Your Solution object will be instantiated and called as such:
# obj = Solution(head)
# param_1 = obj.getRandom()
