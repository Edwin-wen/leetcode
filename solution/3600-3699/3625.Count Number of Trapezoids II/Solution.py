# ============================================================================
# 3625. 统计梯形的数目 II - 方法一：哈希表 + 枚举
# 【算法思路】
# 枚举所有点对，计算两点连线的斜率 k 与截距 b（垂直线记 k 为极大值、b = x1），用 cnt1[k][b] 统计每条直线上的点对数；同一斜率 k 下，不同截距 b 的点对两两组合可构成至少有一对平行边的梯形。
# 由于平行四边形有两对平行边，在 cnt1 中会被重复统计两次；利用「平行四边形对角线中点重合且斜率不同」的性质，用 cnt2[p][k] 统计中点编码 p 与斜率 k 的点对数，将同一中点下不同斜率的点对组合数从答案中扣除一次即可去重。
# 【图示推演】
# 点对 (x1,y1),(x2,y2) -> 直线 (k, b) 与中点编码 p=(x1+x2+2000)*4001+(y1+y2+2000)：
#   cnt1[k] 中不同截距计数 t1, t2, ... -> 累加 sum(s * t) 得所有含平行边的四边形（平行四边形计 2 次）
#   cnt2[p] 中不同斜率计数 t1, t2, ... -> 扣除 sum(s * t) 恰好减去每个平行四边形多计的 1 次
# 【复杂度分析】
# 时间复杂度：O(n^2)，枚举所有点对并遍历哈希表；空间复杂度：O(n^2)，哈希表最多存储 O(n^2) 条点对信息。
# ============================================================================

class Solution:
    def countTrapezoids(self, points: list[list[int]]) -> int:
        n = len(points)

        # cnt1: k -> (b -> count)
        cnt1: dict[float, dict[float, int]] = defaultdict(lambda: defaultdict(int))
        # cnt2: p -> (k -> count)
        cnt2: dict[int, dict[float, int]] = defaultdict(lambda: defaultdict(int))

        for i in range(n):
            x1, y1 = points[i]
            for j in range(i):
                x2, y2 = points[j]
                dx, dy = x2 - x1, y2 - y1

                # 计算点对连线的斜率 k 与截距 b，垂直线单独处理
                if dx == 0:
                    k = 1e9
                    b = x1
                else:
                    k = dy / dx
                    b = (y1 * dx - x1 * dy) / dx

                cnt1[k][b] += 1

                # 平移并编码中点坐标，步长 4001 避免哈希冲突
                p = (x1 + x2 + 2000) * 4001 + (y1 + y2 + 2000)
                cnt2[p][k] += 1

        ans = 0

        for e in cnt1.values():
            s = 0
            for t in e.values():
                # 统计同斜率不同截距的点对组合数（含平行四边形重复计数）
                ans += s * t
                s += t

        for e in cnt2.values():
            s = 0
            for t in e.values():
                # 扣除同中点不同斜率的点对组合数，消除平行四边形重复计数
                ans -= s * t
                s += t

        return ans
