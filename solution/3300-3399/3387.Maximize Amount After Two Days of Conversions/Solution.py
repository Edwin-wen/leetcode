# ============================================================================
# 3387. 两天自由外汇交易后的最大货币数 - 方法一：双向建图 + DFS
# 【算法思路】
# 题目保证每天的汇率图无矛盾（任意环路乘积为 1，无套利机会），因此从 initialCurrency 出发做一次 DFS 即可唯一确定当天 1 单位 initialCurrency 能兑换到的每种可达货币数量 d[currency]。
# 分别对第 1 天和第 2 天建双向图（正向权 r、反向权 1/r）并 DFS 得到 d1 和 d2。第 2 天将 1 单位货币 c 换回 initialCurrency 的倍率为 1 / d2[c]，故枚举同时出现在 d1 和 d2 中的货币 c，取 d1[c] / d2[c] 的最大值即可。
# 【图示推演】
# 示例 1: init = EUR
# 第 1 天 DFS: d1 = {EUR: 1.0, USD: 2.0, JPY: 6.0}
# 第 2 天 DFS: d2 = {EUR: 1.0, CHF: 0.25, USD: 0.5, JPY: 1.0}
# 枚举中间货币 c: EUR->1/1=1, USD->2/0.5=4, JPY->6/1=6
# 取最大值 -> 返回 6.0
# 【复杂度分析】
# 时间复杂度：O(V + E)，其中 V 为货币种数，E 为汇率对数。空间复杂度：O(V + E)。
# ============================================================================

class Solution:
    def maxAmount(
        self,
        initialCurrency: str,
        pairs1: list[list[str]],
        rates1: list[float],
        pairs2: list[list[str]],
        rates2: list[float],
    ) -> float:
        d1 = self.build(pairs1, rates1, initialCurrency)
        d2 = self.build(pairs2, rates2, initialCurrency)
        # 枚举所有第 2 天可达的中间货币，取 d1[a] / r2 最大值
        return max(d1.get(a, 0) / r2 for a, r2 in d2.items())

    def build(
        self, pairs: list[list[str]], rates: list[float], init: str
    ) -> Dict[str, float]:
        def dfs(a: str, v: float):
            d[a] = v
            for b, r in g[a]:
                # DFS 累乘汇率计算各货币的兑换数量
                if b not in d:
                    dfs(b, v * r)

        g = defaultdict(list)
        for (a, b), r in zip(pairs, rates):
            # 建双向汇率图：正向 r、反向 1/r
            g[a].append((b, r))
            g[b].append((a, 1 / r))
        d = {}
        dfs(init, 1)
        return d
