# ============================================================================
# 947. 移除最多的同行或同列石头 - 方法一：并查集
# 【算法思路】
# 同行或同列的石头可以相互连通，同一个连通块内最终只需保留 1 块石头，其余石头均可按生成树叶子顺序依次移除，因此最大移除数等于总石头数减去连通分量数。
# 枚举所有石头对 (i, j)，若同行或同列则在并查集中执行按秩合并；每成功合并一次，连通分量数减少 1，可移除石头数增加 1，累加成功合并次数即为答案。
# 【图示推演】
# 例：stones = [[0,0], [0,1], [1,0], [2,2]]（共 4 块石头）
# 石0(0,0) 与 石1(0,1) 同行 -> 合并，ans=1
# 石0(0,0) 与 石2(1,0) 同列 -> 合并，ans=2
# 石3(2,2) 与其余均不同行同列 -> 独立连通块，最终 ans=2（4 - 2 = 2）。
# 【复杂度分析】
# 时间复杂度：O(n^2 * alpha(n))，枚举石头对并查集合并。空间复杂度：O(n)。
# ============================================================================

class UnionFind:
    def __init__(self, n):
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x):
        if self.p[x] != x:
            # 路径压缩查找根节点
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a, b):
        pa, pb = self.find(a), self.find(b)
        if pa == pb:
            return False
        # 按集合大小启发式合并
        if self.size[pa] > self.size[pb]:
            self.p[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.p[pa] = pb
            self.size[pb] += self.size[pa]
        return True


class Solution:
    def removeStones(self, stones: list[list[int]]) -> int:
        uf = UnionFind(len(stones))
        ans = 0
        for i, (x1, y1) in enumerate(stones):
            for j, (x2, y2) in enumerate(stones[:i]):
                # 同行或同列则合并，累加成功合并次数
                if x1 == x2 or y1 == y2:
                    ans += uf.union(i, j)
        return ans
