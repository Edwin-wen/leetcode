# ============================================================================
# 2976. 转换字符串的最小成本 I - 方法一：Floyd 算法
#
# 【算法思路】
# 将 26 个小写字母视作有向图的 26 个节点，每条转换规则 (original[i] -> changed[i], cost[i]) 为一条有向边（重边保留最小权值），自身到自身代价为 0。
# 运行 Floyd 算法在 O(26^3) 时间内求出任意两个字母之间的最小转换成本矩阵 g。
# 最后逐位遍历 source 和 target：若对应字符不同且 g[x][y] 为无穷大则返回 -1，否则累加 g[x][y]。
#
# 【图示推演】
# 以 source = 「abcd」, target = 「acbe」 为例：
#   建图并运行 Floyd 后得到最短路：g[b][c]=5, g[c][b]=g[c][e]+g[e][b]=1+2=3, g[d][e]=20
#   逐位比对：
#     i=0: a==a (0), i=1: b->c (5), i=2: c->b (3), i=3: d->e (20)
#   总最小成本 = 0 + 5 + 3 + 20 = 28
#
# 【复杂度分析】
# 时间复杂度：O(m + n + |Sigma|^3)，|Sigma| = 26，建图 O(m)，Floyd O(26^3)，扫描字符串 O(n)。
# 空间复杂度：O(|Sigma|^2)，存储 26 * 26 的最短路矩阵。
# ============================================================================

class Solution:
    def minimumCost(
        self,
        source: str,
        target: str,
        original: list[str],
        changed: list[str],
        cost: list[int],
    ) -> int:
        g = [[inf] * 26 for _ in range(26)]
        for i in range(26):
            g[i][i] = 0
        for x, y, z in zip(original, changed, cost):
            x = ord(x) - ord('a')
            y = ord(y) - ord('a')
            # 建有向图，重边取最小转换成本
            g[x][y] = min(g[x][y], z)
        for k in range(26):
            for i in range(26):
                for j in range(26):
                    # Floyd 算法求 26 个字母两两之间的最小转换成本
                    g[i][j] = min(g[i][j], g[i][k] + g[k][j])
        ans = 0
        for a, b in zip(source, target):
            if a != b:
                x, y = ord(a) - ord('a'), ord(b) - ord('a')
                # 若某字符对不可达则返回 -1，否则累加最小成本
                if g[x][y] >= inf:
                    return -1
                ans += g[x][y]
        return ans
