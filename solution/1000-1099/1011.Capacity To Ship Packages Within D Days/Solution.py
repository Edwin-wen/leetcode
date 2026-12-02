# ============================================================================
# 1011. 在 D 天内送达包裹的能力 - 方法一：二分查找
#
# 【算法思路】
# 船的最低运载能力至少要装下最重的单个包裹 max(weights)，至多一次装完所有包裹 sum(weights)。
# 运载能力越大，按顺序装运所需的天数越少，具备单调性，因此可在 [max(weights), sum(weights)] 区间内二分查找最小可行能力。
# 判定函数 check(mx) 贪心按顺序装船：累加当前船载重，若超过 mx 则开启新的一天并将当前包裹放至下一天，最终判断所需天数是否不超过 days。
#
# 【图示推演】
# 以 weights = [1,2,3,4,5,6,7,8,9,10], days = 5 为例：
# 下界 left = max = 10，上界 right = sum = 55
# mid = 32 -> 2 天 <= 5 -> 收缩右边界 right = 32
# mid = 21 -> 3 天 <= 5 -> 收缩右边界 right = 21
# mid = 15 -> [1..5][6,7][8][9][10] 共 5 天 <= 5 -> right = 15
# mid = 14 -> 需 6 天 > 5 -> left = 15，最终收敛于 15。
#
# 【复杂度分析】
# 时间复杂度：O(n log(sum(weights)))，每次二分判定需 O(n) 顺序扫描包裹。
# 空间复杂度：O(1)，仅使用常数额外空间。
#
# 【语言实现说明】
# Python 版本借助 bisect_left 配合 key=check 在 range(left, right) 中定位首个判定为 True 的运力值。
# ============================================================================

class Solution:
    def shipWithinDays(self, weights: list[int], days: int) -> int:
        # 定义判定函数：模拟在运载能力 mx 下顺序装船所需天数是否 <= days
        def check(mx):
            ws, cnt = 0, 1
            for w in weights:
                ws += w
                # 当前天超载时，开启新的一天并将当前包裹作为新一天首件货物
                if ws > mx:
                    cnt += 1
                    ws = w
            return cnt <= days

        left, right = max(weights), sum(weights) + 1
        # 二分查找区间内首个使 check 返回 True 的最小运力
        return left + bisect_left(range(left, right), True, key=check)
