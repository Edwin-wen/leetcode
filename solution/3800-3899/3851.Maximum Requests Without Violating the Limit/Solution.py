# ============================================================================
# 3851. 不违反限制的最大请求数 - 方法一：滑动窗口 + 双端队列
# 【算法思路】
# 不同用户的请求互不影响，先按用户分组并对每个用户的请求时间升序排序。
# 对同一用户用队列维护当前窗口 [t - window, t] 内已保留的请求：先弹出过期队首，若队列长度小于 k 则保留当前请求，否则贪心丢弃当前最晚请求（ans 减一）以给后续留出更多空间。
# 【图示推演】
# 以用户 1 的时间 [2, 2, 5, 6]，k = 2, window = 5 为例：
#   t=2: kept=[] -> len<2 保留 -> kept=[2]
#   t=2: kept=[2] -> len<2 保留 -> kept=[2,2]
#   t=5: 5-2<=5 无过期，len==2 满 -> 丢弃 5 (ans--)
#   t=6: 6-2<=5 无过期，len==2 满 -> 丢弃 6 (ans--) ==> 最终保留 2 个
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序占主导；空间复杂度：O(n)，其中 n 为请求总数。
# ============================================================================

class Solution:
    def maxRequests(self, requests: list[list[int]], k: int, window: int) -> int:
        # 按用户分组保存各自请求时间列表
        g = defaultdict(list)
        for u, t in requests:
            g[u].append(t)
        ans = len(requests)
        for ts in g.values():
            # 按时间升序排列
            ts.sort()
            kept = deque()
            for t in ts:
                # 弹出超出窗口范围的过期请求
                while kept and t - kept[0] > window:
                    kept.popleft()
                # 窗口内保留数不足 k，保留当前请求
                if len(kept) < k:
                    kept.append(t)
                else:
                    # 窗口已满，贪心丢弃当前请求
                    ans -= 1
        return ans
