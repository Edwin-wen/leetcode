# ============================================================================
# 2581. 统计可能的树根数目 - 方法二：换根 DP + 显式栈
#
# 【算法思路】
# 换根 DP 原理与方法一完全一致，但当树退化为长度为 10^5 的链时，递归 DFS 可能导致调用栈溢出。
# 本方法用两个显式栈迭代完成两遍遍历：
#   1) 第一遍栈 stk 存放 (i, fa)，从 0 出发累加所有顺向边 gs[(i, j)] 得到以 0 为根的猜中数 cnt；
#   2) 第二遍栈 walk 存放 (i, fa, c)，直接将换根后的猜中数 c - gs[(i, j)] + gs[(j, i)] 随栈帧压入，
#      出栈时若 c >= k 则 ans++，无需回溯恢复全局变量。
#
# 【图示推演】
# 以 0 - 1 - 2 为例，guesses = [[0,1], [1,0]]：
#   第一遍栈：从 0 到 1 命中 (0,1) -> cnt = 1
#   第二遍栈：初始 (0, -1, 1) -> 压入 (1, 0, 1 - 1 + 1 = 1) -> 压入 (2, 1, 1 - 0 + 0 = 1)
#   每次弹出检查 c >= k 并累计合法树根数。
#
# 【复杂度分析】
# 时间复杂度：O(n + m)，每个节点与每条边均只处理常数次。
# 空间复杂度：O(n + m)，邻接表、哈希表及显式栈共占 O(n + m) 空间。
# ============================================================================

class Solution:
    def rootCount(
        self, edges: list[list[int]], guesses: list[list[int]], k: int
    ) -> int:
        g = defaultdict(list)
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        gs = Counter((u, v) for u, v in guesses)
        cnt = 0
        # 第一遍显式栈遍历求以 0 为根的猜中次数 cnt
        stk = [(0, -1)]
        while stk:
            i, fa = stk.pop()
            for j in g[i]:
                if j != fa:
                    cnt += gs[(i, j)]
                    stk.append((j, i))
        ans = 0
        # 第二遍显式栈换根，避免链状树触发 Python 递归深度限制
        walk = [(0, -1, cnt)]
        while walk:
            i, fa, c = walk.pop()
            ans += c >= k
            for j in g[i]:
                if j != fa:
                    # 将换根后的猜中数 c - gs[(i,j)] + gs[(j,i)] 压入栈
                    walk.append((j, i, c - gs[(i, j)] + gs[(j, i)]))
        return ans
