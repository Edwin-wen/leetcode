# ============================================================================
# 497. 非重叠矩形中的随机点 - 方法一：前缀和 + 二分查找
#
# 【算法思路】
# 各矩形互不重叠且边长按包含整数点数 (x2 - x1 + 1) * (y2 - y1 + 1) 计算权重，先构造整数点个数的前缀和数组 s，保证矩形被抽中的概率严格正比于其包含的整点数。
# 每次调用 pick() 时在 [1, total] 内等概率随机取整数 v，二分查找第一个前缀和大于等于 v 的矩形，再在该矩形的 [x1, x2] 与 [y1, y2] 范围内分别独立均匀随机生成坐标。
#
# 【图示推演】
# 假设矩形 0 含 4 个整点、矩形 1 含 6 个整点：
# 前缀和 s = [0, 4, 10]，总整点数 = 10
# 随机抽 v in [1, 10]：若 v in [1..4] 二分落入矩形 0；若 v in [5..10] 落入矩形 1
# 再在选中矩形的横纵整点区间内分别随机抽样 x、y 即可保证全局所有整点等概率
#
# 【复杂度分析】
# 初始化时间复杂度 O(n)，单次 pick() 时间复杂度 O(log n)，空间复杂度 O(n)。
#
# 【语言实现说明】
# Python 实现未填充 s[0] = 0（利用 s[-1] 初始为 0），配合 bisect_left 直接返回 0-based 矩形下标。
# ============================================================================

class Solution:
    def __init__(self, rects: list[list[int]]):
        self.rects = rects
        self.s = [0] * len(rects)
        for i, (x1, y1, x2, y2) in enumerate(rects):
            # 计算各矩形整点数前缀和（i=0 时利用列表末位初始值 0）
            self.s[i] = self.s[i - 1] + (x2 - x1 + 1) * (y2 - y1 + 1)

    def pick(self) -> list[int]:
        v = random.randint(1, self.s[-1])
        # 随机取点序号 v 后用 bisect_left 定位所属矩形
        idx = bisect_left(self.s, v)
        x1, y1, x2, y2 = self.rects[idx]
        # 在命中的矩形范围内随机返回一个整数坐标
        return [random.randint(x1, x2), random.randint(y1, y2)]


# Your Solution object will be instantiated and called as such:
# obj = Solution(rects)
# param_1 = obj.pick()
