# ============================================================================
# 721. 账户合并 - 方法一：并查集 + 哈希表
#
# 【算法思路】
# 两个账户只要共享至少一个邮箱，就必然属于同一个人，且这种同属关系具有传递性，适合使用并查集在「账户下标 0..n-1」这一层维护连通分量。
# 具体分三步：
# 1) 建图合并：遍历每个账户 i 的所有邮箱 email，利用哈希表 d 记录「email -> 首次出现的账户下标」。若该邮箱已出现过，说明账户 i 与 d[email] 属于同一人，调用 uf.unite(i, d[email]) 合并；否则记录 d[email] = i。
# 2) 按连通分量归集邮箱：再次遍历账户 i，查询其并查集根节点 root = uf.find(i)，将账户 i 的全部邮箱并入集合 g[root] 中去重。
# 3) 排序组装输出：对每个连通分量 root，将 g[root] 中的邮箱按 ASCII 字典序升序排列，在头部拼上账户姓名 accounts[root][0] 即可。
#
# 【图示推演】
# 示例：accounts = [[「John」,「a@」,「b@」], [「John」,「c@」], [「John」,「a@」,「d@」]]
# 1) 遍历邮箱：
#    i=0: d={「a@」:0, 「b@」:0}
#    i=1: d={..., 「c@」:1}
#    i=2: 「a@」已在 d[「a@」]=0 -> union(2, 0)；记录「d@」:2
# 2) 归集：账户 0 和 2 同属一个根，合并邮箱 {「a@」,「b@」,「d@」}；账户 1 独立 {「c@」}
# 3) 排序输出：[[「John」,「a@」,「b@」,「d@」], [「John」,「c@」]]
#
# 【复杂度分析】
# - 时间复杂度：O(M log M)，其中 M 为所有账户的邮箱总数，并查集操作近似 O(M * alpha(n))，对归集后的邮箱排序耗时 O(M log M)。
# - 空间复杂度：O(M)，哈希表 d 与归集映射 g 共存储不超过 M 个邮箱字符串。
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
        # 按集合规模合并，将小集合并入大集合
        if self.size[pa] > self.size[pb]:
            self.p[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.p[pa] = pb
            self.size[pb] += self.size[pa]
        return True


class Solution:
    def accountsMerge(self, accounts: list[list[str]]) -> list[list[str]]:
        uf = UnionFind(len(accounts))
        d = {}
        for i, (_, *emails) in enumerate(accounts):
            for email in emails:
                # 若当前邮箱已登记过归属账户，合并两个账户连通分量
                if email in d:
                    uf.union(i, d[email])
                else:
                    d[email] = i
        g = defaultdict(set)
        for i, (_, *emails) in enumerate(accounts):
            # 把同根账户下的所有邮箱聚拢到同一去重集合中
            root = uf.find(i)
            g[root].update(emails)
        # 将姓名拼在排序后的邮箱列表前端形成最终账户
        return [[accounts[root][0]] + sorted(emails) for root, emails in g.items()]
