# ============================================================================
# 2426. 满足不等式的数对数目 - 方法一：树状数组
#
# 【算法思路】
# 将原不等式 nums1[i] - nums1[j] <= nums2[i] - nums2[j] + diff 移项变形为 (nums1[i] - nums2[i]) <= (nums1[j] - nums2[j]) + diff。
# 令 v[k] = nums1[k] - nums2[k]，问题转化为统计满足 i < j 且 v[i] <= v[j] + diff 的数对 (i, j) 个数。
# 由于元素值域在 [-10^4, 10^4]，v[k] + diff 在 [-30000, 30000]，加上偏移量 40000 映射到正整数下标后，用树状数组动态维护已遍历的 v[i] 频次，边查询前缀和边单点更新。
#
# 【图示推演】
# 示例: nums1 = [3, 2, 5], nums2 = [2, 2, 1], diff = 1
# 计算差值 v[k] = nums1[k] - nums2[k] -> v = [1, 0, 4]
# j=0, v=1: 查询 <= 1+1=2 的个数 -> 0; 插入 1 -> 树状数组: {1}
# j=1, v=0: 查询 <= 0+1=1 的个数 -> 1; 插入 0 -> 树状数组: {0, 1}
# j=2, v=4: 查询 <= 4+1=5 的个数 -> 2; 插入 4 -> 累计答案 = 0+1+2 = 3
#
# 【复杂度分析】
# - 时间复杂度：O(n log M)，其中 n 为数组长度，M = 10^5 为值域平移后的树状数组大小。
# - 空间复杂度：O(M)，树状数组占用固定大小空间。
# ============================================================================

class BinaryIndexedTree:
    def __init__(self, n):
        self.n = n
        self.c = [0] * (n + 1)

    @staticmethod
    def lowbit(x):
        return x & -x

    def update(self, x, delta):
        # 单点更新：将位置 x 的频次增加 delta 并向上传播
        while x <= self.n:
            self.c[x] += delta
            x += BinaryIndexedTree.lowbit(x)

    def query(self, x):
        s = 0
        # 前缀和查询：统计不超过 x 的已插入元素个数
        while x:
            s += self.c[x]
            x -= BinaryIndexedTree.lowbit(x)
        return s


class Solution:
    def numberOfPairs(self, nums1: list[int], nums2: list[int], diff: int) -> int:
        tree = BinaryIndexedTree(10**5)
        ans = 0
        for a, b in zip(nums1, nums2):
            v = a - b
            # 查询左侧满足 v[i] <= v + diff 的元素个数（加 40000 避免非正下标）
            ans += tree.query(v + diff + 40000)
            # 将当前差值 v 对应位置频次加 1
            tree.update(v + 40000, 1)
        return ans
