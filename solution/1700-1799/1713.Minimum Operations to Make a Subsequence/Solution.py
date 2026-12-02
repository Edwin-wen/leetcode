# ============================================================================
# 1713. 得到子序列的最少操作次数 - 方法一：最长递增子序列 + 树状数组
# 【算法思路】
# 最少插入次数等于 target 的长度 m 减去 target 与 arr 的最长公共子序列（LCS）长度。由于 target 中元素互不相同，可将 target 中每个值映射为 1-based 下标。
# 过滤 arr 中不在 target 里的元素并替换为对应下标得到序列 nums，原 LCS 问题等价于求 nums 的最长严格递增子序列（LIS）；用维护前缀最大值的树状数组在 O(n log m) 内求出 LIS 长度。
# 【图示推演】
# 以 target = [5, 1, 3], arr = [9, 4, 2, 3, 4] 为例：
# 1. 映射表 d = {5: 1, 1: 2, 3: 3}
# 2. 过滤转换 arr -> nums = [3]
# 3. 树状数组求 LIS：query(2) + 1 = 1 -> ans = 1
# 4. 最少操作次数 = m - ans = 3 - 1 = 2
# 【复杂度分析】
# 时间复杂度：O(m + n log m)；空间复杂度：O(m + n)，m、n 分别为 target 和 arr 的长度。
# ============================================================================

class BinaryIndexedTree:
    __slots__ = "n", "c"

    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, v: int):
        while x <= self.n:
            self.c[x] = max(self.c[x], v)
            x += x & -x

    def query(self, x: int) -> int:
        res = 0
        while x:
            res = max(res, self.c[x])
            x -= x & -x
        return res


class Solution:
    def minOperations(self, target: list[int], arr: list[int]) -> int:
        # 将 target 元素映射为 1-based 下标
        d = {x: i for i, x in enumerate(target, 1)}
        # 过滤 arr 中属于 target 的元素并转为下标序列
        nums = [d[x] for x in arr if x in d]
        m = len(target)
        tree = BinaryIndexedTree(m)
        ans = 0
        for x in nums:
            # 用树状数组 O(log m) 查询前缀最大 LIS 并更新
            v = tree.query(x - 1) + 1
            ans = max(ans, v)
            tree.update(x, v)
        return len(target) - ans
