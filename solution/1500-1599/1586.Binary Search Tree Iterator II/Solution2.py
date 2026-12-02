# ============================================================================
# 1586. 二叉搜索树迭代器 II - 方法二：显式栈中序遍历 + 数组
#
# 【算法思路】
# 1. 当节点数达 10^5 且树退化为左链时，递归中序可能导致调用栈溢出，因此改用显式栈模拟中序遍历。
# 2. 栈帧记录 (node, state)：首次弹出 (state == 0) 时依次压入 (node, 1) 与左子节点 (node.left, 0)；再次弹出 (state == 1) 时将 node.val 写入 nums 并压入右子节点 (node.right, 0)。
# 3. 遍历结束后得到有序数组 nums，指针 i 初值为 -1，前进与回退操作均为 O(1) 下标移动。
#
# 【图示推演】
# BST: 7 的左子为 3，右子为 15 -> 初始栈 [(7, 0)]
# 弹 (7,0) -> 压 (7,1), (3,0) -> 弹 (3,0) -> 压 (3,1), (null,0)
# 弹 (3,1) -> nums=[3] -> 弹 (7,1) -> nums=[3,7], 压 (15,0)
# 最终 nums = [3, 7, 15]，指针 i 在数组上 O(1) 前进与回退
#
# 【复杂度分析】
# - 时间复杂度：构造 O(n)，单次 next/prev/hasNext/hasPrev 均为 O(1)。
# - 空间复杂度：O(n)，用于存储中序数组与显式栈。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class BSTIterator:
    def __init__(self, root: Optional[TreeNode]):
        self.nums = []
        # 显式栈存储 (节点, 状态)，0 表示首次访问，1 表示左子树已处理完
        stk = [(root, 0)]
        while stk:
            node, state = stk.pop()
            if node is None:
                continue
            if state == 0:
                # 先压回当前节点（状态 1），再压入左子节点以保证左-根-右顺序
                stk.append((node, 1))
                stk.append((node.left, 0))
                continue
            # 记录当前节点值后压入右子节点
            self.nums.append(node.val)
            stk.append((node.right, 0))
        self.i = -1

    def hasNext(self) -> bool:
        return self.i < len(self.nums) - 1

    def next(self) -> int:
        self.i += 1
        return self.nums[self.i]

    def hasPrev(self) -> bool:
        return self.i > 0

    def prev(self) -> int:
        self.i -= 1
        return self.nums[self.i]


# Your BSTIterator object will be instantiated and called as such:
# obj = BSTIterator(root)
# param_1 = obj.hasNext()
# param_2 = obj.next()
# param_3 = obj.hasPrev()
# param_4 = obj.prev()
