# ============================================================================
# 1659. 最大化网格幸福感 - 方法一：三进制状态压缩 + 记忆化搜索
#
# 【算法思路】
# 每格有 3 种状态：0 空置、1 内向、2 外向，因此一行可用长度 n 的三进制数表示（共 3^n <= 243 种）。
# 先预处理每种行状态 cur 的行内幸福感 f[cur]、消耗的内向/外向人数 ix[cur]/ex[cur]，以及任意两相邻行之间的贡献 g[pre][cur]。
# 定义记忆化搜索 dfs(i, pre, ic, ec) 表示第 i 行起、上一行状态为 pre、剩余 ic 个内向和 ec 个外向时的最大幸福感。
#
# 【图示推演】
#   相邻两格修正矩阵 h[x][y]（双方合计）：
#     (内, 内) -> -30-30 = -60
#     (内, 外) -> -30+20 = -10
#     (外, 外) -> +20+20 = +40
#   状态转移：dfs(i, pre, ic, ec) = max(f[cur] + g[pre][cur] + dfs(i+1, cur, ic-ix[cur], ec-ex[cur]))
#
# 【复杂度分析】
# 时间复杂度：O(m * 3^(2n) * ic * ec)，预处理 g 为 O(n * 3^(2n))，搜索每个状态枚举 3^n 种当前行。
# 空间复杂度：O(m * 3^n * ic * ec + 3^(2n))，记忆化数组与行间贡献表空间。
# ============================================================================

class Solution:
    def getMaxGridHappiness(
        self, m: int, n: int, introvertsCount: int, extrovertsCount: int
    ) -> int:
        @cache
        def dfs(i: int, pre: int, ic: int, ec: int) -> int:
            if i == m or (ic == 0 and ec == 0):
                return 0
            ans = 0
            for cur in range(mx):
                if ix[cur] <= ic and ex[cur] <= ec:
                    # 当前行自身得分与上一行交互得分之和
                    a = f[cur] + g[pre][cur]
                    b = dfs(i + 1, cur, ic - ix[cur], ec - ex[cur])
                    ans = max(ans, a + b)
            return ans

        mx = pow(3, n)
        f = [0] * mx
        g = [[0] * mx for _ in range(mx)]
        h = [[0, 0, 0], [0, -60, -10], [0, -10, 40]]
        bits = [[0] * n for _ in range(mx)]
        ix = [0] * mx
        ex = [0] * mx
        for i in range(mx):
            mask = i
            for j in range(n):
                # 拆解三进制行状态，统计行内幸福感与消耗人数
                mask, x = divmod(mask, 3)
                bits[i][j] = x
                if x == 1:
                    ix[i] += 1
                    f[i] += 120
                elif x == 2:
                    ex[i] += 1
                    f[i] += 40
                if j:
                    f[i] += h[x][bits[i][j - 1]]
        for i in range(mx):
            for j in range(mx):
                for k in range(n):
                    # 预处理相邻两行之间的纵向幸福感贡献 g[i][j]
                    g[i][j] += h[bits[i][k]][bits[j][k]]
        return dfs(0, 0, introvertsCount, extrovertsCount)
