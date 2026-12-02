# ============================================================================
# 109. 有序链表转换二叉搜索树 - 方法一：链表转数组 + 二分分治
#
# 【算法思路】
# 单链表无法按 O(1) 时间随机访问中点，若每层用快慢指针寻找中点时间复杂度将退化为 O(n log n)。
# 先线性遍历链表，将所有节点值顺序存入数组 nums（以 O(n) 空间换取 O(1) 随机访问）：
# 1. 随后转化为「有序数组转平衡 BST」问题，定义 dfs(i, j) 处理子区间 [i, j]；
# 2. 若 i > j 返回空，否则取中点 mid = (i + j) >> 1 作为根，递归构建 [i, mid - 1] 与 [mid + 1, j]。
#
# 【图示推演】
# 以 head = [-10, -3, 0, 5, 9] 为例：
# 步骤 1：收集链表值 -> nums = [-10, -3, 0, 5, 9]
# 步骤 2：二分递归建树：
#         [0, 4] mid=2 -> 根 0
#        ╱                 ╲
#   [0, 1] mid=0 -> -10   [3, 4] mid=3 -> 5
#       ╲                       ╲
#     [1, 1] -> -3            [4, 4] -> 9
#
# 【复杂度分析】
# 时间复杂度：O(n)，链表转数组 O(n)，分治建树每个元素访问一次 O(n)；空间复杂度：O(n)，数组 nums 占用 O(n) 空间，递归栈 O(log n)。
# ============================================================================

# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def sortedListToBST(self, head: Optional[ListNode]) -> Optional[TreeNode]:
        def dfs(i: int, j: int) -> Optional[TreeNode]:
            # 空区间返回 None
            if i > j:
                return None
            # 取中点构建平衡左右子树
            mid = (i + j) >> 1
            l, r = dfs(i, mid - 1), dfs(mid + 1, j)
            return TreeNode(nums[mid], l, r)

        nums = []
        # 先将单链表元素顺序导出至列表 nums
        while head:
            nums.append(head.val)
            head = head.next
        return dfs(0, len(nums) - 1)
