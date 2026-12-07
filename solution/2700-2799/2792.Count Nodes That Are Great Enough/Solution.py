# ============================================================================
# 2792. 计算足够大的节点数 - 方法一：DFS + 大根堆
#
# 【算法思路】
# 一个节点是「足够大」的，当且仅当其真子树中至少有 k 个节点的值严格小于它（即真子树中第 k 小的值小于当前节点值）。
# 采用后序 DFS，为每棵子树维护一个容量上限为 k 的大根堆，保留子树中最小的至多 k 个值。
# 合并左右子树的大根堆后，若堆大小恰为 k 且堆顶小于当前节点值，则答案加 1；最后将当前节点值入堆并维持堆大小不超过 k。
#
# 【图示推演】
# root = [7, 6, 5, 4, 3, 2, 1], k = 2
#         7
#       ╱   ╲
#      6     5
#     ╱ ╲   ╱ ╲
#    4   3 2   1
# 节点 6: 合并子树堆得 {4, 3}，堆顶 4 < 6 -> ans=1，入堆后保留 {4, 3}
# 节点 5: 合并子树堆得 {2, 1}，堆顶 2 < 5 -> ans=2，入堆后保留 {2, 1}
# 节点 7: 合并左右堆得 {2, 1}，堆顶 2 < 7 -> ans=3
#
# 【复杂度分析】
# 时间复杂度 O(nk log k)，空间复杂度 O(nk)，其中 n 为二叉树节点数。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def countGreatEnoughNodes(self, root: Optional[TreeNode], k: int) -> int:
        def push(pq, x):
            # 用相反数入小根堆模拟大根堆，超出 k 个时弹出最大原值
            heappush(pq, x)
            if len(pq) > k:
                heappop(pq)

        def dfs(root):
            if root is None:
                return []
            # 后序递归获取左右子树中最小的至多 k 个节点值
            l, r = dfs(root.left), dfs(root.right)
            for x in r:
                push(l, x)
            # 若真子树已有 k 个节点且第 k 小值（-l[0]）小于当前节点值，则计入答案
            if len(l) == k and -l[0] < root.val:
                nonlocal ans
                ans += 1
            # 将当前节点值的相反数加入堆中并返回
            push(l, -root.val)
            return l

        ans = 0
        dfs(root)
        return ans
