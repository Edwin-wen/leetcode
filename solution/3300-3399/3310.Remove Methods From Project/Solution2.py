# ============================================================================
# 3310. 移除可疑的方法 - 方法二：两次显式栈
# 【算法思路】
# 当调用链长度达到 n = 10^5 时，递归 DFS 可能导致调用栈溢出，因此改用显式栈实现两次图遍历。
# 第一次用显式栈从 k 沿有向图 g 标记可疑集合 suspicious；第二次从所有非可疑节点出发，用显式栈沿无向图 f 将可达节点撤销可疑标记，最后收集所有非可疑节点。
# 【图示推演】
# n = 5, k = 0, invocations = [[1,2],[0,2],[0,1],[3,4]]
# 显式栈 1 (有向图 g, 起点 0): 标记 suspicious = {0, 1, 2}
# 显式栈 2 (无向图 f, 非可疑起点 3): 仅访问 {3, 4}，未触及 {0, 1, 2}
# 最终移除 {0, 1, 2}，返回 [3, 4]
# 【复杂度分析】
# 时间复杂度：O(n + m)，其中 n 为方法数，m 为调用关系数。
# 空间复杂度：O(n + m)，用于邻接表与显式栈。
# ============================================================================

class Solution:
    def remainingMethods(
        self, n: int, k: int, invocations: list[list[int]]
    ) -> list[int]:
        f = [[] for _ in range(n)]
        g = [[] for _ in range(n)]
        for a, b in invocations:
            f[a].append(b)
            f[b].append(a)
            g[a].append(b)
        suspicious = [False] * n
        suspicious[k] = True
        stk = [k]
        # 第一次显式栈遍历：从 k 沿有向边标记可疑方法
        while stk:
            i = stk.pop()
            for j in g[i]:
                if not suspicious[j]:
                    suspicious[j] = True
                    stk.append(j)
        vis = [False] * n
        for i in range(n):
            if suspicious[i] or vis[i]:
                continue
            vis[i] = True
            stk = [i]
            # 第二次显式栈遍历：从非可疑点沿无向边撤销可达点的可疑标记
            while stk:
                u = stk.pop()
                for j in f[u]:
                    if not vis[j]:
                        suspicious[j] = False
                        vis[j] = True
                        stk.append(j)
        # 返回所有非可疑方法编号
        return [i for i in range(n) if not suspicious[i]]
