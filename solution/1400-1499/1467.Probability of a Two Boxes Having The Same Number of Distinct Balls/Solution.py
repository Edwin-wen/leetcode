# ============================================================================
# 1467. 两个盒子中球的颜色数相同的概率 - 方法一：记忆化搜索 + 组合数学
# 【算法思路】
# 将 2n 个球均分到两个盒子共有 C(2n, n) 种等概率分法。按颜色依次枚举放入第一个盒子的球数 x，则该颜色的组合贡献为 C(balls[i], x)。
# 定义 dfs(i, j, diff) 为处理到第 i 种颜色、第一盒还需放 j 个球、两盒颜色种数差为 diff 时的合法方案数；全放第一盒 diff+1，全放第二盒 diff-1，两边都有则 diff 不变，最后除以 C(2n, n)。
# 【图示推演】
# balls = [1, 1], n = 1, 总方案 C(2, 1) = 2
# 颜色 0(1个): 放第一盒(x=1, y=+1) -> dfs(1, 0, +1)*C(1,1); 放第二盒(x=0, y=-1) -> dfs(1, 1, -1)*C(1,0)
# 颜色 1(1个): 分别补齐另一盒使 j=0 且 diff=0，各贡献 1 种方案
# 合法方案共 2 种，概率 = 2 / 2 = 1.0
# 【复杂度分析】
# 时间复杂度：O(n * k^2 * max(balls))，空间复杂度：O(n * k^2)，其中 k 为颜色种数。
# ============================================================================

class Solution:
    def getProbability(self, balls: list[int]) -> float:
        @cache
        def dfs(i: int, j: int, diff: int) -> float:
            if i >= k:
                # 所有颜色分配完毕，当且仅当第一盒恰好放满且两盒颜色数相等时计 1
                return 1 if j == 0 and diff == 0 else 0
            if j < 0:
                return 0
            ans = 0
            for x in range(balls[i] + 1):
                # 全放第一盒 diff+1，全放第二盒 diff-1，两侧均有则 diff 不变
                y = 1 if x == balls[i] else (-1 if x == 0 else 0)
                # 乘以从 balls[i] 个球中选 x 个放入第一盒的组合数
                ans += dfs(i + 1, j - x, diff + y) * comb(balls[i], x)
            return ans

        n = sum(balls) >> 1
        k = len(balls)
        return dfs(0, n, 0) / comb(n << 1, n)
