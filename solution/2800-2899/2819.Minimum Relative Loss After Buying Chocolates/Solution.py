# ============================================================================
# 2819. 购买巧克力后的最小相对损失 - 方法一：排序 + 二分查找 + 前缀和
#
# 【算法思路】
# 对于单块价格为 p 的巧克力：若 p <= k，Bob 独自付款，相对损失为 p（越小越好）；若 p > k，Bob 付 k、Alice 付 p - k，相对损失为 2k - p（越大越好）。
# 因此将 prices 升序排序并预处理前缀和 s 后，最优方案一定是选最便宜的 l 块与最贵的 r = m - l 块。
# 对每次询问 [k, m]，先二分找到 <= k 的数量上限，再二分确定最优的左侧数量 l（比较左侧第 mid 块的损失 prices[mid] 与右侧边界块的损失 2k - prices[n - (m - mid)]），最后用前缀和 O(1) 算出总相对损失。
#
# 【图示推演】
# prices = [1, 9, 10, 19, 22] (已排序), query = [k=18, m=4]
# <= 18 的元素有 3 个 ([1, 9, 10])，二分范围 l in [0, 3]
# l=3, r=1: 选左侧 [1,9,10] (损失 20) + 右侧 [22] (损失 2*18-22=14) -> 总损失 34
# 相比 l=2, r=2: [1,9] + [19,22] 损失 10 + (36-19) + (36-22) = 41 > 34，故最优为 34
#
# 【复杂度分析】
# 时间复杂度 O((n + q) log n)，空间复杂度 O(n)，其中 n 为巧克力数量，q 为询问次数。
# ============================================================================

class Solution:
    def minimumRelativeLosses(
        self, prices: list[int], queries: list[list[int]]
    ) -> list[int]:
        def f(k: int, m: int) -> int:
            # 确定左侧最多可选的数量（不超过 <= k 的元素个数与 m）
            l, r = 0, min(m, bisect_right(prices, k))
            while l < r:
                mid = (l + r) >> 1
                right = m - mid
                # 比较左侧第 mid 块与右侧边界块的相对损失，二分最优分界点 l
                if prices[mid] < 2 * k - prices[n - right]:
                    l = mid + 1
                else:
                    r = mid
            return l

        prices.sort()
        s = list(accumulate(prices, initial=0))
        ans = []
        n = len(prices)
        for k, m in queries:
            l = f(k, m)
            r = m - l
            # 利用前缀和 O(1) 计算选左 l 块、右 r 块的总相对损失
            loss = s[l] + 2 * k * r - (s[n] - s[n - r])
            ans.append(loss)
        return ans
