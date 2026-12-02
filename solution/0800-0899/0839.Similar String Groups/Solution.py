# ============================================================================
# 839. 相似字符串组 - 方法一：并查集
# 【算法思路】
# 题目保证 strs 中所有字符串互为字母异位词，因此两个字符串相似（相等或交换两个位置后相等）当且仅当它们对应位置字符不同的个数 diff <= 2。
# 相似关系具有传递性，相似字符串组的数量即无向图的连通分量个数，适合用带路径压缩和按秩合并的并查集维护。
# 初始连通分量数为 n，枚举所有字符串对 (i, j)：若 diff <= 2 且并查集合并成功，则连通分量数减 1；最终剩余的连通分量数即为答案。
# 【图示推演】
# 以 strs = [「tars」, 「rats」, 「arts」, 「star」] 为例（初始 cnt = 4）：
#   (0,1) tars vs rats: diff=2 -> 合并，cnt=3 ({0,1}, {2}, {3})
#   (1,2) rats vs arts: diff=2 -> 合并，cnt=2 ({0,1,2}, {3})
#   star 与其余串 diff 均 > 2 -> 独立成组，最终返回 2。
# 【复杂度分析】
# 时间复杂度：O(n^2 * (m + α(n)))，枚举 O(n^2) 对字符串，每对比较耗时 O(m)。
# 空间复杂度：O(n)，用于并查集的父指针数组与集合大小数组。
# ============================================================================

class UnionFind:
    def __init__(self, n):
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x):
        if self.p[x] != x:
            # 递归路径压缩查找根节点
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


class Solution:
    def numSimilarGroups(self, strs: list[str]) -> int:
        n, m = len(strs), len(strs[0])
        uf = UnionFind(n)
        for i, s in enumerate(strs):
            for j, t in enumerate(strs[:i]):
                # 异位词至多 2 处不同即相似，成功合并后连通分量数减 1
                if sum(s[k] != t[k] for k in range(m)) <= 2 and uf.union(i, j):
                    # 每合并两个不同集合，相似组总数减 1
                    n -= 1
        return n
