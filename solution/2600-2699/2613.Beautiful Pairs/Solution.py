# ============================================================================
# 2613. 美数对 - 方法一：排序 + 分治
# 【题目描述】
# 给定两个长度相同的 下标从 0 开始 的整数数组 nums1 和 nums2 ，如果 |nums1[i] - nums1[j]| + |nums2[i] - nums2[j]| 在所有可能的下标对中是最小的，其中 i < j ，则称下标对 (i,j) 为 美 数对，
#
# 返回美数对。如果有多个美数对，则返回字典序最小的美数对。
#
# 注意：
#
# - |x| 表示 x 的绝对值。
#
# - 一对索引 (i1, j1) 在字典序意义下小于 (i2, j2) ，当且仅当 i1 < i2 或 i1 == i2 且 j1 < j2 。
#
# 示例 1 ：
#
# 输入：nums1 = [1,2,3,2,4], nums2 = [2,3,1,2,3]
# 输出：[0,3]
# 解释：取下标为 0 和下标为 3 的数对，计算出 |nums1[0]-nums1[3]| + |nums2[0]-nums2[3]| 的值为 1 ，这是我们能够得到的最小值。
#
# 示例 2 ：
#
# 输入：nums1 = [1,2,4,3,2,5], nums2 = [1,4,2,3,5,1]
# 输出：[1,4]
# 解释：取下标为 1 和下标为 4 的数对，计算出 |nums1[1]-nums1[4]| + |nums2[1]-nums2[4]| 的值为 1，这是我们可以达到的最小值。
#
# 提示：
#
# - 2 <= nums1.length, nums2.length <= 10^5
#
# - nums1.length == nums2.length
#
# - 0 <= nums1_i_ <= nums1.length
#
# - 0 <= nums2_i <= nums2.length
#
# 【算法思路】
# 问题等价于在二维平面上求曼哈顿距离最小的点对，距离相同时取下标字典序最小的一对。
# 先用哈希表检查是否存在重合点：重合点距离为 0，若存在则直接返回字典序最小的重复点下标对。
# 无重合点时，将所有点按 x 坐标排序后分治：先递归求左右两半的最优解 (d1, pi1, pj1)，再收集距中线 x 横向距离不超过 d1 的带状区域点集，
# 按 y 坐标排序后扫描纵坐标差不超过 d1 的点对，用曼哈顿距离与下标字典序更新当前区间最优解。
# 【图示推演】
# points 按 x 排序后分治区间 [l, r]，中线横坐标为 x = points[m].x：
#   左半最优 d_L | 右半最优 d_R -> 合并取更优者 d1
#   带状区域 |p.x - x| <= d1 内按 y 排序，仅枚举 t[j].y - t[i].y <= d1 的点对
#   比较 (dist, min(i,j), max(i,j)) 更新全局最小曼哈顿距离与最小字典序下标对
# 【复杂度分析】
# 时间复杂度：O(n log^2 n)（每层带状区域排序），实际常数极小。
# 空间复杂度：O(n)，用于存储点集、哈希表与递归栈。
# ============================================================================

class Solution:
    def beautifulPair(self, nums1: list[int], nums2: list[int]) -> list[int]:
        def dist(x1: int, y1: int, x2: int, y2: int) -> int:
            return abs(x1 - x2) + abs(y1 - y2)

        def dfs(l: int, r: int):
            if l >= r:
                return inf, -1, -1
            m = (l + r) >> 1
            x = points[m][0]
            d1, pi1, pj1 = dfs(l, m)
            d2, pi2, pj2 = dfs(m + 1, r)
            # 合并左右两半结果，距离相等时按字典序取小
            if d1 > d2 or (d1 == d2 and (pi1 > pi2 or (pi1 == pi2 and pj1 > pj2))):
                d1, pi1, pj1 = d2, pi2, pj2
            t = [p for p in points[l : r + 1] if abs(p[0] - x) <= d1]
            t.sort(key=lambda x: x[1])
            for i in range(len(t)):
                for j in range(i + 1, len(t)):
                    # 带状区域按 y 排序，纵坐标差超过 d1 时剪枝
                    if t[j][1] - t[i][1] > d1:
                        break
                    pi, pj = sorted([t[i][2], t[j][2]])
                    d = dist(t[i][0], t[i][1], t[j][0], t[j][1])
                    if d < d1 or (d == d1 and (pi < pi1 or (pi == pi1 and pj < pj1))):
                        d1, pi1, pj1 = d, pi, pj
            return d1, pi1, pj1

        pl = defaultdict(list)
        for i, (x, y) in enumerate(zip(nums1, nums2)):
            pl[(x, y)].append(i)
        points = []
        for i, (x, y) in enumerate(zip(nums1, nums2)):
            # 存在重合点则最小距离为 0，直接返回
            if len(pl[(x, y)]) > 1:
                return [i, pl[(x, y)][1]]
            points.append((x, y, i))
        points.sort()
        _, pi, pj = dfs(0, len(points) - 1)
        return [pi, pj]
