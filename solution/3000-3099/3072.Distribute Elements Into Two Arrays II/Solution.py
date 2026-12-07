# ============================================================================
# 3072. 将元素分配到两个数组中 II - 方法一：离散化 + 树状数组
#
# 【算法思路】
# 1. 需要动态查询 arr1 和 arr2 中严格大于 x 的元素个数，等价于「数组当前长度 - 小于等于 x 的元素个数」。
# 2. 由于 nums[i] 数值范围大，先排序离散化，将每个元素映射到 1..n 的下标；再用两棵树状数组 tree1、tree2 分别维护 arr1、arr2 中各离散值的频次前缀和。
# 3. 遍历 nums[2..n-1]，二分求离散下标，查出两数组严格大于当前值的个数 a 和 b，按规则（比 a/b，平局比长度，再平局放 arr1）追加并更新对应树状数组，最后拼接返回。
#
# 【图示推演】
# 以 nums = [2, 1, 3, 3] 为例，排序后 st = [1, 2, 3, 3]：
# 初始：arr1 = [2] (tree1 含 2), arr2 = [1] (tree2 含 1)
# x = 3：a = 1 - query1(3) = 0, b = 1 - query2(3) = 0，长度相等 -> 入 arr1 = [2, 3]
# x = 3：a = 2 - query1(3) = 0, b = 1 - query2(3) = 0，len(arr1) > len(arr2) -> 入 arr2 = [1, 3]
# 拼接 arr1 + arr2 = [2, 3, 1, 3]。
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，其中 n 为数组 nums 的长度，排序、二分及树状数组单次操作均为 O(log n)。
# 空间复杂度：O(n)，用于存储离散化数组、两棵树状数组及结果数组。
# ============================================================================

class BinaryIndexedTree:
    __slots__ = "n", "c"

    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, delta: int) -> None:
        # 树状数组单点更新，沿 lowbit 向上累加
        while x <= self.n:
            self.c[x] += delta
            x += x & -x

    def query(self, x: int) -> int:
        s = 0
        # 树状数组前缀和查询，统计小于等于 x 的元素个数
        while x:
            s += self.c[x]
            x -= x & -x
        return s


class Solution:
    def resultArray(self, nums: list[int]) -> list[int]:
        # 排序去重得到离散化映射表
        st = sorted(set(nums))
        m = len(st)
        tree1 = BinaryIndexedTree(m + 1)
        tree2 = BinaryIndexedTree(m + 1)
        tree1.update(bisect_left(st, nums[0]) + 1, 1)
        tree2.update(bisect_left(st, nums[1]) + 1, 1)
        arr1 = [nums[0]]
        arr2 = [nums[1]]
        for x in nums[2:]:
            i = bisect_left(st, x) + 1
            # 当前长度减去小于等于 x 的个数，即严格大于 x 的个数
            a = len(arr1) - tree1.query(i)
            b = len(arr2) - tree2.query(i)
            if a > b:
                arr1.append(x)
                tree1.update(i, 1)
            elif a < b:
                arr2.append(x)
                tree2.update(i, 1)
            elif len(arr1) <= len(arr2):
                arr1.append(x)
                tree1.update(i, 1)
            else:
                arr2.append(x)
                tree2.update(i, 1)
        return arr1 + arr2
