# ============================================================================
# 538. 把二叉搜索树转换为累加树 - 方法三：显式栈反中序遍历
#
# 【算法思路】
# 当树退化为长度为 10^4 的右侧单链时，递归反中序遍历存在栈溢出风险；改用显式栈模拟「右-根-左」遍历顺序。
# 栈中存储 (node, state)：state == 0 表示首次访问，先压入 (node, 1) 再压入右孩子 (node.right, 0)，确保右子树先被处理；
# 当弹出 state == 1 的节点时，右子树中所有更大值均已累加进 s，此时更新 s += node.val、写回 node.val = s，再压入左孩子 (node.left, 0)。
#
# 【图示推演】
# 示例：root = [1, 0, 2]，初始栈 [(1, 0)], s = 0
# 弹 (1,0) -> 压 (1,1), (2,0); 弹 (2,0) -> 压 (2,1)
# 弹 (2,1) -> s=2, 2.val=2; 弹 (1,1) -> s=3, 1.val=3, 压 (0,0)
# 弹 (0,0) -> 压 (0,1); 弹 (0,1) -> s=3, 0.val=3 -> 返回原树根
#
# 【复杂度分析】
# - 时间复杂度：O(n)，每个节点至多入栈和出栈各两次。
# - 空间复杂度：O(n)，显式栈最多同时保存 O(n) 个节点状态帧。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def convertBST(self, root: TreeNode) -> TreeNode:
        s = 0
        # 显式栈存储 (节点, 状态)，0 为展开右子树，1 为结算节点
        stk = [(root, 0)]
        while stk:
            node, state = stk.pop()
            if node is None:
                continue
            # state==0 时将自身以 state=1 压回，并压入右子节点
            if state == 0:
                stk.append((node, 1))
                stk.append((node.right, 0))
                continue
            # state==1 时将原值累加进 s 并写回，再压入左子节点
            s += node.val
            node.val = s
            stk.append((node.left, 0))
        return root
