# ============================================================================
# 2127. 参加会议的最多员工数 - 方法一：图的最大环 + 最长链
# 【算法思路】
# 每位员工恰有一条出边指向喜欢的员工，因此有向图由若干互不相交的基环内向树组成。圆桌安排只有两种合法形态：
# 1）选取一个长度 >= 3 的最大环单独入座；2）选取所有长度为 2 的互喜欢二元环，每个端点各接上指向它的最长入链，且多个二元环组件可以同时入座。通过遍历找最大环、拓扑排序求各点最长入链 dist，取两者较大值。
# 【图示推演】
# 以 favorite = [2, 2, 1, 2] 为例 (0->2, 3->2, 1<->2)：
#   二元环: 1 <-> 2，指向 2 的最长链为 0->2 (或 3->2)，故 dist[2] = 2, dist[1] = 1
#   所有二元环贡献和 = dist[1] + dist[2] = 1 + 2 = 3
#   最大环长 = 2，最终答案 = max(2, 3) = 3
# 【复杂度分析】
# 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为员工数量。
# ============================================================================

class Solution:
    def maximumInvitations(self, favorite: list[int]) -> int:
        def max_cycle(fa: list[int]) -> int:
            n = len(fa)
            vis = [False] * n
            ans = 0
            for i in range(n):
                if vis[i]:
                    continue
                cycle = []
                j = i
                while not vis[j]:
                    cycle.append(j)
                    vis[j] = True
                    j = fa[j]
                for k, v in enumerate(cycle):
                    # 若终点 j 在本次路径 cycle 中，则形成长度为 len(cycle) - k 的环
                    if v == j:
                        ans = max(ans, len(cycle) - k)
                        break
            return ans

        def topological_sort(fa: list[int]) -> int:
            n = len(fa)
            indeg = [0] * n
            dist = [1] * n
            for v in fa:
                indeg[v] += 1
            q = deque(i for i, v in enumerate(indeg) if v == 0)
            while q:
                i = q.popleft()
                # 拓扑剥离非环节点，递推更新指向 fa[i] 的最长链长度
                dist[fa[i]] = max(dist[fa[i]], dist[i] + 1)
                indeg[fa[i]] -= 1
                if indeg[fa[i]] == 0:
                    q.append(fa[i])
            # 累加所有二元环端点（满足 i == fa[fa[i]]）的最长入链长度
            return sum(dist[i] for i, v in enumerate(fa) if i == fa[fa[i]])

        return max(max_cycle(favorite), topological_sort(favorite))
