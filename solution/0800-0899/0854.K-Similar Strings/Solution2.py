# ============================================================================
# 854. 相似度为 K 的字符串 - 方法二：A* 算法
# 【算法思路】
# 在方法一的状态转移基础上，将普通队列替换为小根堆，按「当前步数 dist[s] + 估价函数 f(s)」从小到大扩展。
# 设当前串与目标串共有 cnt 个位置字符不同，由于一次交换最多能同时修正 2 个错位字符，至少还需 ceil(cnt / 2) = (cnt + 1) >> 1 次交换，因此 f(s) 满足可采纳性（不高估真实距离）。
# 当目标串 s2 首次从优先队列弹出时，dist[s2] 即为最小相似度 k。
#
# 【图示推演】
# s1 = 「abc」, s2 = 「bca」
# 「abc」 错位数 cnt=3 ─> f=(3+1)>>1=2, 优先级 0+2=2
# 扩展 ─> 「bac」: dist=1, 错位数 cnt=2 ─> f=(2+1)>>1=1, 优先级 1+1=2
# 扩展 ─> 「bca」: dist=2, 错位数 cnt=0 ─> f=0, 优先级 2+0=2 命中返回 2
#
# 【复杂度分析】
# 时间复杂度：启发式搜索在错位较少方向优先推进，实际访问状态数显著少于普通 BFS。
# 空间复杂度：O(状态数 * n)，用于维护距离映射 dist 与优先队列。
# ============================================================================

class Solution:
    def kSimilarity(self, s1: str, s2: str) -> int:
        def f(s):
            # 统计不匹配位置数，向上取半作为剩余最少交换次数的下界
            cnt = sum(c != s2[i] for i, c in enumerate(s))
            return (cnt + 1) >> 1

        def next(s):
            i = 0
            while s[i] == s2[i]:
                i += 1
            res = []
            for j in range(i + 1, n):
                # 锁定首个错位 i，与能对齐 i 位的未归位字符 j 交换
                if s[j] == s2[i] and s[j] != s2[j]:
                    res.append(s2[: i + 1] + s[i + 1 : j] + s[i] + s[j + 1 :])
            return res

        q = [(f(s1), s1)]
        dist = {s1: 0}
        n = len(s1)
        while 1:
            _, s = heappop(q)
            if s == s2:
                return dist[s]
            for nxt in next(s):
                # 松弛更新最短步数并将新估值推入小根堆
                if nxt not in dist or dist[nxt] > dist[s] + 1:
                    dist[nxt] = dist[s] + 1
                    heappush(q, (dist[nxt] + f(nxt), nxt))
