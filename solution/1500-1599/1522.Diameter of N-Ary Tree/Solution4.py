# ============================================================================
# 1522. N 叉树的直径 - 方法四：建图 + 两次显式栈
# 【算法思路】
# 用显式栈遍历 N 叉树构建无向邻接表 g，避免建图阶段递归过深。
# 随后用显式栈实现两次最远点搜索：第一次从 root 找到最远节点 nxt，第二次从 nxt 出发求得的最远距离即为树的直径。
# 【图示推演】
# 以树 1 -> [3(->5,6), 2] 为例：
#   显式栈建无向边: 1-3, 1-2, 3-5, 3-6
#   farthest(1): 弹出并扩展得到最远点 nxt=5 (dist=2)
#   farthest(5): 弹出并扩展得到最远距离 best=3 (路径 5-3-1-2) -> 返回 3。
# 【复杂度分析】
# 时间复杂度：O(n)，建图与两次迭代搜索均访问每个节点一次。
# 空间复杂度：O(n)，用于存储无向图、访问集合与显式栈。
# ============================================================================

"""
# Definition for a Node.
class Node:
    def __init__(self, val=None, children=None):
        self.val = val
        self.children = children if children is not None else []
"""


class Solution:
    def diameter(self, root: 'Node') -> int:
        """
        :type root: 'Node'
        :rtype: int
        """
        if root is None:
            return 0
        g = defaultdict(list)
        seen = {root}
        stk = [root]
        while stk:
            u = stk.pop()
            for child in u.children:
                if child is None or child in seen:
                    continue
                seen.add(child)
                # 显式栈遍历 N 叉树并建立无向边
                g[u].append(child)
                g[child].append(u)
                stk.append(child)

        def farthest(start):
            vis = {start}
            walk = [(start, 0)]
            best, node = 0, start
            while walk:
                u, t = walk.pop()
                if t > best:
                    best, node = t, u
                for v in g[u]:
                    if v not in vis:
                        vis.add(v)
                        walk.append((v, t + 1))
            return best, node

        # 第一次迭代搜索从根出发找最远端点
        _, nxt = farthest(root)
        # 第二次迭代搜索从最远端点出发求直径
        ans, _ = farthest(nxt)
        return ans
