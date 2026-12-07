# ============================================================================
# 530. 二叉搜索树的最小绝对差 - 方法二：显式栈迭代中序遍历
#
# 【题目描述】
# 给你一个二叉搜索树的根节点 root ，返回 树中任意两不同节点值之间的最小差值 。
#
# 差值是一个正数，其数值等于两值之差的绝对值。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [4,2,6,1,3]
# 输出：1
#
# 示例 2：
#
# [图示见题面]
#
# 输入：root = [1,0,48,null,null,12,49]
# 输出：1
#
# 提示：
#
# - 树中节点的数目范围是 [2, 10^4]
#
# - 0 <= Node.val <= 10^5
#
# 注意：本题与 783 https://leetcode.cn/problems/minimum-distance-between-bst-nodes/ 相同
#
# 【算法思路】
# 当节点数达 10^4 且树退化为单链时，递归中序遍历可能导致栈溢出；改用显式栈模拟状态机进行迭代中序遍历。
# 栈中每个元素保存 (node, state)：state == 0 表示首次访问，先压入 (node, 1) 再压入左孩子 (node.left, 0)；state == 1 表示左子树已完成遍历。
# 弹出 state == 1 的节点时，用当前节点值与前驱 pre 的差更新 ans，刷新 pre = node.val，再将右孩子 (node.right, 0) 压栈。
#
# 【图示推演】
# 示例：root = [4, 2, 6]，初始栈 [(4, 0)], pre = -inf
# 弹 (4,0) -> 压 (4,1), (2,0); 弹 (2,0) -> 压 (2,1), (null,0)
# 弹 (2,1) -> 更新 pre=2; 弹 (4,1) -> ans = 4-2 = 2, pre=4, 压 (6,0)
# 弹 (6,0) -> 压 (6,1); 弹 (6,1) -> ans = min(2, 6-4) = 2 -> 返回 2
#
# 【复杂度分析】
# - 时间复杂度：O(n)，每个节点最多入栈两次、出栈两次，n 为节点总数。
# - 空间复杂度：O(n)，显式栈最多同时存储 O(n) 个栈帧。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def getMinimumDifference(self, root: Optional[TreeNode]) -> int:
        pre = -inf
        ans = inf
        # 显式栈保存 (节点, 访问状态)，0 表示待展开左子树，1 表示待结算当前值
        stk = [(root, 0)]
        while stk:
            node, state = stk.pop()
            if node is None:
                continue
            # 首次访问先重压 (node, 1)，再压入左孩子使其先被处理
            if state == 0:
                stk.append((node, 1))
                stk.append((node.left, 0))
                continue
            # 结算当前节点与前驱 pre 的差值，更新 pre 后压入右孩子
            ans = min(ans, node.val - pre)
            pre = node.val
            stk.append((node.right, 0))
        return ans
