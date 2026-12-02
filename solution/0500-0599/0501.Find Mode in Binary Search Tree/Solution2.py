# ============================================================================
# 501. 二叉搜索树中的众数 - 方法二：显式栈中序遍历
#
# 【算法思路】
# 在链表形态的深树上递归可能引发栈溢出，因此改用显式栈模拟状态机（0 表示待展开左子树，1 表示待处理当前节点并展开右子树）完成中序遍历。
# 当节点以状态 1 弹栈时按非降序列更新连续计数 cnt 与最大频次 mx，并在出现更大频次时重置结果集、相等时追加当前节点值。
#
# 【图示推演】
# 显式栈帧 (node, state)：
# 弹出 (node, 0) -> 压入 (node, 1) 与 (node->left, 0)（先左后己）
# 弹出 (node, 1) -> 更新 prev / cnt / mx / ans -> 再压入 (node->right, 0)
# 栈空时中序遍历结束，ans 即全部众数
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def findMode(self, root: TreeNode) -> list[int]:
        prev = None
        mx = cnt = 0
        ans = []
        stk = [(root, 0)]
        while stk:
            node, state = stk.pop()
            if node is None:
                continue
            # 首次弹出压回标记 1 并入栈左孩子以保证左根右顺序
            if state == 0:
                stk.append((node, 1))
                stk.append((node.left, 0))
                continue
            # 中序位置统计连续值计数并动态维护众数集合
            cnt = cnt + 1 if prev == node.val else 1
            if cnt > mx:
                ans = [node.val]
                mx = cnt
            elif cnt == mx:
                ans.append(node.val)
            prev = node.val
            # 最后压入右子树继续模拟中序遍历
            stk.append((node.right, 0))
        return ans
