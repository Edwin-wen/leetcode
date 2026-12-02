# ============================================================================
# 1052. 爱生气的书店老板 - 方法一：定长滑动窗口
#
# 【算法思路】
# 老板不生气的分钟（grumpy[i] == 0）里的顾客一定会满意，可先直接累加为固定满意人数 tot。
# 秘密技巧能连续消除 minutes 分钟内的生气状态，因此只需在所有长度为 minutes 的窗口中，找出能挽回的最大生气顾客数 mx，答案即为 tot + mx。
#
# 【图示推演】
# customers = [1, 0, 1, 2, 1, 1, 7, 5], grumpy = [0, 1, 0, 1, 0, 1, 0, 1], minutes = 3
# 固定满意客流 tot = 1 + 1 + 1 + 7 = 10
# 生气客流序列:      [0, 0, 0, 2, 0, 1, 0, 5]
# 窗口 [0..2]: 0+0+0 = 0  -> mx = 0
# 窗口 [3..5]: 2+0+1 = 3  -> mx = 3
# 窗口 [5..7]: 1+0+5 = 6  -> mx = 6 (最优窗口在最后 3 分钟)
# 最终答案: tot + mx = 10 + 6 = 16
#
# 【复杂度分析】
# 时间复杂度：O(n)，仅需单次线性扫描；空间复杂度：O(1)。
# ============================================================================

class Solution:
    def maxSatisfied(
        self, customers: list[int], grumpy: list[int], minutes: int
    ) -> int:
        # 计算前 minutes 分钟窗口内可挽回的生气顾客数作为初始最大值
        mx = cnt = sum(c * g for c, g in zip(customers[:minutes], grumpy))
        for i in range(minutes, len(customers)):
            cnt += customers[i] * grumpy[i]
            # 右移窗口并更新窗口内生气顾客总和，随后加上所有不生气时段顾客数
            cnt -= customers[i - minutes] * grumpy[i - minutes]
            mx = max(mx, cnt)
        return sum(c * (g ^ 1) for c, g in zip(customers, grumpy)) + mx
