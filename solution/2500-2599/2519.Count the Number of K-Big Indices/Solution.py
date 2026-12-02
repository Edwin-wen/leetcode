# ============================================================================
# 2519. 统计 K-Big 索引的数量 - 方法一：双树状数组
# 【算法思路】
# 下标 i 是 k-big 当且仅当其左侧和右侧都存在至少 k 个严格小于 nums[i] 的元素。由于 1 <= nums[i] <= n，可以直接以元素值为下标建立两个树状数组 tree1（维护左侧元素频次）和 tree2（维护右侧元素频次）。
# 先将所有元素加入 tree2；随后从左到右遍历每个元素 v：先从 tree2 中删去 v，查询 tree1.query(v - 1) 和 tree2.query(v - 1) 是否均 >= k，若满足则答案加 1，最后将 v 加入 tree1。
# 【图示推演】
# 以 nums = [2, 3, 6, 5, 2, 3], k = 2 为例：
#   初始 tree1={}, tree2={2:2, 3:2, 5:1, 6:1}
#   i=2 (v=6): 移出 tree2 后，左侧 <6 有 {2,3}(2个>=2)，右侧 <6 有 {5,2,3}(3个>=2) -> ans=1
#   i=3 (v=5): 移出 tree2 后，左侧 <5 有 {2,3}(2个>=2)，右侧 <5 有 {2,3}(2个>=2) -> ans=2
#   最终返回 ans = 2。
# 【复杂度分析】
# 时间复杂度：O(n log n)，每次单点更新与前缀查询均为 O(log n)；空间复杂度：O(n)。
# ============================================================================

class BinaryIndexedTree:
    def __init__(self, n):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x, delta):
        while x <= self.n:
            self.c[x] += delta
            x += x & -x

    def query(self, x):
        s = 0
        while x:
            s += self.c[x]
            x -= x & -x
        return s


class Solution:
    def kBigIndices(self, nums: list[int], k: int) -> int:
        n = len(nums)
        tree1 = BinaryIndexedTree(n)
        tree2 = BinaryIndexedTree(n)
        for v in nums:
            # 先将所有元素插入右侧树状数组 tree2
            tree2.update(v, 1)
        ans = 0
        for v in nums:
            # 将当前元素从右侧集合移除
            tree2.update(v, -1)
            # 分别查询左侧和右侧严格小于 v 的元素个数是否均 >= k
            ans += tree1.query(v - 1) >= k and tree2.query(v - 1) >= k
            # 将当前元素加入左侧树状数组 tree1
            tree1.update(v, 1)
        return ans
