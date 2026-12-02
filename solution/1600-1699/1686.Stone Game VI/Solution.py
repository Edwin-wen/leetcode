# ============================================================================
# 1686. 石子游戏 VI - 方法一：贪心 + 排序
#
# 【算法思路】
# 任选石子 i 时，Alice 拿则相对分差增加 aliceValues[i]，Bob 拿则相对分差减少 bobValues[i]，两者之差为 aliceValues[i] + bobValues[i]。
# 因此每个石子的综合价值为 a[i] + b[i]，双方最优策略都是优先拿综合价值最大的石子。
# 按 a[i] + b[i] 降序排序后，Alice 依次取偶数下标、Bob 取奇数下标，最后比较两人总分返回 1、-1 或 0。
#
# 【图示推演】
# 以 aliceValues = [1, 3], bobValues = [2, 1] 为例：
#   综合价值 (a+b, i)：[(3, 0), (4, 1)] -> 降序为 [(4, 1), (3, 0)]
#   k=0 (Alice 取 i=1)：a += 3 -> a = 3
#   k=1 (Bob 取 i=0)：b += 2 -> b = 2；a > b 返回 1
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，按综合价值排序耗时 O(n log n)。
# 空间复杂度：O(n)，存储综合价值与下标对。
# ============================================================================

class Solution:
    def stoneGameVI(self, aliceValues: list[int], bobValues: list[int]) -> int:
        vals = [(a + b, i) for i, (a, b) in enumerate(zip(aliceValues, bobValues))]
        # 按综合价值 a+b 降序排序
        vals.sort(reverse=True)
        # Alice 取偶数位，Bob 取奇数位分别求和
        a = sum(aliceValues[i] for _, i in vals[::2])
        b = sum(bobValues[i] for _, i in vals[1::2])
        if a > b:
            return 1
        if a < b:
            return -1
        return 0
