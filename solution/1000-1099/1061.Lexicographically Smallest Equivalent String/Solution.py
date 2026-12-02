# ============================================================================
# 1061. 按字典序排列最小的等效字符串 - 方法一：并查集（按最小字母合并）
#
# 【算法思路】
# 字符的等价关系具有自反性、对称性与传递性，恰好对应并查集维护的连通分量。
# 为 26 个小写字母建立父节点数组 p，合并一对等价字符的根节点 px 与 py 时，始终将字典序较大的根挂到较小的根下面，使每个等价类的代表元始终是该类中的最小字母。
# 处理完 s1 与 s2 后，将 baseStr 中的每个字符替换为 find(c) 对应的代表元字母即得字典序最小的等价串。
#
# 【图示推演】
# s1 = 「parker」, s2 = 「morris」, baseStr = 「parser」
# 合并等价对: (p,m)->m, (a,o)->a, (r,r)->r, (k,r)->k, (e,i)->e, (r,s)->k
# 等价类及最小代表元: {m,p}->m, {a,o}->a, {k,r,s}->k, {e,i}->e
# 逐位映射 「parser」: p->m, a->a, r->k, s->k, e->e, r->k -> 输出 「makkek」
#
# 【复杂度分析】
# 时间复杂度：O((n + m) * alpha(26))，其中 n = len(s1)，m = len(baseStr)；空间复杂度：O(26) = O(1)。
# ============================================================================

class Solution:
    def smallestEquivalentString(self, s1: str, s2: str, baseStr: str) -> str:
        def find(x: int) -> int:
            # 路径压缩查找等价类代表元
            if p[x] != x:
                p[x] = find(p[x])
            return p[x]

        p = list(range(26))
        for a, b in zip(s1, s2):
            x, y = ord(a) - ord("a"), ord(b) - ord("a")
            px, py = find(x), find(y)
            # 合并时保留字典序更小的根节点作为代表
            if px < py:
                p[py] = px
            else:
                p[px] = py
        # 将 baseStr 逐字符映射为其所在等价类的最小字符
        return "".join(chr(find(ord(c) - ord("a")) + ord("a")) for c in baseStr)
