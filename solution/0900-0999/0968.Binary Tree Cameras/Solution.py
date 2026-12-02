# ============================================================================
# 968. 监控二叉树 - 方法一：动态规划（树形 DP）
#
# 【算法思路】
# 每个节点上的摄像头可监控自身、父节点和直接子节点，求覆盖整棵树所需的最少摄像头数。
# 自底向上递归返回当前子树在三种状态下的最少摄像头数：(a) 当前节点安装摄像头；(b) 当前节点无摄像头但被子节点监控；(c) 当前节点无摄像头且未被子节点监控（留待父节点覆盖）。
# 根节点没有父节点，因此最终不能处于状态 c，答案取根节点的 min(a, b)。
#
# 【图示推演】
# 以示例 1 [0,0,null,0,0] 为例（记叶节点为 L，其父为 P，根为 R）：
#   叶节点 L：左右空子树返回 (inf,0,0) -> a=1, b=inf, c=0 => (1, inf, 0)
#   节点 P（两叶为子）：
#     a = 1 + min(L) + min(R) = 1 + 0 + 0 = 1
#     b = min(1+inf, inf+1, 1+1) = 2
#     c = inf + inf = inf => (1, 2, inf)
#   根节点 R（左子 P=(1,2,inf), 右空=(inf,0,0)）：
#     a = 1 + 1 + 0 = 2, b = 1 + 0 = 1, c = 2 + 0 = 2
#   最终取 min(a, b) = min(2, 1) = 1。
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数（递归栈深最坏 O(n)）。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def minCameraCover(self, root: Optional[TreeNode]) -> int:
        def dfs(root):
            # 空节点不可安装摄像头，a 返回 inf，b 和 c 返回 0
            if root is None:
                return inf, 0, 0
            la, lb, lc = dfs(root.left)
            ra, rb, rc = dfs(root.right)
            # a：当前节点装摄像头，左右子树取各自最小代价之和加 1
            a = min(la, lb, lc) + min(ra, rb, rc) + 1
            # b：当前节点被子节点覆盖，枚举左装、右装或双装三种组合
            b = min(la + rb, lb + ra, la + ra)
            # c：当前节点未被子覆盖，等待父节点覆盖，两子树需取状态 b
            c = lb + rb
            return a, b, c

        a, b, _ = dfs(root)
        # 根节点没有父节点，不能处于状态 c，返回 min(a, b)
        return min(a, b)
