# ============================================================================
# 2313. 二叉树中得到结果所需的最少翻转次数 - 方法一：树形 DP + 分情况讨论
# 【算法思路】
# 定义 dfs(root) 返回二元组 (a, b)，分别表示使以 root 为根的子树求值为 false(0) 与 true(1) 所需的最少叶子翻转次数。
# 空节点返回 (+inf, +inf)（方便 NOT 节点仅有一侧子节点时直接取 min）；叶节点 x ∈ {0,1} 返回 (x, x^1)。
# 对于内部运算节点（2=OR, 3=AND, 4=XOR, 5=NOT），先递归求左右子树的二元组，再按真值表组合得到当前节点的 (a, b)。
# 【图示推演】
# 示例: OR(2) 节点，左叶 1 -> (1, 0)，右叶 0 -> (0, 1)
#   使 OR 为 false: 需左右均为 false => a = l0 + r0 = 1 + 0 = 1
#   使 OR 为 true : 至少一侧为 true  => b = min(1+1, 0+0, 0+1) = 0
# 自底向上合并至根节点，按 result 取 a(false) 或 b(true)
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点仅被后序遍历访问一次。
# 空间复杂度：O(h)，h 为二叉树高度，最坏 O(n) 为递归栈空间。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def minimumFlips(self, root: Optional[TreeNode], result: bool) -> int:
        def dfs(root: Optional[TreeNode]) -> (int, int):
            if root is None:
                return inf, inf
            x = root.val
            if x in (0, 1):
                # 叶节点返回 (变0代价, 变1代价)
                return x, x ^ 1
            l, r = dfs(root.left), dfs(root.right)
            if x == 2:
                # OR(2) 节点合并左右子树真值代价
                return l[0] + r[0], min(l[0] + r[1], l[1] + r[0], l[1] + r[1])
            if x == 3:
                return min(l[0] + r[0], l[0] + r[1], l[1] + r[0]), l[1] + r[1]
            if x == 4:
                return min(l[0] + r[0], l[1] + r[1]), min(l[0] + r[1], l[1] + r[0])
            # NOT(5) 节点取非空子节点的相反真值代价
            return min(l[1], r[1]), min(l[0], r[0])

        return dfs(root)[int(result)]
