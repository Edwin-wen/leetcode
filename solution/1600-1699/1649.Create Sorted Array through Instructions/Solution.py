# ============================================================================
# 1649. 通过指令创建有序数组 - 方法一：树状数组
#
# 【算法思路】
# 依次插入 instructions[i] = x 时，需要统计已插入元素中严格小于 x 和严格大于 x 的个数。
# 使用树状数组维护各数值的出现频次：query(x - 1) 即严格小于 x 的元素个数，
# i - query(x) 即严格大于 x 的元素个数，取两者较小值累加至答案，再执行 update(x, 1)。
#
# 【图示推演】
# 示例：instructions = [1, 5, 6, 2]
#   i=0, x=1: query(0)=0, 0-query(1)=0 -> cost=0，插入 1
#   i=1, x=5: query(4)=1, 1-query(5)=0 -> cost=0，插入 5
#   i=2, x=6: query(5)=2, 2-query(6)=0 -> cost=0，插入 6
#   i=3, x=2: query(1)=1, 3-query(2)=2 -> cost=min(1,2)=1，总代价=1
#
# 【复杂度分析】
# 时间复杂度：O(n log M)，其中 n 为指令长度，M 为元素最大值。
# 空间复杂度：O(M)，树状数组存储空间。
# ============================================================================

class BinaryIndexedTree:
    def __init__(self, n):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, v: int):
        while x <= self.n:
            self.c[x] += v
            # 沿 lowbit 向上更新包含 x 的区间计数
            x += x & -x

    def query(self, x: int) -> int:
        s = 0
        while x:
            s += self.c[x]
            # 沿 lowbit 向下累加 [1, x] 的前缀频次
            x -= x & -x
        return s


class Solution:
    def createSortedArray(self, instructions: list[int]) -> int:
        m = max(instructions)
        tree = BinaryIndexedTree(m)
        ans = 0
        mod = 10**9 + 7
        for i, x in enumerate(instructions):
            # 严格小于 x 的个数为 query(x-1)，严格大于 x 的个数为 i-query(x)
            cost = min(tree.query(x - 1), i - tree.query(x))
            ans += cost
            # 将 x 插入树状数组，频次加 1
            tree.update(x, 1)
        return ans % mod
