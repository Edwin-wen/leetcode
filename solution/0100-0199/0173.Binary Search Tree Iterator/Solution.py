# ============================================================================
# 173. 二叉搜索树迭代器 - 方法一：递归
#
# 【算法思路】
# 二叉搜索树（BST）的中序遍历序列恰好是严格递增序列。
# 在构造函数中一次性递归执行「左 -> 根 -> 右」中序遍历，将所有节点值按升序存入数组 vals，并初始化读取指针 cur = 0。
# next() 直接返回 vals[cur++]，hasNext() 判断 cur < vals.size()，单次调用均为严格 O(1)。
#
# 【图示推演】
# BST:     7
#         ╱ ╲
#        3   15
#           ╱  ╲
#          9   20
#   构造中序展平 -> vals = [3, 7, 9, 15, 20], cur = 0
#   next()->3 (cur=1), next()->7 (cur=2), hasNext()->true (2<5)
#
# 【复杂度分析】
# 时间复杂度：构造为 O(n)，next() 与 hasNext() 均为 O(1)。
# 空间复杂度：O(n)，需要数组存储树中全部 n 个节点的值。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class BSTIterator:
    def __init__(self, root: TreeNode):
        def inorder(root):
            if root:
                inorder(root.left)
                # 中序遍历收集升序节点值至 self.vals
                self.vals.append(root.val)
                inorder(root.right)

        self.cur = 0
        self.vals = []
        inorder(root)

    def next(self) -> int:
        # 读取当前位置的值并推进指针
        res = self.vals[self.cur]
        self.cur += 1
        return res

    def hasNext(self) -> bool:
        # 指针未抵达列表末尾即存在下一个元素
        return self.cur < len(self.vals)


# Your BSTIterator object will be instantiated and called as such:
# obj = BSTIterator(root)
# param_1 = obj.next()
# param_2 = obj.hasNext()
