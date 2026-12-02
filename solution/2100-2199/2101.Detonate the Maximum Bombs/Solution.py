# ============================================================================
# 2101. 引爆最多的炸弹 - 方法一：有向图建模 + BFS
#
# 【算法思路】
# 1. 炸弹的引爆关系具有单向性（大半径可引爆小半径，反之未必）。枚举所有炸弹对 (i, j)，若欧氏距离 hypot(x1 - x2, y1 - y2) <= r1，则建立有向边 i -> j；若距离 <= r2，则建立有向边 j -> i。
# 2. 依次以每枚炸弹 k 为起点执行 BFS，统计从 k 出发可达的节点总数 cnt，更新最大值 ans；若某次 cnt == n，说明已引爆全部炸弹，直接提前返回 n。
#
# 【图示推演】
# bombs = [[2,1,3], [6,1,4]]
#   dist(0, 1) = 4
#   0 的半径 r0 = 3 < 4 (不能引爆 1)  -> g[0] = []
#   1 的半径 r1 = 4 >= 4 (可引爆 0)   -> g[1] = [0]
#   BFS(0) 可达 {0} (cnt=1); BFS(1) 可达 {1, 0} (cnt=2 == n -> 返回 2)
#
# 【复杂度分析】
# 时间复杂度：O(n^3)，建图 O(n^2)，最多 n 次 BFS，每次至多遍历 O(n^2) 条边。
# 空间复杂度：O(n^2)，有向图邻接表最多存储 O(n^2) 条边。
# ============================================================================

class Solution:
    def maximumDetonation(self, bombs: list[list[int]]) -> int:
        n = len(bombs)
        g = [[] for _ in range(n)]
        for i in range(n - 1):
            x1, y1, r1 = bombs[i]
            for j in range(i + 1, n):
                x2, y2, r2 = bombs[j]
                # 计算两炸弹中心距离，分别判断是否能单向引爆对方
                dist = hypot(x1 - x2, y1 - y2)
                if dist <= r1:
                    g[i].append(j)
                if dist <= r2:
                    g[j].append(i)
        ans = 0
        for k in range(n):
            vis = {k}
            q = [k]
            for i in q:
                for j in g[i]:
                    # 以炸弹 k 为起点 BFS 扩展所有可被连锁引爆的炸弹
                    if j not in vis:
                        vis.add(j)
                        q.append(j)
            # 若全部炸弹均被引爆则直接返回 n
            if len(vis) == n:
                return n
            ans = max(ans, len(vis))
        return ans
