# ============================================================================
# 2977. 转换字符串的最小成本 II - 方法二：字典树 + Floyd 算法 + 动态规划
#
# 【算法思路】
# 预处理阶段与方法一相同：用字典树为 original 和 changed 中的所有子串编号，再用 Floyd 算法计算任意两个编号之间的最小转换代价 g。
# 将自顶向下的记忆化搜索改写为自底向上的迭代动态规划，避免长串递归栈开销：令 f[i] 表示转换后缀 source[i..] 到 target[i..] 的最小成本，初始化 f[n] = 0。
# 倒序枚举 i = n - 1..0：若 source[i] == target[i] 先取 f[i + 1]，再同步沿字典树匹配 source[i..j] 与 target[i..j]，用 g[p.v][q.v] + f[j + 1] 更新 f[i]。
#
# 【图示推演】
# 倒序 DP 状态转移方向：
#   f[n] = 0
#   对 i = n - 1 递减到 0：
#     若 source[i] == target[i] -> f[i] = min(f[i], f[i + 1])
#     沿字典树同步匹配 j >= i   -> f[i] = min(f[i], g[id(s[i..j])][id(t[i..j])] + f[j + 1])
#   最终若 f[0] >= inf 返回 -1，否则返回 f[0]
#
# 【复杂度分析】
# 时间复杂度：O(m^3 + n^2 + m * L)，Floyd 耗时 O(m^3)，迭代 DP 耗时 O(n^2)。
# 空间复杂度：O(m^2 + m * L + n)，存储 Floyd 矩阵、字典树与 DP 数组 f。
# ============================================================================

class Node:
    __slots__ = ["children", "v"]

    def __init__(self):
        self.children: list[Node | None] = [None] * 26
        self.v = -1


class Solution:
    def minimumCost(
        self,
        source: str,
        target: str,
        original: list[str],
        changed: list[str],
        cost: list[int],
    ) -> int:
        m = len(cost)
        g = [[inf] * (m << 1) for _ in range(m << 1)]
        for i in range(m << 1):
            g[i][i] = 0
        root = Node()
        idx = 0

        def insert(w: str) -> int:
            node = root
            for c in w:
                i = ord(c) - ord("a")
                if node.children[i] is None:
                    node.children[i] = Node()
                node = node.children[i]
            if node.v < 0:
                nonlocal idx
                node.v = idx
                idx += 1
            return node.v

        for x, y, z in zip(original, changed, cost):
            x = insert(x)
            y = insert(y)
            g[x][y] = min(g[x][y], z)
        for k in range(idx):
            for i in range(idx):
                if g[i][k] >= inf:
                    continue
                for j in range(idx):
                    if g[i][k] + g[k][j] < g[i][j]:
                        # Floyd 算法求任意两编号子串间的最小转换代价
                        g[i][j] = g[i][k] + g[k][j]

        n = len(source)
        f = [inf] * (n + 1)
        f[n] = 0
        for i in range(n - 1, -1, -1):
            # 倒序迭代 DP：若当前字符相同可直接免费继承 f[i + 1]
            res = f[i + 1] if source[i] == target[i] else inf
            p = q = root
            for j in range(i, n):
                p = p.children[ord(source[j]) - ord("a")]
                q = q.children[ord(target[j]) - ord("a")]
                if p is None or q is None:
                    break
                if p.v < 0 or q.v < 0:
                    continue
                # 沿字典树同步匹配子串，用 f[j + 1] + g[p.v][q.v] 转移
                res = min(res, f[j + 1] + g[p.v][q.v])
            f[i] = res
        return -1 if f[0] >= inf else f[0]
