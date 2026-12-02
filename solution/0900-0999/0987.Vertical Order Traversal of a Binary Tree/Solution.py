# ============================================================================
# 987. 二叉树的垂序遍历 - 方法一：DFS + 排序
# 【算法思路】
# 通过深度优先搜索遍历整棵二叉树，记录每个节点的 (col, row, val) 三元组，其中左子节点坐标为 (row + 1, col - 1)，右子节点为 (row + 1, col + 1)。
# 收集完毕后按 (col, row, val) 三关键字升序排序，再顺序扫描将相同列号的节点值归入同一列表即可。
# 【图示推演】
# 示例：root = [3, 9, 20, null, null, 15, 7]
#   坐标收集：3:(0,0), 9:(1,-1), 20:(1,1), 15:(2,0), 7:(2,2)
#   按 (col,row,val) 排序：(-1,1,9), (0,0,3), (0,2,15), (1,1,20), (2,2,7)
#   按 col 分组输出：[[9], [3, 15], [20], [7]]
# 【复杂度分析】
# 时间复杂度：O(n log n)，瓶颈在于对 n 个节点三元组进行排序。空间复杂度：O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def verticalTraversal(self, root: Optional[TreeNode]) -> list[list[int]]:
        def dfs(root: Optional[TreeNode], i: int, j: int):
            if root is None:
                return
            # 记录节点的 (列, 行, 值) 元组
            nodes.append((j, i, root.val))
            dfs(root.left, i + 1, j - 1)
            dfs(root.right, i + 1, j + 1)

        nodes = []
        dfs(root, 0, 0)
        # 元组默认按列、行、值字典序升序排列
        nodes.sort()
        ans = []
        prev = -2000
        for j, _, val in nodes:
            # 列号发生变化时新建一个分组
            if prev != j:
                ans.append([])
                prev = j
            ans[-1].append(val)
        return ans
