# ============================================================================
# 399. 除法求值 - 方法一：带权并查集
#
# 【算法思路】
# 将每个变量看作并查集中的一个节点，用 p[x] 表示父节点，w[x] 表示节点 x 相对于其父节点的比值，即 x / p[x] = w[x]。
# 1）路径压缩 find(x)：若 p[x] != x，先记原父节点 origin = p[x]，递归求根 p[x] = find(p[x])，
#    同时将权值乘以原父节点到根的权值：w[x] *= w[origin]（因为 x/root = (x/origin) * (origin/root)）；
# 2）合并 union(a, b, val)（已知 a / b = val）：分别找根 pa = find(a), pb = find(b)，
#    若 pa != pb，令 p[pa] = pb，由 a/b = (w[a]*pa) / (w[b]*pb) = val 推出 pa / pb = w[b] * val / w[a]，即 w[pa] = w[b] * val / w[a]；
# 3）查询 query(c, d)：若 c 或 d 未出现过，或 find(c) != find(d)（不在同一连通分量），返回 -1.0；
#    否则二者同根，c / d = w[c] / w[d]。
#
# 【图示推演】
# 示例 equations = [[「a」,「b」], [「b」,「c」]], values = [2.0, 3.0]：
#   合并 a/b=2.0：p[a]=b, w[a]=2.0
#   合并 b/c=3.0：p[b]=c, w[b]=3.0
#   查询 a/c：find(a) 路径压缩使 p[a]=c, w[a] = w[a]*w[b] = 2.0*3.0 = 6.0，
#            find(c)=c (w[c]=1.0)，返回 w[a]/w[c] = 6.0。
#
# 【复杂度分析】
# 时间复杂度：O((N + Q) * alpha(V))，N 为等式数，Q 为查询数，V 为变量数，alpha 为反阿克曼函数；空间复杂度：O(V)。
# ============================================================================

class Solution:
    def calcEquation(
        self, equations: list[list[str]], values: list[float], queries: list[list[str]]
    ) -> list[float]:
        def find(x):
            if p[x] != x:
                origin = p[x]
                # 路径压缩：先递归找根，再将 w[x] 乘上原父节点权值
                p[x] = find(p[x])
                w[x] *= w[origin]
            return p[x]

        w = defaultdict(lambda: 1)
        p = defaultdict()
        for a, b in equations:
            p[a], p[b] = a, b
        for i, v in enumerate(values):
            a, b = equations[i]
            pa, pb = find(a), find(b)
            if pa == pb:
                continue
            # 连接两棵树时设置 w[pa] = w[b] * v / w[a] 维持等式比例
            p[pa] = pb
            w[pa] = w[b] * v / w[a]
        return [
            # 检查变量存在性与连通性，同连通块内直接返回 w[c] / w[d]
            -1 if c not in p or d not in p or find(c) != find(d) else w[c] / w[d]
            for c, d in queries
        ]
