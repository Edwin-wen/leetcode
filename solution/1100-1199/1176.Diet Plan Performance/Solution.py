# ============================================================================
# 1176. 健身计划评估 - 方法一：前缀和
# 【算法思路】
# 预处理长度为 n + 1 的前缀和数组 s，其中 s[i] 表示前 i 天的卡路里总和。
# 枚举每个连续 k 天子数组的起点 i ∈ [0, n - k]，在 O(1) 时间内求得区间和 t = s[i + k] - s[i]，若 t < lower 则减 1 分，若 t > upper 则加 1 分。
# 【图示推演】
# 以 calories = [1, 2, 3, 4, 5], k = 1, lower = 3, upper = 3 为例：
#   前缀和 s = [0, 1, 3, 6, 10, 15]
#   各窗口和 t = [1(<3: -1), 2(<3: -1), 3(0), 4(>3: +1), 5(>3: +1)]
#   总分 ans = -1 - 1 + 0 + 1 + 1 = 0。
# 【复杂度分析】
# 时间复杂度：O(n)，构造前缀和与枚举窗口各需线性时间；空间复杂度：O(n)。
# ============================================================================

class Solution:
    def dietPlanPerformance(
        self, calories: list[int], k: int, lower: int, upper: int
    ) -> int:
        # 构造带前导 0 的前缀和数组 s
        s = list(accumulate(calories, initial=0))
        ans, n = 0, len(calories)
        for i in range(n - k + 1):
            # 计算长度为 k 的窗口总卡路里并按规则计分
            t = s[i + k] - s[i]
            if t < lower:
                ans -= 1
            elif t > upper:
                ans += 1
        return ans
