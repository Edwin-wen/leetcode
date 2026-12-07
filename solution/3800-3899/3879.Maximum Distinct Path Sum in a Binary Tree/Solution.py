# ============================================================================
# 3879. 二叉树中的最大不同路径和 - 方法一：DFS + 哈希表
# 【算法思路】
# 由于路径可以在任意节点起止且不必经过根节点，先用一次 DFS 将二叉树转为无向邻接表 g，记录每个节点的父节点及左右子节点。
# 随后枚举每个节点作为起点，用第二次 DFS 向相邻节点扩展，并用哈希集合 vis 记录当前路径上已出现的节点值以保证值互异，回溯时撤销访问并维护最大路径和。
# 【图示推演】
# 以 root = [1, -2, 5, null, null, 3, 5] 为例：
#   建图：1 ── (-2), 1 ── 5, 5 ── 3, 5 ── 5(右)
#   从节点 1 出发：vis={1} -> 进入 5(vis={1,5}) -> 进入 3(vis={1,5,3})，和为 1+5+3=9
#   从 5 尝试进入右子节点 5 时，因 5 已在 vis 中直接返回 0；最终最大路径和为 9
# 【复杂度分析】
# 时间复杂度：O(n^2)，其中 n 为二叉树节点数；空间复杂度：O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def maxSum(self, root: Optional[TreeNode]) -> int:
        def dfs(node, p):
            if node is None:
                return
            # 将父节点与左右子节点加入当前节点的邻接表
            g[node].append(p)
            g[node].append(node.left)
            g[node].append(node.right)
            dfs(node.left, node)
            dfs(node.right, node)

        def dfs2(node):
            # 空节点或节点值已在当前路径出现，停止扩展
            if node is None or node.val in vis:
                return 0
            vis.add(node.val)
            res = node.val
            best = 0
            for nxt in g[node]:
                # 向各相邻节点递归搜索，取能延伸出的最大后缀和
                best = max(best, dfs2(nxt))
            # 回溯撤销当前节点值的访问标记
            vis.remove(node.val)
            res += best
            return res

        g = defaultdict(list)
        dfs(root, None)
        vis = set()
        ans = -inf
        for node in g:
            # 枚举每个节点作为起点，更新全局最大路径和
            ans = max(ans, dfs2(node))
            vis.clear()
        return ans
