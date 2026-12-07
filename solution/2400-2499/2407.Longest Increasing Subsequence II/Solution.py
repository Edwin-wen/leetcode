# ============================================================================
# 2407. 最长递增子序列 II - 方法一：值域线段树优化 DP
# 【题目描述】
# 给你一个整数数组 nums 和一个整数 k 。
#
# 找到 nums 中满足以下要求的最长子序列：
#
# - 子序列 严格递增
#
# - 子序列中相邻元素的差值 不超过 k 。
#
# 请你返回满足上述要求的 最长子序列 的长度。
#
# 子序列 是从一个数组中删除部分元素后，剩余元素不改变顺序得到的数组。
#
# 示例 1：
#
# 输入：nums = [4,2,1,4,3,4,5,8,15], k = 3
# 输出：5
# 解释：
# 满足要求的最长子序列是 [1,3,4,5,8] 。
# 子序列长度为 5 ，所以我们返回 5 。
# 注意子序列 [1,3,4,5,8,15] 不满足要求，因为 15 - 8 = 7 大于 3 。
#
# 示例 2：
#
# 输入：nums = [7,4,5,1,8,12,4,7], k = 5
# 输出：4
# 解释：
# 满足要求的最长子序列是 [4,5,8,12] 。
# 子序列长度为 4 ，所以我们返回 4 。
#
# 示例 3：
#
# 输入：nums = [1,5], k = 1
# 输出：1
# 解释：
# 满足要求的最长子序列是 [1] 。
# 子序列长度为 1 ，所以我们返回 1 。
#
# 提示：
#
# - 1 <= nums.length <= 10^5
#
# - 1 <= nums[i], k <= 10^5
#
# 【算法思路】
# 设 f[v] 表示以数值 v 结尾、且相邻差不超过 k 的最长严格递增子序列长度。遍历到元素 v 时，其合法前驱值域为 [v - k, v - 1]，转移方程为 f[v] = max_{x in [v-k, v-1]} f[x] + 1。
# 由于值域最大为 max(nums) <= 10^5，使用值域线段树维护区间最大值：对每个元素 v，先 O(log V) 查询区间 [v - k, v - 1] 的最大值加 1 得到 t，再单点更新位置 v 的值为 t。
# 【图示推演】
# 以 nums = [4, 2, 1, 4, 3, 4, 5, 8, 15], k = 3 为例：
#   v=4: 查 [1,3] 得 0 -> f[4]=1
#   v=2: 查 [-1,1] 得 0 -> f[2]=1; v=1 -> f[1]=1
#   v=3: 查 [0,2] 得 f[2]=1 -> f[3]=2
#   v=4: 查 [1,3] 得 f[3]=2 -> f[4]=3
#   v=5: 查 [2,4] 得 f[4]=3 -> f[5]=4; v=8: 查 [5,7] 得 f[5]=4 -> f[8]=5
#   v=15: 查 [12,14] 得 0 -> f[15]=1  => 最长长度为 5
# 【复杂度分析】
# 时间复杂度：O(n log V)，其中 n 为数组长度，V = max(nums) <= 10^5 为值域上限。
# 空间复杂度：O(V)，线段树数组占用 4V 空间。
# ============================================================================

class Node:
    def __init__(self):
        self.l = 0
        self.r = 0
        self.v = 0


class SegmentTree:
    def __init__(self, n):
        self.tr = [Node() for _ in range(4 * n)]
        self.build(1, 1, n)

    def build(self, u, l, r):
        self.tr[u].l = l
        self.tr[u].r = r
        if l == r:
            return
        mid = (l + r) >> 1
        self.build(u << 1, l, mid)
        self.build(u << 1 | 1, mid + 1, r)

    def modify(self, u, x, v):
        if self.tr[u].l == x and self.tr[u].r == x:
            self.tr[u].v = v
            return
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        if x <= mid:
            self.modify(u << 1, x, v)
        else:
            self.modify(u << 1 | 1, x, v)
        self.pushup(u)

    def pushup(self, u):
        # 向上汇总左右子区间的最大值
        self.tr[u].v = max(self.tr[u << 1].v, self.tr[u << 1 | 1].v)

    def query(self, u, l, r):
        if self.tr[u].l >= l and self.tr[u].r <= r:
            return self.tr[u].v
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        v = 0
        if l <= mid:
            v = self.query(u << 1, l, r)
        if r > mid:
            v = max(v, self.query(u << 1 | 1, l, r))
        return v


class Solution:
    def lengthOfLIS(self, nums: list[int], k: int) -> int:
        tree = SegmentTree(max(nums))
        ans = 1
        for v in nums:
            # 查询值域 [v-k, v-1] 的最大 LIS 长度并加 1
            t = tree.query(1, v - k, v - 1) + 1
            ans = max(ans, t)
            # 单点更新位置 v 的最长长度
            tree.modify(1, v, t)
        return ans
