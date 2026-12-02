# ============================================================================
# 606. 根据二叉树创建字符串 - 方法一：递归前序遍历
#
# 【算法思路】
# 按前序遍历构造带括号的字符串，根据左右子树的空缺情况分四类处理：
# 1. 空节点返回空串；2. 叶子节点只返回节点值；3. 仅右子树为空时，只需用括号包裹左子树；4. 否则无论左子树是否为空，均先写括号包左子树，再写括号包右子树（左空右非空时自然保留 ()）。
#
# 【图示推演】
# 示例 root = [1, 2, 3, null, 4]:
#       1
#      ╱ ╲
#     2   3
#      ╲
#       4
#   dfs(4) = 「4」
#   dfs(2) = 「2() (4)」 -> 「2()(4)」 (左空右非空保留空括号)
#   dfs(3) = 「3」
#   dfs(1) = 「1(2()(4))(3)」
#
# 【复杂度分析】
# 时间复杂度 O(n)（若每次拼接产生新串最坏 O(n^2)，使用可变缓冲写入为 O(n)），空间复杂度 O(n)，其中 n 为节点数。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def tree2str(self, root: Optional[TreeNode]) -> str:
        def dfs(root):
            # 空节点返回空字符串
            if root is None:
                return ''
            # 叶子节点无须括号，直接返回字符串形式的值
            if root.left is None and root.right is None:
                return str(root.val)
            # 仅右子树为空时省略右括号对
            if root.right is None:
                return f'{root.val}({dfs(root.left)})'
            # 右子树非空时同时格式化左、右子树括号
            return f'{root.val}({dfs(root.left)})({dfs(root.right)})'

        return dfs(root)
