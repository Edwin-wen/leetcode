# ============================================================================
# 775. 全局倒置与局部倒置 - 方法二：树状数组
#
# 【题目描述】
# 给你一个长度为 n 的整数数组 nums ，表示由范围 [0, n - 1] 内所有整数组成的一个排列。
#
# 全局倒置 的数目等于满足下述条件不同下标对 (i, j) 的数目：
#
# - 0 <= i < j < n
#
# - nums[i] > nums[j]
#
# 局部倒置 的数目等于满足下述条件的下标 i 的数目：
#
# - 0 <= i < n - 1
#
# - nums[i] > nums[i + 1]
#
# 当数组 nums 中 全局倒置 的数量等于 局部倒置 的数量时，返回 true ；否则，返回 false 。
#
# 示例 1：
#
# 输入：nums = [1,0,2]
# 输出：true
# 解释：有 1 个全局倒置，和 1 个局部倒置。
#
# 示例 2：
#
# 输入：nums = [1,2,0]
# 输出：false
# 解释：有 2 个全局倒置，和 1 个局部倒置。
#
# 提示：
#
# - n == nums.length
#
# - 1 <= n <= 10^5
#
# - 0 <= nums[i] < n
#
# - nums 中的所有整数 互不相同
#
# - nums 是范围 [0, n - 1] 内所有数字组成的一个排列
#
# 【算法思路】
# 分别实时统计局部倒置与全局倒置的数量差 cnt = 局部倒置数 - 全局倒置数，由于局部倒置一定是全局倒置，一旦 cnt < 0 就可立即判定全局倒置更多并返回 false。
# 遍历 nums[i] 时：若 i < n - 1 且 nums[i] > nums[i+1]，局部倒置加 1；同时利用值域树状数组查询前 i 个元素中 <= nums[i] 的个数 tree.query(nums[i])，则左侧大于 nums[i] 的个数为 i - tree.query(nums[i])（即以 i 为右端点的全局倒置数），从 cnt 中减去。
# 随后在树状数组位置 nums[i] + 1 处执行单点加 1；遍历结束后若 cnt == 0 则返回 true。
#
# 【图示推演】
# 示例：nums = [1, 2, 0]
# i=0, v=1: 无局部增加, 左侧>1有0个 -> cnt=0, 更新 BIT[2]+=1
# i=1, v=2: 2>0 局部+1 -> cnt=1; 左侧>2有0个 -> cnt=1, 更新 BIT[3]+=1
# i=2, v=0: 左侧<=0有0个, 左侧>0有 2-0=2个 -> cnt=1-2=-1 < 0 -> 返回 false
#
# 【复杂度分析】
# - 时间复杂度：O(n log n)，每次查询和更新树状数组耗时 O(log n)。
# - 空间复杂度：O(n)，树状数组长度为 n + 1。
# ============================================================================

class BinaryIndexedTree:
    def __init__(self, n):
        self.n = n
        self.c = [0] * (n + 1)

    # 树状数组单点增量更新，下标范围 [1..n]
    def update(self, x, delta):
        while x <= self.n:
            self.c[x] += delta
            x += x & -x

    # 查询值域 [1..x] 中已出现的元素个数
    def query(self, x):
        s = 0
        while x:
            s += self.c[x]
            x -= x & -x
        return s


class Solution:
    def isIdealPermutation(self, nums: list[int]) -> bool:
        n = len(nums)
        tree = BinaryIndexedTree(n)
        cnt = 0
        for i, v in enumerate(nums):
            # 分别累计当前位置触发的局部倒置（+）和全局倒置（-），一旦 cnt < 0 立即返回 False
            cnt += i < n - 1 and v > nums[i + 1]
            cnt -= i - tree.query(v)
            if cnt < 0:
                return False
            tree.update(v + 1, 1)
        return True
