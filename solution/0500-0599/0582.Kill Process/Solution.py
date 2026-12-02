# ============================================================================
# 582. 杀掉进程 - 方法一：DFS（邻接表递归遍历）
#
# 【算法思路】
# 根据平行数组 pid 和 ppid 建立有向邻接表 g，其中 g[p] 存放父进程 p 的所有直接子进程。
# 从待杀进程 kill 出发进行深度优先搜索，将访问到的每个节点及其子树全部加入结果列表。
#
# 【图示推演】
#   pid = [1, 3, 10, 5], ppid = [3, 0, 5, 3], kill = 5
#   建图: 0 -> [3],  3 -> [1, 5],  5 -> [10]
#   DFS(5): 收集 5 -> 遍历子进程 10 -> 收集 10 -> 返回 [5, 10]
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为进程总数。
# ============================================================================

class Solution:
    def killProcess(self, pid: list[int], ppid: list[int], kill: int) -> list[int]:
        def dfs(i: int):
            ans.append(i)
            for j in g[i]:
                dfs(j)

        g = defaultdict(list)
        # 遍历平行数组构建父到子的邻接表 g
        for i, p in zip(pid, ppid):
            g[p].append(i)
        # 递归搜索 kill 子树并把经过的进程 ID 记入答案
        ans = []
        dfs(kill)
        return ans
