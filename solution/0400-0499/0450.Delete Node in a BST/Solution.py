# ============================================================================
# 450. 删除二叉搜索树中的节点 - 方法一：递归删除
#
# 【题目描述】
# 给定一个二叉搜索树的根节点 root 和一个值 key，删除二叉搜索树中的 key 对应的节点，并保证二叉搜索树的性质不变。返回二叉搜索树（有可能被更新）的根节点的引用。
#
# 一般来说，删除节点可分为两个步骤：
#
# - 首先找到需要删除的节点；
#
# - 如果找到了，删除它。
#
# 示例 1:
#
# [图示见题面]
#
# 输入：root = [5,3,6,2,4,null,7], key = 3
# 输出：[5,4,6,2,null,null,7]
# 解释：给定需要删除的节点值是 3，所以我们首先找到 3 这个节点，然后删除它。
# 一个正确的答案是 [5,4,6,2,null,null,7], 如下图所示。
# 另一个正确答案是 [5,2,6,null,4,null,7]。
#
# [图示见题面]
#
# 示例 2:
#
# 输入: root = [5,3,6,2,4,null,7], key = 0
# 输出: [5,3,6,2,4,null,7]
# 解释: 二叉树不包含值为 0 的节点
#
# 示例 3:
#
# 输入: root = [], key = 0
# 输出: []
#
# 提示:
#
# - 节点数的范围 [0, 10^4].
#
# - -10^5 <= Node.val <= 10^5
#
# - 节点值唯一
#
# - root 是合法的二叉搜索树
#
# - -10^5 <= key <= 10^5
#
# 进阶： 要求算法时间复杂度为 O(h)，h 为树的高度。
#
# 【算法思路】
# 利用二叉搜索树性质定位目标节点：若 root.val > key 则递归进入左子树删除；若 root.val < key 则递归进入右子树删除。
# 当 root.val == key 时分情况处理：若缺失左子树或右子树，直接返回非空一侧顶替原节点（双空返回 null）。
# 若左右子树均存在，可找到右子树中最左节点（即中序后继），将原左子树整体挂到该最左节点的左指针下，再用右子树根节点顶替被删除节点（或用后继值覆盖当前节点后在右子树中递归删除该后继）。
#
# 【图示推演】
# 以 root = [5,3,6,2,4,null,7], key = 3 为例：
#     5              5
#    ╱ ╲    删3     ╱ ╲
#   3   6  =====>  4   6
#  ╱ ╲   ╲        ╱     ╲
# 2   4   7      2       7
# 定位到 3 时左右均非空，右子树 4 的最左节点为 4，将 3 的左子树 2 挂到 4 的左侧，返回 4 顶替 3。
#
# 【复杂度分析】
# 时间复杂度：O(H)，其中 H 为二叉搜索树的高度，每次沿着树高向下查找并调整指针。
# 空间复杂度：O(H)，递归调用栈深度不超过树的高度 H。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def deleteNode(self, root: Optional[TreeNode], key: int) -> Optional[TreeNode]:
        if root is None:
            return None
        # 依据 key 与当前节点值大小比较，递归进入对应子树
        if root.val > key:
            root.left = self.deleteNode(root.left, key)
            return root
        if root.val < key:
            root.right = self.deleteNode(root.right, key)
            return root
        # 缺左子树或缺右子树时，直接返回另一侧子树完成删除
        if root.left is None:
            return root.right
        if root.right is None:
            return root.left
        node = root.right
        # 找到右子树最左端节点并将原左子树挂接上去，最后返回右子树根
        while node.left:
            node = node.left
        node.left = root.left
        root = root.right
        return root
