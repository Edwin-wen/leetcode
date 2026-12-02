# ============================================================================
# 1610. 可见点的最大数目 - 方法一：极角排序 + 滑动窗口
# 【算法思路】
# 与观测点 location 重合的点无论朝向如何始终可见，单独统计其个数 same；其余点用 atan2(yi - y, xi - x) 转换为相对极角并升序排序。
# 由于视野可以跨越 -π 与 +π 的分界线，将排序后的极角数组复制一份并全部加上 2π 拼接在末尾，把环形区间转化为线性数组，再用滑动窗口（或二分查找）求极角差不超过 angle（弧度制）的最大窗口长度，最终答案为 mx + same。
# 【图示推演】
# 以 points = [[2,1],[2,2],[3,3]], angle = 90, location = [1,1] 为例：
# 相对极角（角度表示）：[0°, 45°, 45°]，拼接 +360° 得 [0°, 45°, 45°, 360°, 405°, 405°]
# 窗口宽度 t = 90°：区间 [0°, 45°, 45°] 跨度 45° <= 90°，包含 3 个点
# 无重合点 same = 0，故最大可见点数为 3 + 0 = 3
# 【复杂度分析】
# 时间复杂度：O(n log n)，极角排序耗时 O(n log n)，滑动窗口扫描耗时 O(n)。
# 空间复杂度：O(n)，存储加倍后的极角数组。
#
# 【语言实现说明】
# Python 实现对每个左端点 v[i] 使用 bisect_right 二分查找不超过 v[i] + t 的最右位置，总时间复杂度仍为 O(n log n)。
# ============================================================================

class Solution:
    def visiblePoints(
        self, points: list[list[int]], angle: int, location: list[int]
    ) -> int:
        v = []
        x, y = location
        same = 0
        for xi, yi in points:
            if xi == x and yi == y:
                same += 1
            else:
                # 计算非重合点相对观测点的极角
                v.append(atan2(yi - y, xi - x))
        v.sort()
        n = len(v)
        # 拼接极角 + 2π，将环形视野转为线性区间
        v += [deg + 2 * pi for deg in v]
        t = angle * pi / 180
        # 枚举左端点并二分查找视野范围内的最右点
        mx = max((bisect_right(v, v[i] + t) - i for i in range(n)), default=0)
        return mx + same
