# ============================================================================
# 2013. 检测正方形 - 方法一：嵌套哈希表
#
# 【算法思路】
# 使用嵌套哈希表 cnt[x][y] 记录平面上每个点 (x, y) 出现的次数，add(x, y) 只需将对应计数加 1。
# 查询 count(x1, y1) 时，枚举数据流中所有不同的横坐标 x2（x2 != x1），由此确定正方形的边长 d = x2 - x1（面积为正）。
# 固定底边 (x1, y1)-(x2, y1) 后，另外两个顶点唯一落在上方 (x1, y1 + d), (x2, y1 + d) 或下方 (x1, y1 - d), (x2, y1 - d)，分别将三个顶点的出现次数相乘并累加即可。
#
# 【图示推演】
# 已添加点：(3,10), (11,2), (3,2)，查询 (x1, y1) = (11, 10)：
#   枚举 x2 = 3 -> d = 3 - 11 = -8
#   上方 y1 + d = 2 -> 点 (3,10), (11,2), (3,2) 计数均为 1 -> 乘积 1*1*1 = 1
#   下方 y1 - d = 18 -> 计数为 0 -> 乘积 0  ==> 返回 1
#
# 【复杂度分析】
# 时间复杂度：add 为 O(1)，count 为 O(X)，其中 X 为不同横坐标的数量（不超过 1001）。
# 空间复杂度：O(n)，其中 n 为添加的点数。
# ============================================================================

class DetectSquares:
    def __init__(self):
        self.cnt = defaultdict(Counter)

    def add(self, point: list[int]) -> None:
        x, y = point
        # 记录点 (x, y) 的出现次数
        self.cnt[x][y] += 1

    def count(self, point: list[int]) -> int:
        x1, y1 = point
        if x1 not in self.cnt:
            return 0
        ans = 0
        for x2 in self.cnt.keys():
            # 枚举与 x1 不同的横坐标 x2 并计算边长 d
            if x2 != x1:
                d = x2 - x1
                # 累加上下两个方向构成正方形的三个顶点频次乘积
                ans += self.cnt[x2][y1] * self.cnt[x1][y1 + d] * self.cnt[x2][y1 + d]
                ans += self.cnt[x2][y1] * self.cnt[x1][y1 - d] * self.cnt[x2][y1 - d]
        return ans


# Your DetectSquares object will be instantiated and called as such:
# obj = DetectSquares()
# obj.add(point)
# param_2 = obj.count(point)
