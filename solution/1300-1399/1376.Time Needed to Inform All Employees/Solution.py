# ============================================================================
# 1376. 通知所有员工所需的时间 - 方法一：DFS
# 【算法思路】
# 根据 manager 数组建立有向树邻接表 g，g[i] 存放员工 i 的所有直接下属。
# 定义 dfs(i) 为员工 i 将消息传遍其整棵下属子树所需的最长时间：叶子节点返回 0，非叶子节点返回 max(dfs(j) + informTime[i])，最终答案为 dfs(headID)。
# 【图示推演】
# headID=2, manager=[2,2,-1,2,2,2], informTime=[0,0,1,0,0,0]
# 树结构: 2 -> {0, 1, 3, 4, 5}，各叶子 dfs=0
# dfs(2) = max(0 + 1) = 1 分钟
# 【复杂度分析】
# 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为员工总数。
# ============================================================================

class Solution:
    def numOfMinutes(
        self, n: int, headID: int, manager: list[int], informTime: list[int]
    ) -> int:
        def dfs(i: int) -> int:
            ans = 0
            for j in g[i]:
                # 递归计算各下属子树耗时并加上当前通知耗时
                ans = max(ans, dfs(j) + informTime[i])
            return ans

        g = defaultdict(list)
        for i, x in enumerate(manager):
            # 根据 manager 数组建图
            g[x].append(i)
        return dfs(headID)
