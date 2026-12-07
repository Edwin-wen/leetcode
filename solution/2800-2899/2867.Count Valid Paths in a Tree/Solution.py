# ============================================================================
# 2867. 统计树中的合法路径数目 - 方法一：预处理 + 并查集 + 枚举
#
# 【算法思路】
# 合法路径恰好包含一个质数节点，先用埃氏筛预处理 [1, mx] 内的所有质数。
# 建图时仅将两端均为非质数的边用并查集合并，得到若干不含质数的连通块。
# 枚举每个质数节点 i，遍历其相邻的非质数连通块（大小依次为 c1, c2, ...），以 i 为端点的路径数为 sum(c)，以 i 为中间点的路径数为两两乘积之和。
#
# 【图示推演】
# 示例：n = 5, edges = [[1,2],[1,3],[2,4],[2,5]]，质数：2, 3, 5
# 非质数节点：1, 4（无边相连，各自构成大小为 1 的连通块）
# 质数 2 相邻非质数块：{1}(cnt=1), {4}(cnt=1)：
#   经过 {1}: ans += 1 + 1*0 = 1, t = 1
#   经过 {4}: ans += 1 + 1*1 = 2, t = 2  (共 3 条: 1-2, 4-2, 1-2-4)
# 质数 3 相邻非质数块：{1}(cnt=1) => ans += 1  (共 4 条)
#
# 【复杂度分析】
# - 时间复杂度 O(n * alpha(n))，埃氏筛预处理后并查集操作近似线性。
# - 空间复杂度 O(n)，用于存储邻接表、并查集与质数表。
# ============================================================================

class UnionFind:
    def __init__(self, n):
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x):
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a, b):
        pa, pb = self.find(a), self.find(b)
        if pa == pb:
            return False
        if self.size[pa] > self.size[pb]:
            self.p[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.p[pa] = pb
            self.size[pb] += self.size[pa]
        return True


mx = 10**5 + 10
prime = [True] * (mx + 1)
prime[0] = prime[1] = False
for i in range(2, mx + 1):
    if prime[i]:
        # 埃氏筛从 i*i 开始标记合数
        for j in range(i * i, mx + 1, i):
            prime[j] = False


class Solution:
    def countPaths(self, n: int, edges: list[list[int]]) -> int:
        g = [[] for _ in range(n + 1)]
        uf = UnionFind(n + 1)
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)
            # 两端均非质数时合并连通块
            if prime[u] + prime[v] == 0:
                uf.union(u, v)

        ans = 0
        for i in range(1, n + 1):
            if prime[i]:
                t = 0
                for j in g[i]:
                    if not prime[j]:
                        cnt = uf.size[uf.find(j)]
                        # 累加质数 i 作为端点的路径数
                        ans += cnt
                        # 累加质数 i 连接不同非质数块的路径数
                        ans += t * cnt
                        t += cnt
        return ans
