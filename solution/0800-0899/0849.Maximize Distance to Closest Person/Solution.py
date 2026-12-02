# ============================================================================
# 849. 到最近的人的最大距离 - 方法一：一次遍历
# 【算法思路】
# 空座位的最优选择只可能出现在三类位置：最左侧连续空段、最右侧连续空段、或两个有人座位之间的空段中点。
# 一次遍历记录第一个有人座位下标 first、最后一个有人座位下标 last，以及相邻两个有人座位的最大间距 d。
# 最终答案取 max(first, n - last - 1, d / 2) 即可。
#
# 【图示推演】
# seats = [1, 0, 0, 0, 1, 0, 1], n = 7
# 下标:    0  1  2  3  4  5  6
# 扫描 i=0: first=0, last=0
# 扫描 i=4: d = max(0, 4-0) = 4, last=4  (中点下标 2 距两端为 4/2=2)
# 扫描 i=6: d = max(4, 6-4) = 4, last=6
# 答案 = max(first=0, n-1-last=0, d/2=2) = 2
#
# 【复杂度分析】
# 时间复杂度：O(n)，只需一次线性扫描。
# 空间复杂度：O(1)，只使用常数个辅助变量。
# ============================================================================

class Solution:
    def maxDistToClosest(self, seats: list[int]) -> int:
        first = last = None
        d = 0
        for i, c in enumerate(seats):
            if c:
                # 更新相邻两个 1 之间的最大间隔 d
                if last is not None:
                    d = max(d, i - last)
                if first is None:
                    first = i
                last = i
        # 比较左端空段 first、右端空段及中间段中点距离 d // 2
        return max(first, len(seats) - last - 1, d // 2)
