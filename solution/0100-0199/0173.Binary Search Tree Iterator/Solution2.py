# ============================================================================
# 173. 二叉搜索树迭代器 - 方法二：栈迭代
#
# 【算法思路】
# 使用显式栈模拟递归中序遍历，实现「按需懒加载」：栈中仅保存当前路径上尚未访问的祖先及左链节点，空间降至 O(h)。
# 构造时从 root 出发一路向左压栈，栈顶即为整棵树的最小节点。
# 调用 next() 时弹出栈顶 cur；接着若 cur 存在右子树，则将 cur.right 及其沿途所有左子节点压栈，以保证新栈顶恰好是下一个中序后继，最后返回 cur.val。
# hasNext() 只需判断栈是否非空。
#
# 【图示推演】
# BST: [7, 3, 15, null, null, 9, 20]
#   构造沿左链入栈: stack = [7, 3]
#   next(): 弹出 3 (无右子) -> 返回 3, stack = [7]
#   next(): 弹出 7 (有右子 15) -> 沿 15 左链入栈 [15, 9] -> 返回 7, stack = [15, 9]
#   hasNext(): stack 非空 -> true
#
# 【复杂度分析】
# 时间复杂度：构造均摊、next() 均摊均为 O(1)（每个节点至多入栈、出栈各一次），hasNext() 为 O(1)。
# 空间复杂度：O(h)，其中 h 为二叉搜索树的高度，栈内最多同时存在 h 个节点。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class BSTIterator:
    def __init__(self, root: TreeNode):
        self.stack = []
        # 初始将根节点的左边界全部入栈，使栈顶为最小元素
        while root:
            self.stack.append(root)
            root = root.left

    def next(self) -> int:
        # 弹出栈顶作为当前访问元素
        cur = self.stack.pop()
        node = cur.right
        # 将当前元素右子树的最左路径压栈，供后续迭代使用
        while node:
            self.stack.append(node)
            node = node.left
        return cur.val

    def hasNext(self) -> bool:
        return len(self.stack) > 0


# Your BSTIterator object will be instantiated and called as such:
# obj = BSTIterator(root)
# param_1 = obj.next()
# param_2 = obj.hasNext()
