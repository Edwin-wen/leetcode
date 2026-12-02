# ============================================================================
# 637. 二叉树的层平均值 - 方法二：DFS
#
# 【算法思路】
# 在深度优先遍历时携带当前深度 i，用数组 s 和 cnt 分别累计每一层的节点值总和与节点个数。
# 首次到达深度 i（即 len(s) == i）时追加新层条目，否则在对应下标处累加；遍历完成后逐层计算 s[i] / cnt[i] 即为各层平均值。
#
# 【图示推演】
# root = [3, 9, 20, null, null, 15, 7]
#   dfs(3,  0): s=[3],       cnt=[1]
#   dfs(9,  1): s=[3, 9],    cnt=[1, 1]
#   dfs(20, 1): s=[3, 29],   cnt=[1, 2]
#   dfs(15, 2) & dfs(7, 2): s=[3, 29, 22], cnt=[1, 2, 2]
# 逐层相除 => [3.0, 14.5, 11.0]
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)（最坏递归深度与层数组），其中 n 为二叉树节点数。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def averageOfLevels(self, root: Optional[TreeNode]) -> list[float]:
        def dfs(root, i):
            if root is None:
                return
            # 首次抵达第 i 层时创建 [节点和, 节点数] 二元组
            if len(s) == i:
                s.append([root.val, 1])
            else:
                # 更新第 i 层的累计节点和与节点数量
                s[i][0] += root.val
                s[i][1] += 1
            dfs(root.left, i + 1)
            dfs(root.right, i + 1)

        s = []
        dfs(root, 0)
        # 遍历所有层计算均值列表
        return [a / b for a, b in s]
