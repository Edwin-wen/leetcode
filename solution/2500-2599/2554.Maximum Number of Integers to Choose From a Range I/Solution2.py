# ============================================================================
# 2554. 从一个范围内选择最多整数 I - 方法二：贪心 + 二分查找
#
# 【算法思路】
# 将哨兵 0 与 n+1 加入 banned，过滤掉大于 n+1 的元素后去重并升序排序。
# 相邻两个禁选数 i 与 j 之间的开区间 [i+1, j-1] 全是连续可选整数，且优先从小到大选取最优。
# 在区间 [i+1, j-1] 内，前 mid 个数的等差数列和为 (i+1 + i+mid) * mid / 2，
# 通过二分查找求出当前剩余额度 maxSum 最多能取的个数 left，累加答案并扣减 maxSum 直到额度耗尽。
#
# 【图示推演】
# 以 banned = [1, 6, 5], n = 5, maxSum = 6 为例：
#   加哨兵并去重排序得 ban = [0, 1, 5, 6]
#   区间 (0, 1): 长度 0，取 0 个
#   区间 (1, 5) 即 [2, 3, 4]: 二分取前 2 个 (2+3=5 <= 6)，ans=2, maxSum=1
#   区间 (5, 6): 长度 0 -> 最终返回 2。
#
# 【复杂度分析】
# 时间复杂度：O(m log m + m log n)，其中 m 为 banned 长度，排序耗时 O(m log m)，每段二分耗时 O(log n)。
# 空间复杂度：O(m)，存储去重排序后的禁选数组。
# ============================================================================

class Solution:
    def maxCount(self, banned: list[int], n: int, maxSum: int) -> int:
        banned.extend([0, n + 1])
        # 加入哨兵 0 与 n+1 后去重、过滤并排序
        ban = sorted(x for x in set(banned) if x < n + 2)
        ans = 0
        for i, j in pairwise(ban):
            left, right = 0, j - i - 1
            while left < right:
                mid = (left + right + 1) >> 1
                # 二分验证当前段前 mid 个连续整数之和是否不超限
                if (i + 1 + i + mid) * mid // 2 <= maxSum:
                    left = mid
                else:
                    right = mid - 1
            ans += left
            # 扣减已选数字总和，若不大于 0 则提前结束
            maxSum -= (i + 1 + i + left) * left // 2
            if maxSum <= 0:
                break
        return ans
