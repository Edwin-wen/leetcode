# ============================================================================
# 3378. 统计最小公倍数图中的连通块数目 - 方法二：倍数建图 + DFS
# 【算法思路】
# 与并查集同理，大于 threshold 的数无法与任何数相连，直接将答案加 1 并跳过。
# 对于不超过 threshold 的每个 num，在邻接表中将其与所有不超过 threshold 的倍数 j = 2*num, 3*num, ... 连无向边；随后对所有未访问且不超过 threshold 的 num 执行 DFS，每启动一次 DFS 即发现一个新连通块。
# 【图示推演】
# 示例: nums = [2, 4, 8, 3, 9, 12], threshold = 10
# 12 > 10 -> 独立成块 (ans=1)
# 倍数连边: 2─4─8, 2─6─3, 3─9 -> {2, 3, 4, 8, 9} 全部通过倍数 6, 4, 8, 9 连通
# 对 nums 中 <= 10 的点做 DFS -> 仅需 1 次 DFS 覆盖全部 -> 总连通块数 = 1 + 1 = 2
# 【复杂度分析】
# 时间复杂度：O(n + threshold * log(threshold))，建边与遍历总量受调和级数约束。空间复杂度：O(threshold * log(threshold))。
# ============================================================================

class Solution:
    def dfs(self, node, adj, vis):
        if vis[node]:
            return
        vis[node] = True
        for neighbor in adj[node]:
            self.dfs(neighbor, adj, vis)

    def countComponents(self, nums, threshold):
        adj = [[] for _ in range(threshold + 1)]
        vis = [False] * (threshold + 1)
        ans = 0

        for num in nums:
            # 大于 threshold 的数直接作为独立连通块计入答案
            if num > threshold:
                ans += 1
                continue
            # 将 num 与其不超过 threshold 的倍数连无向边
            for j in range(2 * num, threshold + 1, num):
                adj[num].append(j)
                adj[j].append(num)

        for num in nums:
            # 对未访问的 num 发起 DFS，统计连通块总数
            if num <= threshold and not vis[num]:
                self.dfs(num, adj, vis)
                ans += 1

        return ans
