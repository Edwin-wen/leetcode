# ============================================================================
# 742. 二叉树最近的叶节点 - 方法一：DFS 建无向图 + BFS 最短路
#
# 【算法思路】
# 距离节点 k 最近的叶节点可能在其子树中，也可能经过父节点走向其他分支。
# 因此先通过 DFS 遍历二叉树，把父子之间的边同时加入无向邻接表 g[node]（包含空指针占位，BFS 时判空跳过）。
# 接着找到值为 k 的节点作为起点入队进行 BFS，最先出队且左右孩子均为空（node.left == node.right）的节点即为最近叶节点。
#
# 【图示推演】
# root = [1, 2, 3, 4, null, null, null, 5, null, 6], k = 2
# 无向图边: 1<->2, 1<->3, 2<->4, 4<->5, 5<->6
# BFS 从 2 出发: 第 0 层 {2}; 第 1 层 {1, 4};
# 第 2 层从 1 到达叶子 3 (边数 2), 从 4 到达 5 -> 先弹出叶子 3 -> 返回 3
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
    def findClosestLeaf(self, root: Optional[TreeNode], k: int) -> int:
        def dfs(root: Optional[TreeNode], fa: Optional[TreeNode]):
            if root:
                # DFS 构建树节点的双向无向图邻接表 g
                g[root].append(fa)
                g[fa].append(root)
                dfs(root.left, root)
                dfs(root.right, root)

        g = defaultdict(list)
        dfs(root, None)
        # 以 val == k 的节点初始化 BFS 队列与访问集合
        q = deque(node for node in g if node and node.val == k)
        vis = set(q)
        while 1:
            node = q.popleft()
            if node:
                if node.left == node.right:
                    # 当左右孩子均为 None（即 node.left == node.right）时首次触达最近叶子
                    return node.val
                for nxt in g[node]:
                    if nxt not in vis:
                        vis.add(nxt)
                        q.append(nxt)
