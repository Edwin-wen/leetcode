# ============================================================================
# 2385. 感染二叉树需要的总时间 - 方法二：显式栈
# 【算法思路】
# 当二叉树退化为长度 10^5 的链时，递归 DFS 可能导致调用栈溢出，因此用显式栈迭代完成建图与求最大深度。
# 第一趟显式栈先序遍历二叉树并建立无向邻接表 g；第二趟显式栈从 start 出发模拟后序遍历（state=0 入栈子节点，state=1 汇总子节点最大深度 + 1）。
# 【图示推演】
# 显式栈后序状态流转 (node, fa, state)：
#   弹出 (u, fa, 0) -> 重新压入 (u, fa, 1)，再压入所有非 fa 邻接点 (v, u, 0)
#   当所有子节点 v 计算完 dist[v] 后，弹出 (u, fa, 1)
#   更新 dist[u] = max(1 + dist[v])，最终返回 dist[start]
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点入栈出栈常数次，每条边遍历常数次。
# 空间复杂度：O(n)，用于存储邻接表、显式栈及距离映射 dist。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def amountOfTime(self, root: Optional[TreeNode], start: int) -> int:
        g = defaultdict(list)
        stk = [(root, None)]
        while stk:
            node, fa = stk.pop()
            if node is None:
                continue
            if fa:
                # 显式栈遍历二叉树并构建无向邻接表
                g[node.val].append(fa.val)
                g[fa.val].append(node.val)
            stk.append((node.right, node))
            stk.append((node.left, node))

        dist = {}
        walk = [(start, -1, 0)]
        while walk:
            node, fa, state = walk.pop()
            nxts = g[node]
            if state == 0:
                # 首次访问压入退出标记 state=1，再逆序压入邻接点
                walk.append((node, fa, 1))
                for nxt in reversed(nxts):
                    if nxt != fa:
                        walk.append((nxt, node, 0))
                continue
            best = 0
            for nxt in nxts:
                if nxt != fa:
                    # 后序回溯时取各分支最大深度加 1 存入 dist
                    best = max(best, 1 + dist[nxt])
            dist[node] = best
        return dist[start]
