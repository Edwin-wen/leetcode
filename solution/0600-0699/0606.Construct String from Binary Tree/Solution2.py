# ============================================================================
# 606. 根据二叉树创建字符串 - 方法二：显式栈前序遍历
#
# 【算法思路】
# 为避免深树递归栈溢出与反复拼接子串，使用显式栈配合状态机 (node, state) 模拟前序输出到单一字符串缓冲区：
# state=0 首次访问节点并写入值，若非叶子则写左括号并压入 (node, 1) 与左子节点；state=1 表示左子树结束，补右括号，若有右子树则再写左括号并压入 (node, 2) 与右子节点；state=2 补右子树闭括号。
#
# 【图示推演】
# 以 2 -> (null, 4) 为例:
#   弹出 (2, 0): 写入 「2(」, 压入 (2, 1), (null, 0)
#   弹出 (null, 0): 跳过
#   弹出 (2, 1): 写入 「)」 -> 形成 「2()」; 右子非空写入 「(」, 压入 (2, 2), (4, 0)
#   弹出 (4, 0): 叶子写入 「4」
#   弹出 (2, 2): 写入 「)」 -> 最终 「2()(4)」
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def tree2str(self, root: Optional[TreeNode]) -> str:
        parts = []
        # 显式栈存储 (节点, 状态) 二元组，初始压入根节点
        stk = [(root, 0)]
        while stk:
            node, state = stk.pop()
            # state=0：首次进入节点写入数值并展开左子树
            if state == 0:
                if node is None:
                    continue
                parts.append(str(node.val))
                # 叶子节点直接继续下一栈帧
                if node.left is None and node.right is None:
                    continue
                parts.append('(')
                stk.append((node, 1))
                stk.append((node.left, 0))
                continue
            # state=1：闭合左括号，若有右子树则继续开启右括号
            if state == 1:
                parts.append(')')
                if node.right is not None:
                    parts.append('(')
                    stk.append((node, 2))
                    stk.append((node.right, 0))
                continue
            # state=2：右子树全部写入完毕，补上右括号
            parts.append(')')
        return ''.join(parts)
