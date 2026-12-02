# ============================================================================
# 1973. 值等于子节点值之和的节点数量 - 方法二：显式栈迭代后序遍历
#
# 【算法思路】
# 1. 当树退化为深度达 10^5 的长链时，递归可能栈溢出；同时子树和最大可达 10^10，需用 64 位整数存储。
# 2. 使用显式栈存储 (node, state)：state=0 表示首次访问，先压入 (node, 1) 完成标记，再依次压入右、左子节点。
# 3. 弹出 state=1 时，左右子树和已计算完毕并存于哈希表 sub 中；判断 l + r == node.val 更新答案，再写入 sub[node] = node.val + l + r。
#
# 【图示推演】
# 栈状态流转（节点 3，左 2 右 1）：
#   弹出 (3,0) -> 压入 (3,1), (1,0), (2,0)
#   依次处理 2 和 1，写入 sub[2]=2, sub[1]=1
#   弹出 (3,1) -> l=2, r=1, l+r==3 (ans++) -> sub[3]=6
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点入栈、出栈各两次。
# 空间复杂度：O(n)，用于存储显式栈与子树和哈希表 sub。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def equalToDescendants(self, root: Optional[TreeNode]) -> int:
        ans = 0
        stk = [(root, 0)]
        sub = {}
        while stk:
            node, state = stk.pop()
            if node is None:
                continue
            # 首次访问：压入完成标记 1 及右、左子节点以实现后序遍历
            if state == 0:
                stk.append((node, 1))
                if node.right is not None:
                    stk.append((node.right, 0))
                if node.left is not None:
                    stk.append((node.left, 0))
                continue
            # 左右子树均已汇总，按节点 id 读取子树和
            l = sub[id(node.left)] if node.left is not None else 0
            r = sub[id(node.right)] if node.right is not None else 0
            # 比较子孙和与当前节点值并记录整棵子树和
            if l + r == node.val:
                ans += 1
            sub[id(node)] = node.val + l + r
        return ans
