# ============================================================================
# 2659. 将数组清空 - 方法二：哈希表 + 排序 + 树状数组
# 【题目描述】
# 给你一个包含若干 互不相同 整数的数组 nums ，你需要执行以下操作 直到数组为空 ：
#
# - 如果数组中第一个元素是当前数组中的 最小值 ，则删除它。
#
# - 否则，将第一个元素移动到数组的 末尾 。
#
# 请你返回需要多少个操作使 nums 为空。
#
# 示例 1：
#
# 输入：nums = [3,4,-1]
# 输出：5
#
# |
#
# | Operation |
# | Array |
#
# |
#
# | 1 |
# | [4, -1, 3] |
#
# | 2 |
# | [-1, 3, 4] |
#
# | 3 |
# | [3, 4] |
#
# | 4 |
# | [4] |
#
# | 5 |
# | [] |
#
# 示例 2：
#
# 输入：nums = [1,2,4,3]
# 输出：5
#
# |
#
# | Operation |
# | Array |
#
# |
#
# | 1 |
# | [2, 4, 3] |
#
# | 2 |
# | [4, 3] |
#
# | 3 |
# | [3, 4] |
#
# | 4 |
# | [4] |
#
# | 5 |
# | [] |
#
# 示例 3：
#
# 输入：nums = [1,2,3]
# 输出：3
#
# |
#
# | Operation |
# | Array |
#
# |
#
# | 1 |
# | [2, 3] |
#
# | 2 |
# | [3] |
#
# | 3 |
# | [] |
#
# 提示：
#
# - 1 <= nums.length <= 10^5
#
# - -10^9 <= nums[i] <= 10^9
#
# - nums 中的元素 互不相同 。
#
# 【算法思路】
# 与方法一思想一致：按值升序确定删除顺序，将已删除的原下标在树状数组中单点加 1。
# 从下标 i 移动到下一个待删下标 j 时，用 tree.query(j + 1) - tree.query(i + 1) 计算区间内已删元素数并扣除，若 i > j 则加上绕环步数 n - k。
# 【图示推演】
# nums = [1, 2, 4, 3] -> pos={1:0, 2:1, 4:2, 3:3}，排序后 [1, 2, 3, 4]：
#   删 1 (下标 0): ans = 1
#   0->1: d=1 (ans=2); 1->3: d=2 (ans=4); 3->2 (绕环): d=-1 - (-0) + (4-2) = 1 -> ans=5
# 【复杂度分析】
# 时间复杂度：O(n log n)。
# 空间复杂度：O(n)。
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
    def countOperationsToEmptyArray(self, nums: list[int]) -> int:
        pos = {x: i for i, x in enumerate(nums)}
        nums.sort()
        # 删除首个最小值所需的初始步数
        ans = pos[nums[0]] + 1
        n = len(nums)
        tree = BinaryIndexedTree(n)
        for k, (a, b) in enumerate(pairwise(nums)):
            i, j = pos[a], pos[b]
            # 树状数组前缀和之差即两下标间已删除元素个数
            d = j - i - tree.query(j + 1) + tree.query(i + 1)
            # 若 i > j 则加上绕环步数 n - k，并在树状数组中标记 i 已删
            ans += d + (n - k) * int(i > j)
            tree.update(i + 1, 1)
        return ans
