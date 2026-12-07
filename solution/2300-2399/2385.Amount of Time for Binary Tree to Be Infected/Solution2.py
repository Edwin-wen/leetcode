# ============================================================================
# 2385. 感染二叉树需要的总时间 - 方法二：显式栈
# 【题目描述】
# 给你一棵二叉树的根节点 root ，二叉树中节点的值 互不相同 。另给你一个整数 start 。在第 0 分钟，感染 将会从值为 start 的节点开始爆发。
#
# 每分钟，如果节点满足以下全部条件，就会被感染：
#
# - 节点此前还没有感染。
#
# - 节点与一个已感染节点相邻。
#
# 返回感染整棵树需要的分钟数。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [1,5,3,null,4,10,6,9,2], start = 3
# 输出：4
# 解释：节点按以下过程被感染：
# - 第 0 分钟：节点 3
# - 第 1 分钟：节点 1、10、6
# - 第 2 分钟：节点5
# - 第 3 分钟：节点 4
# - 第 4 分钟：节点 9 和 2
# 感染整棵树需要 4 分钟，所以返回 4 。
#
# 示例 2：
#
# [图示见题面]
#
# 输入：root = [1], start = 1
# 输出：0
# 解释：第 0 分钟，树中唯一一个节点处于感染状态，返回 0 。
#
# 提示：
#
# - 树中节点的数目在范围 [1, 10^5] 内
#
# - 1 <= Node.val <= 10^5
#
# - 每个节点的值 互不相同
#
# - 树中必定存在值为 start 的节点
#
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
