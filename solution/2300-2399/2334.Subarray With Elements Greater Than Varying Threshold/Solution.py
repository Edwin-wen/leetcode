# ============================================================================
# 2334. 元素值大于变化阈值的子数组 - 方法一：排序 + 并查集
# 【算法思路】
# 将所有元素按值从大到小排序后依次激活，并用带大小统计的并查集维护相邻已激活元素组成的连通段。
# 当激活下标 i（值为 v）并与左右已激活的邻居 i-1、i+1 合并后，v 恰好是其所在连通段的最小值。
# 记该连通段长度为 sz = size[find(i)]，若 v > threshold / sz（等价于 v * sz > threshold），则该段即为合法子数组，直接返回 sz。
# 【图示推演】
# nums = [1, 3, 4, 3, 1], threshold = 6
# 降序激活: (4,idx=2) -> 段[2], sz=1, 4 > 6/1? 否
#           (3,idx=1) -> 合并[1,2], sz=2, 3 > 6/2? 否
#           (3,idx=3) -> 合并[1,2,3], sz=3, 3 > 6/3=2? 是 => 返回 3
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序占主导，并查集合并近乎 O(n)。
# 空间复杂度：O(n)，并查集数组、排序数组及访问标记均为 O(n)。
# ============================================================================

class Solution:
    def validSubarraySize(self, nums: list[int], threshold: int) -> int:
        def find(x):
            if p[x] != x:
                p[x] = find(p[x])
            return p[x]

        def merge(a, b):
            pa, pb = find(a), find(b)
            if pa == pb:
                return
            p[pa] = pb
            size[pb] += size[pa]

        n = len(nums)
        p = list(range(n))
        size = [1] * n
        # 按元素值降序排列，依次激活元素
        arr = sorted(zip(nums, range(n)), reverse=True)
        vis = [False] * n
        for v, i in arr:
            if i and vis[i - 1]:
                # 与左右已激活的邻居合并连通段
                merge(i, i - 1)
            if i < n - 1 and vis[i + 1]:
                merge(i, i + 1)
            # 检查当前最小值 v 是否大于 threshold // 段长
            if v > threshold // size[find(i)]:
                return size[find(i)]
            vis[i] = True
        return -1
