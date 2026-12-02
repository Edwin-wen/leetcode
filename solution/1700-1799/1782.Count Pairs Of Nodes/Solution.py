# ============================================================================
# 1782. 统计点对的数目 - 方法一：哈希表 + 排序 + 二分查找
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
