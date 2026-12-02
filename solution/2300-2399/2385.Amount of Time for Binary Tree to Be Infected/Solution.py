# ============================================================================
# 2385. 感染二叉树需要的总时间 - 方法一：两次 DFS
# 【算法思路】
# 感染沿树的无向边每分钟向外扩散一层，因此感染整棵树的总时间等价于以 start 为根时树的最大深度（最远节点距离）。
# 第一次 DFS 遍历二叉树，将每条父子边双向写入无向邻接表 g；第二次从 start 出发做 DFS，传递父节点 fa 防止走回头路，递归求最大深度。
# 【图示推演】
# 以 root = [1,5,3,null,4,10,6,9,2], start = 3 为例：
#   建无向图后以 3 为起点扩散：
#   t=0: 3
#   t=1: 3 -> {1, 10, 6}
#   t=2: 1 -> {5}
#   t=3: 5 -> {4}
#   t=4: 4 -> {9, 2}  => 最远距离为 4
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为二叉树节点数，建图与求最远距离各遍历一次。
# 空间复杂度：O(n)，用于存储无向邻接表与递归调用栈。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def amountOfTime(self, root: Optional[TreeNode], start: int) -> int:
        def dfs(node: Optional[TreeNode], fa: Optional[TreeNode]):
            if node is None:
                return
            if fa:
                # 双向记录父子边，将二叉树转为无向图
                g[node.val].append(fa.val)
                g[fa.val].append(node.val)
            dfs(node.left, node)
            dfs(node.right, node)

        def dfs2(node: int, fa: int) -> int:
            ans = 0
            for nxt in g[node]:
                # 过滤父节点 fa，向相邻节点深入搜索
                if nxt != fa:
                    ans = max(ans, 1 + dfs2(nxt, node))
            return ans

        g = defaultdict(list)
        dfs(root, None)
        # 从 start 出发求整棵树的最大深度
        return dfs2(start, -1)
