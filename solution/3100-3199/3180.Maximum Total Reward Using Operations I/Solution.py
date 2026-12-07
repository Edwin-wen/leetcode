# ============================================================================
# 3180. 执行操作可获得的最大总奖励 I - 方法一：排序 + 记忆化搜索 + 二分查找
#
# 【算法思路】
# 每次只能选择严格大于当前总奖励 x 的元素，因此将 rewardValues 升序排序后，所有可选元素必然位于某个后缀区间内。
# 定义 dfs(x) 表示当前总奖励为 x 时，后续还能额外获得的最大奖励和。
# 通过二分查找定位第一个严格大于 x 的下标 i，枚举其后所有元素 v，取 max(v + dfs(x + v))，并借助记忆化数组 f 避免重复计算（总奖励上界小于 2 * max(rewardValues)）。
#
# 【图示推演】
# 以 rewardValues = [1, 1, 3, 3] 为例：
#   dfs(0): 大于 0 的元素有 [1, 1, 3, 3]
#     选 1 -> 1 + dfs(1): 大于 1 的元素有 [3, 3] -> 选 3 得 3 + dfs(4) = 3，总计 4
#     选 3 -> 3 + dfs(3): 无大于 3 的元素 -> 得 3
#   最终 dfs(0) = 4
#
# 【复杂度分析】
# 时间复杂度：O(n * (log n + M))，空间复杂度：O(M)，其中 M = 2 * max(rewardValues)。
# ============================================================================

class Solution:
    def maxTotalReward(self, rewardValues: list[int]) -> int:
        @cache
        def dfs(x: int) -> int:
            # 二分查找第一个严格大于 x 的元素下标
            i = bisect_right(rewardValues, x)
            ans = 0
            for v in rewardValues[i:]:
                # 枚举可选奖励值并记忆化递归更新最大收益
                ans = max(ans, v + dfs(x + v))
            return ans

        rewardValues.sort()
        return dfs(0)
