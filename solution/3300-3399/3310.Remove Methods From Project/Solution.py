# ============================================================================
# 3310. 移除可疑的方法 - 方法一：两次 DFS
# 【算法思路】
# 首先建有向图 g（a -> b）和无向图 f（a <-> b）。第一次从 k 出发沿有向图 g 做 DFS，标记所有直接或间接被 k 调用的可疑方法 suspicious。
# 若存在非可疑方法调用了可疑方法，则整组可疑方法都无法移除；等价地，第二次从所有非可疑节点出发沿无向图 f 做 DFS，将所有可达节点撤销可疑标记（置为 false），最终返回所有未被标记为可疑的方法。
# 【图示推演】
# n = 4, k = 1, invocations = [[1,2],[0,1],[3,2]]
# 第一次 DFS(g, 1): 沿有向边 1->2，suspicious = {1, 2}
# 第二次 DFS(f, 0): 0 非可疑，沿无向边 0-1-2-3 撤销 {1, 2} 的可疑标记
# 最终剩余所有方法 [0, 1, 2, 3]
# 【复杂度分析】
# 时间复杂度：O(n + m)，其中 n 为方法数，m 为调用关系数，两次 DFS 各遍历全图一次。
# 空间复杂度：O(n + m)，用于存储有向图、无向图及递归栈。
# ============================================================================

class Solution:
    def remainingMethods(
        self, n: int, k: int, invocations: list[list[int]]
    ) -> list[int]:
        # 第一次 DFS：从 k 沿有向边标记所有可疑方法
        def dfs(i: int):
            suspicious[i] = True
            for j in g[i]:
                if not suspicious[j]:
                    dfs(j)

        # 第二次 DFS：从非可疑点沿无向边撤销可达点的可疑标记
        def dfs2(i: int):
            vis[i] = True
            for j in f[i]:
                if not vis[j]:
                    suspicious[j] = False
                    dfs2(j)

        f = [[] for _ in range(n)]
        g = [[] for _ in range(n)]
        # 建图：f 为无向图，g 为有向图
        for a, b in invocations:
            f[a].append(b)
            f[b].append(a)
            g[a].append(b)
        suspicious = [False] * n
        dfs(k)

        vis = [False] * n
        ans = []
        for i in range(n):
            if not suspicious[i] and not vis[i]:
                dfs2(i)
        return [i for i in range(n) if not suspicious[i]]
