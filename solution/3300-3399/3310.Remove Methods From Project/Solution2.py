# ============================================================================
# 3310. 移除可疑的方法 - 方法二：两次显式栈
# 【题目描述】
# 你正在维护一个项目，该项目有 n 个方法，编号从 0 到 n - 1。
#
# 给你两个整数 n 和 k，以及一个二维整数数组 invocations，其中 invocations[i] = [a_i, b_i] 表示方法 a_i 调用了方法 b_i。
#
# 已知如果方法 k 存在一个已知的 bug。那么方法 k 以及它直接或间接调用的任何方法都被视为 可疑方法 ，我们需要从项目中移除这些方法。
#
# 只有当一组方法没有被这组之外的任何方法调用时，这组方法才能被移除。
#
# 返回一个数组，包含移除所有 可疑方法 后剩下的所有方法。你可以以任意顺序返回答案。如果无法移除 所有 可疑方法，则 不 移除任何方法。
#
# 示例 1:
#
# 输入: n = 4, k = 1, invocations = [[1,2],[0,1],[3,2]]
#
# 输出: [0,1,2,3]
#
# 解释:
#
# [图示见题面]
#
# 方法 2 和方法 1 是可疑方法，但它们分别直接被方法 3 和方法 0 调用。由于方法 3 和方法 0 不是可疑方法，我们无法移除任何方法，故返回所有方法。
#
# 示例 2:
#
# 输入: n = 5, k = 0, invocations = [[1,2],[0,2],[0,1],[3,4]]
#
# 输出: [3,4]
#
# 解释:
#
# [图示见题面]
#
# 方法 0、方法 1 和方法 2 是可疑方法，且没有被任何其他方法直接调用。我们可以移除它们。
#
# 示例 3:
#
# 输入: n = 3, k = 2, invocations = [[1,2],[0,1],[2,0]]
#
# 输出: []
#
# 解释:
#
# [图示见题面]
#
# 所有方法都是可疑方法。我们可以移除它们。
#
# 提示:
#
# - 1 <= n <= 10^5
#
# - 0 <= k <= n - 1
#
# - 0 <= invocations.length <= 2 * 10^5
#
# - invocations[i] == [a_i, b_i]
#
# - 0 <= a_i, b_i <= n - 1
#
# - a_i != b_i
#
# - invocations[i] != invocations[j]
#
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
