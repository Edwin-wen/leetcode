# ============================================================================
# 2646. 最小化旅行的价格总和 - 方法一：树形 DP
# 【算法思路】
# 树上任意两点间路径唯一。先对每次旅行 [start, end] 做一次 DFS，记录所有旅行累计经过每个节点 i 的次数 cnt[i]（不在目标路径上的分支回溯时减回）。
# 随后问题转化为树上打家劫舍：每个节点 i 原价总贡献为 a = cnt[i] * price[i]，减半后为 b = a / 2，且相邻节点不能同时减半。
# 以 0 为根执行树形 DP dfs2(i, fa) 返回 (不减半最小总价, 减半最小总价)：不减半时子节点可任选较优值，减半时子节点只能选不减半，最终取根的 min(a, b)。
# 【图示推演】
# 树 0-1-2, 1-3，price=[2,2,10,6]，trips=[[0,3],[2,1],[2,3]]：
#   统计路径经过次数: cnt = [1, 3, 2, 2]
#   各点 (原价, 半价): 0:(2,1), 1:(6,3), 2:(20,10), 3:(12,6)
#   树形 DP (以 0 为根): 节点 1 选原价(6)，其邻居 0,2,3 全选半价(1+10+6) -> 总价 23
# 【复杂度分析】
# 时间复杂度：O(m * n)，其中 m 为旅行次数，n 为树节点数。
# 空间复杂度：O(n)，用于邻接表、频次数组与递归栈。
# ============================================================================

class Solution:
    def minimumTotalPrice(
        self, n: int, edges: list[list[int]], price: list[int], trips: list[list[int]]
    ) -> int:
        # DFS 定位树上唯一路径并统计各节点经过次数
        def dfs(i: int, fa: int, k: int) -> bool:
            cnt[i] += 1
            if i == k:
                return True
            ok = any(j != fa and dfs(j, i, k) for j in g[i])
            if not ok:
                # 未到达终点时回溯减回计数
                cnt[i] -= 1
            return ok

        def dfs2(i: int, fa: int) -> (int, int):
            a = cnt[i] * price[i]
            b = a // 2
            for j in g[i]:
                if j != fa:
                    x, y = dfs2(j, i)
                    # 树形 DP：不减半时子节点任选，减半时子节点只能不减半
                    a += min(x, y)
                    b += x
            return a, b

        g = [[] for _ in range(n)]
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        cnt = Counter()
        for start, end in trips:
            dfs(start, -1, end)
        return min(dfs2(0, -1))
