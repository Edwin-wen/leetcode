# ============================================================================
# 2368. 受限条件下可到达节点的数目 - 方法三：显式栈 DFS
#
# 【算法思路】
# 当树退化为长度为 n = 10^5 的链时，递归 DFS 可能导致栈溢出，因此改用显式栈模拟深度优先遍历。
# 同样先将受限节点标记在 vis 中，初始将 0 压栈；循环弹栈，若未访问则标记已访问、答案加一，并将所有未访问邻居压栈。
#
# 【图示推演】
# 示例：n = 7, restricted = [4, 5]
#   初始 vis={4, 5}, stk=[0], ans=0
#   弹 0 -> 标访 ans=1, 压 1 | 弹 1 -> 标访 ans=2, 压 2, 3
#   弹 3 -> 标访 ans=3 | 弹 2 -> 标访 ans=4 -> 栈空返回 4
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点与边至多处理一次。
# 空间复杂度：O(n)，用于邻接表、访问数组和显式栈。
# ============================================================================

class Solution:
    def reachableNodes(
        self, n: int, edges: list[list[int]], restricted: list[int]
    ) -> int:
        g = [[] for _ in range(n)]
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        vis = [False] * n
        for i in restricted:
            # 受限节点预先标记为已访问
            vis[i] = True
        ans = 0
        stk = [0]
        while stk:
            # 显式栈弹栈实现非递归 DFS
            i = stk.pop()
            if vis[i]:
                continue
            vis[i] = True
            ans += 1
            for j in g[i]:
                # 将未访问的邻居节点压栈
                if not vis[j]:
                    stk.append(j)
        return ans
