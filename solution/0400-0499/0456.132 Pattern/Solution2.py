# ============================================================================
# 456. 132 模式 - 方法二：离散化 + 树状数组
#
# 【题目描述】
# 给你一个整数数组 nums ，数组中共有 n 个整数。132 模式的子序列 由三个整数 nums[i]、nums[j] 和 nums[k] 组成，并同时满足：i 和 nums[i] 。
#
# 如果 nums 中存在 132 模式的子序列 ，返回 true ；否则，返回 false 。
#
# 示例 1：
#
# 输入：nums = [1,2,3,4]
# 输出：false
# 解释：序列中不存在 132 模式的子序列。
#
# 示例 2：
#
# 输入：nums = [3,1,4,2]
# 输出：true
# 解释：序列中有 1 个 132 模式的子序列： [1, 4, 2] 。
#
# 示例 3：
#
# 输入：nums = [-1,3,2,0]
# 输出：true
# 解释：序列中有 3 个 132 模式的的子序列：[-1, 3, 2]、[-1, 3, 0] 和 [-1, 2, 0] 。
#
# 提示：
#
# - n == nums.length
#
# - 1
#
# - -10^9
#
# 【算法思路】
# 预处理前缀最小值数组 left，其中 left[j] 表示 nums[0..j-1] 中的最小值，即以 nums[j] 作为「3」时最优的左侧「1」。
# 对 nums 所有数值排序去重进行离散化映射，使用树状数组动态维护在位置 j 右侧出现过的元素频次。
# 从右向左枚举中间位置 j：将 nums[j] 与 left[j] 分别离散化为 x 与 y；若 x > y 且树状数组中区间 (y, x - 1] 的元素个数大于 0（即 query(x - 1) > query(y)），说明右侧存在满足 left[j] < nums[k] < nums[j] 的元素，返回 true；否则将 x 加入树状数组。
#
# 【图示推演】
# 以 nums = [3, 1, 4, 2] 为例，离散化映射 {1->1, 2->2, 3->3, 4->4}：
# left = [inf, 3, 1, 1, 1]（left[j] 为下标 j 左侧最小值）
# j=3(val=2): left[3]=1, x=2, y=1 -> query(1)-query(1)=0 -> 更新 tree(2, +1)
# j=2(val=4): left[2]=1, x=4, y=1 -> query(3)-query(1)=1 > 0 -> 命中 2！返回 true。
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序离散化与 n 次树状数组单点更新、前缀查询均耗时 O(log n)。
# 空间复杂度：O(n)，用于存储离散化数组、前缀最小值及树状数组。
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
    def find132pattern(self, nums: list[int]) -> bool:
        s = sorted(set(nums))
        n = len(nums)
        left = [inf] * (n + 1)
        # 预处理位置 i 左侧所有元素的最小值 left[i]
        for i, x in enumerate(nums):
            left[i + 1] = min(left[i], x)
        tree = BinaryIndexedTree(len(s))
        # 从右往左枚举中间元素 nums[i]，将右侧元素逐步录入树状数组
        for i in range(n - 1, -1, -1):
            x = bisect_left(s, nums[i]) + 1
            y = bisect_left(s, left[i]) + 1
            # 判断树状数组中在 (y, x) 范围内的元素计数是否大于 0
            if x > y and tree.query(x - 1) > tree.query(y):
                return True
            tree.update(x, 1)
        return False
