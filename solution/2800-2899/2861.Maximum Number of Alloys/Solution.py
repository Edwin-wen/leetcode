# ============================================================================
# 2861. 最大合金数 - 方法一：二分查找
#
# 【算法思路】
# 所有合金必须由同一台机器制造，且制造数量 target 越大所需花费单调不减，满足二分答案的单调性。
# 判定函数 isValid(target)：枚举每台机器，计算制造 target 份合金所需补购的每种金属费用之和，
# 即 sum(max(0, target * composition[i][j] - stock[j]) * cost[j])，只要存在一台机器总费用 <= budget 即返回 true。
# 在区间 [0, budget + stock[0]] 上二分查找最大的可行 target（Python 版本对每台机器分别二分后取最大值）。
#
# 【图示推演】
# 以 n=3, budget=15, composition=[[1,1,1],[1,1,10]], stock=[0,0,0], cost=[1,2,3] 为例：
#   target=2: 机器 0 费用 = 2*(1+2+3) = 12 <= 15 -> 可行
#   target=3: 机器 0 费用 = 3*(1+2+3) = 18 > 15，机器 1 费用更大 -> 不可行
#   二分收敛到最大可行合金数 2
#
# 【复杂度分析】
# 时间复杂度：O(n * k * log M)，其中 M <= 2 * 10^8 为产量上界。
# 空间复杂度：O(1)。
# ============================================================================

class Solution:
    def maxNumberOfAlloys(
        self,
        n: int,
        k: int,
        budget: int,
        composition: list[list[int]],
        stock: list[int],
        cost: list[int],
    ) -> int:
        ans = 0
        # 枚举每台机器，分别二分其最大可制造合金数
        for c in composition:
            l, r = 0, budget + stock[0]
            while l < r:
                mid = (l + r + 1) >> 1
                # 计算制造 mid 份合金所需补购金属的总费用
                s = sum(max(0, mid * x - y) * z for x, y, z in zip(c, stock, cost))
                if s <= budget:
                    l = mid
                else:
                    r = mid - 1
            # 用当前机器的最大产量更新全局答案
            ans = max(ans, l)
        return ans
