# ============================================================================
# 1395. 统计作战单位数 - 方法二：树状数组
# 【算法思路】
# 在方法一枚举中间元素的基础上，先对 rating 排序去重完成离散化，并用两棵树状数组 tree1、tree2 分别维护当前位置左侧与右侧元素的频次分布。
# 初始时将所有元素加入 tree2；从左到右遍历 i 时，将当前元素离散值 x 从 tree2 移入 tree1，即可在 O(log n) 内查得左侧更小个数 l = tree1.query(x - 1) 与右侧更大个数 r = (n - i - 1) - tree2.query(x)。
# 【图示推演】
# 以 rating = [2, 5, 3, 4, 1] 离散化为 [2, 5, 3, 4, 1] 为例：
# 初始：tree1 = {}, tree2 = {1,2,3,4,5}
# 扫到 i=2 (x=3)：tree1={2,5,3}, tree2={4,1}
# l = tree1.query(2) = 1；r = (5-2-1) - tree2.query(3) = 2 - 1 = 1
# 累加 l*r + (i-l)*(n-i-1-r) = 1*1 + 1*1 = 2
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序离散化与 n 次树状数组操作；空间复杂度：O(n)。
# ============================================================================

class BinaryIndexedTree:
    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, v: int):
        while x <= self.n:
            self.c[x] += v
            # 按 lowbit 向上更新树状数组节点
            x += x & -x

    def query(self, x: int) -> int:
        s = 0
        while x:
            s += self.c[x]
            # 按 lowbit 向下累加前缀和
            x -= x & -x
        return s


class Solution:
    def numTeams(self, rating: list[int]) -> int:
        nums = sorted(set(rating))
        m = len(nums)
        tree1 = BinaryIndexedTree(m)
        tree2 = BinaryIndexedTree(m)
        for v in rating:
            x = bisect_left(nums, v) + 1
            tree2.update(x, 1)
        n = len(rating)
        ans = 0
        for i, v in enumerate(rating):
            x = bisect_left(nums, v) + 1
            # 将当前元素从右侧树 tree2 移入左侧树 tree1
            tree1.update(x, 1)
            tree2.update(x, -1)
            # 查询左侧严格小于当前值的个数 l 与右侧严格大于的个数 r
            l = tree1.query(x - 1)
            r = n - i - 1 - tree2.query(x)
            ans += l * r
            ans += (i - l) * (n - i - 1 - r)
        return ans
