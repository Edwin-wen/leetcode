# ============================================================================
# 493. 翻转对 - 方法二：离散化 + 树状数组
#
# 【题目描述】
# 给定一个数组 nums ，如果 i < j 且 nums[i] > 2*nums[j] 我们就将 (i, j) 称作一个重要翻转对。
#
# 你需要返回给定数组中的重要翻转对的数量。
#
# 示例 1:
#
# 输入: [1,3,2,3,1]
# 输出: 2
#
# 示例 2:
#
# 输入: [2,4,3,5,1]
# 输出: 3
#
# 注意:
#
# - 给定数组的长度不会超过50000。
#
# - 输入数组中的所有数字都在32位整数的表示范围内。
#
# 【算法思路】
# 将原数组所有元素 nums[i] 及其二倍值 2 * nums[i] 一起收集去重并排序，映射到 1..M 的离散化排名。
# 从右向左遍历数组：先查询树状数组中严格小于 nums[i] 的离散下标前缀和（即右侧已插入元素中满足 2 * nums[j] < nums[i] 的个数），再将当前元素的 2 * nums[i] 对应下标单点加一。
#
# 【图示推演】
# 以 nums = [1, 3, 2, 3, 1] 为例，离散化集合 {1, 2, 3, 4, 6} -> 排名 1..5：
# 从右往左：i=4(1) 查 <1 得 0，插入 2(rank=2)
# i=3(3) 查 <=rank(3)-1 得 1 对(即 2<3)，插入 6(rank=5)
# 依此类推累计右侧满足 2*nums[j] < nums[i] 的所有 j
#
# 【复杂度分析】
# 时间复杂度 O(n log n)，空间复杂度 O(n)。
# ============================================================================

class BinaryIndexedTree:
    def __init__(self, n):
        self.n = n
        self.c = [0] * (n + 1)

    @staticmethod
    def lowbit(x):
        return x & -x

    def update(self, x, delta):
        while x <= self.n:
            self.c[x] += delta
            x += BinaryIndexedTree.lowbit(x)

    def query(self, x):
        s = 0
        while x > 0:
            s += self.c[x]
            x -= BinaryIndexedTree.lowbit(x)
        return s


class Solution:
    def reversePairs(self, nums: list[int]) -> int:
        s = set()
        # 收集所有原值与二倍值并排序，建立从数值到 1-based 排名的映射
        for num in nums:
            s.add(num)
            s.add(num * 2)
        alls = sorted(s)
        m = {v: i for i, v in enumerate(alls, 1)}
        ans = 0
        tree = BinaryIndexedTree(len(m))
        # 从右到左遍历：先统计严格小于当前值的二倍值个数
        for num in nums[::-1]:
            ans += tree.query(m[num] - 1)
            # 再将当前数字的二倍值更新到树状数组中
            tree.update(m[num * 2], 1)
        return ans
