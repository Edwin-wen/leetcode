# ============================================================================
# 3915. 距离至少为 K 的交替子序列的最大和 - 方法一：动态规划 + 树状数组
# 【算法思路】
# 设 f[i][0] 表示以 i 结尾且末位为谷（需接在更大峰后）的最大和，f[i][1] 表示以 i 结尾且末位为峰（需接在更小谷后）的最大和。
# 将 nums 离散化到 [1, m]，用两棵树状数组分别维护值域前缀最大（bit0 维护 f[j][0]）与值域后缀最大（bit1 反转下标 m+1-r 维护 f[j][1]）。处理下标 i 时先将 i-k 的状态插入树状数组，保证参与转移的前驱天然满足距离 >= k。
# 【图示推演】
# 以 nums = [5, 4, 2], k = 2 为例（离散化: 2->1, 4->2, 5->3）：
# i=0(5, r=3): 无前驱 -> f[0][0]=5, f[0][1]=5
# i=1(4, r=2): i<k 无前驱 -> f[1][0]=4, f[1][1]=4
# i=2(2, r=1): 先插入 i-k=0(r=3): bit0[3]=5, bit1[1]=5
#   f[2][0] = 2 + bit1.query(3-1) = 2 + 5 = 7；f[2][1] = 2 + bit0.query(0) = 2 -> ans = 7
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序离散化及每步树状数组查询更新均为 O(log n)。
# 空间复杂度：O(n)，用于存储离散化数组、DP 数组与两棵树状数组。
# ============================================================================

class BinaryIndexedTree:
    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, val: int) -> None:
        while x <= self.n:
            self.c[x] = max(self.c[x], val)
            x += x & -x

    def query(self, x: int) -> int:
        ans = 0
        while x > 0:
            ans = max(ans, self.c[x])
            x -= x & -x
        return ans


class Solution:
    def maxAlternatingSum(self, nums: list[int], k: int) -> int:
        # 排序去重并建立值到离散化排名的映射
        vals = sorted(set(nums))
        m = len(vals)
        rank = {v: i + 1 for i, v in enumerate(vals)}
        bit0 = BinaryIndexedTree(m)
        bit1 = BinaryIndexedTree(m)
        n = len(nums)
        f = [[0, 0] for _ in range(n)]
        ans = 0
        for i, x in enumerate(nums):
            # 延迟至下标 i 时才将 i-k 的状态入树，保证前驱距离至少为 k
            if i >= k:
                r = rank[nums[i - k]]
                bit0.update(r, f[i - k][0])
                bit1.update(m + 1 - r, f[i - k][1])
            r = rank[x]
            # 谷接在更大峰后（查 bit1 后缀最大），峰接在更小谷后（查 bit0 前缀最大）
            f[i][0] = x + bit1.query(m - r)
            f[i][1] = x + bit0.query(r - 1)
            ans = max(ans, f[i][0], f[i][1])
        return ans
