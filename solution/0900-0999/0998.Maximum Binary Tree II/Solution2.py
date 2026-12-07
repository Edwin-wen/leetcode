# ============================================================================
# 998. 最大二叉树 II - 方法二：迭代
# 【题目描述】
# 最大树 定义：一棵树，并满足：其中每个节点的值都大于其子树中的任何其他值。
#
# 给你最大树的根节点 root 和一个整数 val 。
#
# 就像 之前的问题 那样，给定的树是利用 Construct(a) 例程从列表 a（root = Construct(a)）递归地构建的：
#
# - 如果 a 为空，返回 null 。
#
# - 否则，令 a[i] 作为 a 的最大元素。创建一个值为 a[i] 的根节点 root 。
#
# - root 的左子树将被构建为 Construct([a[0], a[1], ..., a[i - 1]]) 。
#
# - root 的右子树将被构建为 Construct([a[i + 1], a[i + 2], ..., a[a.length - 1]]) 。
#
# - 返回 root 。
#
# 请注意，题目没有直接给出 a ，只是给出一个根节点 root = Construct(a) 。
#
# 假设 b 是 a 的副本，并在末尾附加值 val。题目数据保证 b 中的值互不相同。
#
# 返回 Construct(b) 。
#
# 示例 1：
#
# [图示见题面][图示见题面]
#
# 输入：root = [4,1,3,null,null,2], val = 5
# 输出：[5,4,null,1,3,null,null,2]
# 解释：a = [1,4,2,3], b = [1,4,2,3,5]
#
# 示例 2：
#
# [图示见题面][图示见题面]
#
# 输入：root = [5,2,4,null,1], val = 3
# 输出：[5,2,4,null,1,null,3]
# 解释：a = [2,1,5,4], b = [2,1,5,4,3]
#
# 示例 3：
#
# [图示见题面][图示见题面]
#
# 输入：root = [5,2,3,null,1], val = 4
# 输出：[5,2,4,null,1,3]
# 解释：a = [2,1,5,3], b = [2,1,5,3,4]
#
# 提示：
#
# - 树中节点数目在范围 [1, 100] 内
#
# - 1 <= Node.val <= 100
#
# - 树中的所有值 互不相同
#
# - 1 <= val <= 100
#
# 【算法思路】
# 若 val 大于根节点值，直接构造新根并将原 root 接为其左子树；否则沿着右链不断向下移动指针 curr，直到 curr.right 为空或 curr.right.val < val。
# 此时将原 curr.right 挂到新节点 node 的左子树位置（因为它在数组中位于 val 左侧），再令 curr.right = node 即可完成插入。
# 【图示推演】
# 示例：root = [5, 2, 3, null, 1], val = 4
#   root=5 > 4，curr=5，其右孩子 3 < 4，停止循环
#   令 node(4).left = 3，再令 5.right = node(4)
#   最终右链变为 5 -> 4(left: 3)
# 【复杂度分析】
# 时间复杂度：O(h)，h 为右链长度（最坏 O(n)）。空间复杂度：O(1)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def insertIntoMaxTree(
        self, root: Optional[TreeNode], val: int
    ) -> Optional[TreeNode]:
        # val 大于根节点时直接成为新根
        if root.val < val:
            return TreeNode(val, root)
        curr = root
        node = TreeNode(val)
        # 沿右链迭代寻找插入点
        while curr.right and curr.right.val > val:
            curr = curr.right
        # 将原右子树挂在新节点左侧并接入右链
        node.left = curr.right
        curr.right = node
        return root
