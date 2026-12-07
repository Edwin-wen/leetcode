# ============================================================================
# 1782. 统计点对的数目 - 方法一：哈希表 + 排序 + 二分查找
#
# 【题目描述】
# 给你一个无向图，无向图由整数 n ，表示图中节点的数目，和 edges 组成，其中 edges[i] = [u_i, v_i] 表示 u_i 和 v_i_ 之间有一条无向边。同时给你一个代表查询的整数数组 queries 。
#
# 第 j 个查询的答案是满足如下条件的点对 (a, b) 的数目：
#
# - a < b
#
# - cnt 是与 a 或者 b 相连的边的数目，且 cnt 严格大于 queries[j] 。
#
# 请你返回一个数组 answers ，其中 answers.length == queries.length 且 answers[j] 是第 j 个查询的答案。
#
# 请注意，图中可能会有 多重边 。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：n = 4, edges = [[1,2],[2,4],[1,3],[2,3],[2,1]], queries = [2,3]
# 输出：[6,5]
# 解释：每个点对中，与至少一个点相连的边的数目如上图所示。
# answers[0] = 6。所有的点对(a, b)中边数和都大于2，故有6个；
# answers[1] = 5。所有的点对(a, b)中除了(3,4)边数等于3，其它点对边数和都大于3，故有5个。
#
# 示例 2：
#
# 输入：n = 5, edges = [[1,5],[1,5],[3,4],[2,5],[1,3],[5,1],[2,3],[2,5]], queries = [1,2,3,4,5]
# 输出：[10,10,9,8,6]
#
# 提示：
#
# - 2 <= n <= 2 * 10^4
#
# - 1 <= edges.length <= 10^5
#
# - 1 <= u_i, v_i <= n
#
# - u_i != v_i
#
# - 1 <= queries.length <= 20
#
# - 0 <= queries[j] < edges.length
#
# 【算法思路】
# 与点对 (a, b) 相连的边数等于 deg[a] + deg[b] - shared(a, b)，其中 shared(a, b) 是连接 a 与 b 的重边数量。
# 先忽略重边扣减：将各点度数排序得到数组 s，对每个查询 t 枚举 j，在 s[j+1..] 中二分查找首个 > t - s[j] 的位置 k，累加 n - k。
# 再遍历哈希表 g 中实际存在边的点对 (a, b)（重边数 v）：若 cnt[a] + cnt[b] > t 但扣除重边后 <= t，说明该点对被多算了 1 次，将答案减 1。
#
# 【图示推演】
# 以 n=4, edges=[[1,2],[2,4],[1,3],[2,3],[2,1]], query t=3 为例：
#   度数 cnt = [3, 4, 2, 1]，排序 s = [1, 2, 3, 4]
#   不扣重边时满足 s[j]+s[k] > 3 的点对有 5 对 (除 (1,2) 外全部)
#   检查有边点对：如 (0,1) 重边 v=2，3+4=7>3 且 7-2=5>3，仍满足
#   最终 query=3 的答案为 5
#
# 【复杂度分析】
# 时间复杂度：O(q * (n log n + m))，其中 n 为点数，m 为边数，q 为查询次数。
# 空间复杂度：O(n + m)，用于存储度数数组和边频次哈希表。
# ============================================================================

class Solution:
    def countPairs(
        self, n: int, edges: list[list[int]], queries: list[int]
    ) -> list[int]:
        cnt = [0] * n
        g = defaultdict(int)
        for a, b in edges:
            a, b = a - 1, b - 1
            a, b = min(a, b), max(a, b)
            cnt[a] += 1
            cnt[b] += 1
            # 统计每个无序点对 (a, b) 之间的重边数
            g[(a, b)] += 1

        s = sorted(cnt)
        ans = [0] * len(queries)
        for i, t in enumerate(queries):
            for j, x in enumerate(s):
                # 二分统计不考虑重边时满足度数和 > t 的点对总数
                k = bisect_right(s, t - x, lo=j + 1)
                ans[i] += n - k
            for (a, b), v in g.items():
                # 遍历存在边的点对，剔除扣除重边后不满足 > t 的情况
                if cnt[a] + cnt[b] > t and cnt[a] + cnt[b] - v <= t:
                    ans[i] -= 1
        return ans
