# ============================================================================
# 2977. 转换字符串的最小成本 II - 方法一：字典树 + Floyd 算法 + 记忆化搜索
#
# 【算法思路】
# 将 original 和 changed 中出现的所有子串插入字典树并分配唯一整数编号 0..idx-1（idx <= 2m <= 200），按转换规则建有向图并用 Floyd 算法求出任意两个子串编号间的最小转换成本 g[x][y]。
# 定义记忆化搜索 dfs(i) 表示将 source[i..] 转换为 target[i..] 的最小成本：若 source[i] == target[i]，可免费转移到 dfs(i + 1)。
# 同时用双指针 p、q 从字典树根同步匹配 source[i..j] 与 target[i..j]，每当两者均对应有效编号且可达时，用 g[p.v][q.v] + dfs(j + 1) 更新最小值。
#
# 【图示推演】
# 以 source = 「abcd」, target = 「acbe」 为例：
#   字典树为规则中的子串分配编号，Floyd 计算任意两编号间最小代价 g
#   dfs(0): s[0]==t[0]('a') -> 免费尝试 dfs(1)
#   dfs(1): 同步沿字典树匹配，尝试单字符/子串替换 g[p.v][q.v] + dfs(j + 1)
#   回溯汇总得到 dfs(0) = 28（若 >= inf 则返回 -1）
#
# 【复杂度分析】
# 时间复杂度：O(m^3 + n^2 + m * L)，m 为规则数，n 为字符串长度，L 为规则串平均长度；Floyd 耗时 O(m^3)，记忆化搜索状态数 O(n) 且每次最多沿字典树走 O(n) 步。
# 空间复杂度：O(m^2 + m * L + n)，存储 Floyd 矩阵、字典树及记忆化数组。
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

        @cache
        def dfs(i: int) -> int:
            if i >= len(source):
                return 0
            res = dfs(i + 1) if source[i] == target[i] else inf
            p = q = root
            # 双指针同步沿字典树匹配 source[i..j] 与 target[i..j]
            for j in range(i, len(source)):
                p = p.children[ord(source[j]) - ord("a")]
                q = q.children[ord(target[j]) - ord("a")]
                if p is None or q is None:
                    break
                if p.v < 0 or q.v < 0:
                    continue
                # 两子串均有效时，尝试用 g[p.v][q.v] + dfs(j + 1) 更新最小值
                res = min(res, dfs(j + 1) + g[p.v][q.v])
            return res

        for x, y, z in zip(original, changed, cost):
            x = insert(x)
            y = insert(y)
            g[x][y] = min(g[x][y], z)
        for k in range(idx):
            for i in range(idx):
                if g[i][k] >= inf:
                    continue
                for j in range(idx):
                    # g[i][j] = min(g[i][j], g[i][k] + g[k][j])
                    if g[i][k] + g[k][j] < g[i][j]:
                        # Floyd 算法求任意两编号子串间的最小转换代价
                        g[i][j] = g[i][k] + g[k][j]

        ans = dfs(0)
        return -1 if ans >= inf else ans
