# ============================================================================
# 2552. 统计上升四元组 - 方法一：枚举 + 预处理
#
# 【算法思路】
# 要求统计满足 i < j < k < l 且 nums[i] < nums[k] < nums[j] < nums[l] 的四元组个数。
# 枚举中间下标对 (j, k)（要求 nums[j] > nums[k]），则合法的 i 与 l 相互独立：
#   - f[j][k] 表示在 k 右侧（l > k）且满足 nums[l] > nums[j] 的下标 l 个数；
#   - g[j][k] 表示在 j 左侧（i < j）且满足 nums[i] < nums[k] 的下标 i 个数。
# 固定 j 从左到右扫 k 时，维护右侧大于 nums[j] 的计数 cnt，遇 nums[k] > nums[j] 则 cnt 减 1，否则记录 f[j][k]；
# 对称地固定 k 从右到左扫 j，维护左侧小于 nums[k] 的计数 cnt 得到 g[j][k]，累加 f[j][k] * g[j][k]。
#
# 【图示推演】
# 以 nums = [1, 3, 2, 4, 5] 为例，唯一满足 nums[j] > nums[k] 的中间对为 (j=1, k=2)（值 3 > 2）：
#   k=2 右侧大于 nums[1]=3 的元素有 4, 5 -> f[1][2] = 2
#   j=1 左侧小于 nums[2]=2 的元素有 1    -> g[1][2] = 1
#   该对贡献 f[1][2] * g[1][2] = 2 * 1 = 2，最终返回 2。
#
# 【复杂度分析】
# 时间复杂度：O(n^2)，其中 n 为数组长度，两次二重循环分别预处理 f 和 g。
# 空间复杂度：O(n^2)，二维数组 f 和 g 占用 O(n^2) 空间。
# ============================================================================

class Solution:
    def countQuadruplets(self, nums: list[int]) -> int:
        n = len(nums)
        f = [[0] * n for _ in range(n)]
        g = [[0] * n for _ in range(n)]
        for j in range(1, n - 2):
            # 统计 j 右侧大于 nums[j] 的元素个数，随 k 右移递减维护
            cnt = sum(nums[l] > nums[j] for l in range(j + 1, n))
            for k in range(j + 1, n - 1):
                if nums[j] > nums[k]:
                    f[j][k] = cnt
                else:
                    cnt -= 1
        for k in range(2, n - 1):
            # 统计 k 左侧小于 nums[k] 的元素个数，随 j 左移递减维护
            cnt = sum(nums[i] < nums[k] for i in range(k))
            for j in range(k - 1, 0, -1):
                if nums[j] > nums[k]:
                    g[j][k] = cnt
                else:
                    cnt -= 1
        return sum(
            # 对所有合法 (j, k) 累加 f[j][k] * g[j][k]
            f[j][k] * g[j][k] for j in range(1, n - 2) for k in range(j + 1, n - 1)
        )
