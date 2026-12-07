# ============================================================================
# 3607. 电网维护 - 方法一：并查集 + 有序集合
#
# 【算法思路】
# 电网拓扑结构固定且只存在电站离线操作，先用并查集将所有直接或间接相连的电站合并到同一连通块。
# 为每个连通块根节点维护一个有序集合 st[root]，初始将 1..c 全部插入各自根节点的有序集合中，表示当前在线的电站编号。
# 处理查询时：若为 [1, x]，x 在集合中则返回 x，否则若集合非空返回最小元素，空则返回 -1；若为 [2, x]，则将 x 从 st[root] 中删除。
#
# 【图示推演】
# 以 c = 5, 全部连通, queries = [[1,3],[2,1],[1,1],[2,2],[1,2]] 为例：
# 初始 st[root] = {1, 2, 3, 4, 5}
# [1,3]: 3 在线 -> 输出 3
# [2,1]: 删除 1 -> st[root] = {2, 3, 4, 5}
# [1,1]: 1 已离线，取最小在线电站 -> 输出 2
# [2,2]: 删除 2 -> st[root] = {3, 4, 5}；[1,2] -> 输出 3
#
# 【复杂度分析】
# 时间复杂度 O((c + n + q) log c)，空间复杂度 O(c)，其中 c 为电站数，n 为电缆数，q 为查询数。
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


class Solution:
    def processQueries(
        self, c: int, connections: list[list[int]], queries: list[list[int]]
    ) -> list[int]:
        uf = UnionFind(c + 1)
        for u, v in connections:
            # 利用并查集合并所有相连电站，划分独立电网
            uf.union(u, v)
        st = [SortedList() for _ in range(c + 1)]
        for i in range(1, c + 1):
            # 将每个初始在线的电站加入其所属电网根节点的 SortedList
            st[uf.find(i)].add(i)
        ans = []
        for a, x in queries:
            root = uf.find(x)
            if a == 1:
                if x in st[root]:
                    # 电站 x 在线则自行处理，否则取同电网最小在线编号（空则返回 -1）
                    ans.append(x)
                elif len(st[root]):
                    ans.append(st[root][0])
                else:
                    ans.append(-1)
            else:
                # 离线操作：将电站 x 从对应电网的有序集合中安全移除
                st[root].discard(x)
        return ans
