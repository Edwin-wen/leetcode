# ============================================================================
# 3299. 连续子序列的和 - 方法一：枚举贡献
# 【算法思路】
# 将所有连续子序列拆分为「长度 >= 2 的连续递增子序列」「长度 >= 2 的连续递减子序列」和「长度为 1 的单元素子序列」三部分分别统计贡献。
# 在 calc(nums) 中，用哈希表从左到右统计以 nums[i]-1 结尾的递增子序列数 left[i]，再从右到左统计以 nums[i]+1 开头的递增子序列数 right[i]，则 nums[i] 在长度 >= 2 的递增子序列中出现 (left[i] + right[i] + left[i] * right[i]) 次；反转数组再调一次 calc 即得递减部分，最后加上全数组元素和。
# 【图示推演】
# nums = [1, 4, 2, 3]
# 递增 calc: left=[0, 0, 1, 2], right=[2, 0, 1, 0]
#   贡献: 1*(0+2+0) + 4*0 + 2*(1+1+1) + 3*(2+0+0) = 2 + 0 + 6 + 6 = 14
# 反转 [3, 2, 4, 1] 递减 calc -> 仅 [4, 3] 贡献 4+3 = 7; 单元素和 1+4+2+3 = 10
# 总和 = 14 + 7 + 10 = 31
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为数组 nums 的长度，正反各扫描常数次。
# 空间复杂度：O(n)，用于存储 left、right 数组和哈希表 cnt。
# ============================================================================

class Solution:
    def getSum(self, nums: list[int]) -> int:
        def calc(nums: list[int]) -> int:
            n = len(nums)
            left = [0] * n
            right = [0] * n
            cnt = Counter()
            for i in range(1, n):
                # 从左到右维护以各值结尾的递增子序列数，得到 left[i]
                cnt[nums[i - 1]] = (cnt[nums[i - 1]] + 1 + cnt[nums[i - 1] - 1]) % mod
                left[i] = cnt[nums[i] - 1]
            cnt = Counter()
            for i in range(n - 2, -1, -1):
                # 从右到左维护以各值开头的递增子序列数，得到 right[i]
                cnt[nums[i + 1]] = (cnt[nums[i + 1]] + 1 + cnt[nums[i + 1] + 1]) % mod
                right[i] = cnt[nums[i] + 1]
            # 按贡献公式汇总长度 >= 2 的递增子序列元素和
            return sum((l + r + l * r) * x for l, r, x in zip(left, right, nums)) % mod

        mod = 10**9 + 7
        x = calc(nums)
        # 反转数组复用 calc 求递减贡献，最后加上单元素和
        nums.reverse()
        y = calc(nums)
        return (x + y + sum(nums)) % mod
