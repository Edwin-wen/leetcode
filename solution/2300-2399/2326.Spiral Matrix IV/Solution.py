# ============================================================================
# 2326. 螺旋矩阵 IV - 方法一：方向数组模拟
# 【算法思路】
# 初始化 m x n 矩阵 ans 全部填充为 -1，用 dirs = {0, 1, 0, -1, 0} 表示顺时针右、下、左、上四个方向。
# 从 (0, 0) 出发遍历链表：将当前节点值写入 ans[i][j] 并推进 head；若链表已空则立即结束（剩余格子自动保持 -1）。
# 否则按当前方向 k 探测下一格 (x, y)，若越界或已被填充（ans[x][y] != -1），则顺时针转向 k = (k + 1) % 4 直至找到合法下一格。
# 【图示推演】
# m = 3, n = 5, head = [3,0,2,6,8,1,7,9,4,2,5,5,0]
# 向右填第0行: [3, 0, 2, 6, 8] -> 右越界转向向下
# 向下填第4列: [1, 7]          -> 下越界转向向左
# 向左填第2行: [9, 4, 2, 5]    -> 左越界转向向上 -> 填 5 -> 向右填 0 -> 链表结束
# 剩余未访问格保持 -1: [[3,0,2,6,8],[5,0,-1,-1,1],[5,2,4,9,7]]
# 【复杂度分析】
# 时间复杂度：O(m * n)，每个格子最多填充一次，转向总次数不超过 O(m * n)。
# 空间复杂度：O(1)（不计返回矩阵 ans 本身）。
# ============================================================================

# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def spiralMatrix(self, m: int, n: int, head: Optional[ListNode]) -> list[list[int]]:
        # 初始化 m x n 矩阵为 -1
        ans = [[-1] * n for _ in range(m)]
        i = j = k = 0
        dirs = (0, 1, 0, -1, 0)
        while 1:
            # 写入当前节点值并后移链表指针
            ans[i][j] = head.val
            head = head.next
            if head is None:
                break
            while 1:
                x, y = i + dirs[k], j + dirs[k + 1]
                # 下一位置合法且未访问则移动，否则顺时针转向
                if 0 <= x < m and 0 <= y < n and ans[x][y] == -1:
                    i, j = x, y
                    break
                k = (k + 1) % 4
        return ans
