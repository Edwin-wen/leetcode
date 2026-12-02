# ============================================================================
# 2360. 图中的最长环 - 方法一：遍历出发点
#
# 【算法思路】
# 由于每个节点至多有一条出边（内向基环树森林），从任意未访问节点出发沿唯一出边前进，最终要么走到出度为 0 的终点 (-1)，要么走到一个已访问节点 j。
# 用数组 cycle 记录本次遍历经过的节点序列：若终点 j 出现在本次 cycle 的下标 k 处，则说明发现了新环，环长为 cycle.size() - k；若 j 是之前轮次访问过的节点，则不会在 cycle 中找到，直接跳过。
#
# 【图示推演】
# 示例：edges = [3, 3, 4, 2, 3]
# 1. 从 i=0 出发：0 -> 3 -> 2 -> 4 -> (回到 3)
#    cycle = [0, 3, 2, 4]，停在已访问点 j = 3
# 2. 在 cycle 中找到 j=3 位于下标 k=1 -> 环长 = 4 - 1 = 3
# 3. 从 i=1 出发：1 -> (停在已访问点 3)，cycle=[1] 不含 3 -> 无新环，返回 3
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点仅被访问一次并在其所属 cycle 中扫描一次。
# 空间复杂度：O(n)，用于 vis 标记数组和路径列表 cycle。
# ============================================================================

class Solution:
    def longestCycle(self, edges: list[int]) -> int:
        n = len(edges)
        vis = [False] * n
        ans = -1
        for i in range(n):
            if vis[i]:
                continue
            j = i
            cycle = []
            # 沿唯一后继前进并记录本轮访问序列 cycle
            while j != -1 and not vis[j]:
                vis[j] = True
                cycle.append(j)
                j = edges[j]
            if j == -1:
                continue
            m = len(cycle)
            # 查找终止点 j 在本轮路径中的位置 k，不在本轮则视为 inf
            k = next((k for k in range(m) if cycle[k] == j), inf)
            # 若 j 在本轮路径中，用 m - k 更新最长环长度
            ans = max(ans, m - k)
        return ans
