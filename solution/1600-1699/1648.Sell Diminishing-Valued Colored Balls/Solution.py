# ============================================================================
# 1648. 销售价值减少的颜色球 - 方法一：贪心 + 优化模拟
#
# 【算法思路】
# 为使总价值最大，每次贪心卖出当前库存最高的颜色球。
# 将 inventory 降序排列后，维护当前并列最高库存的颜色数 cnt = i 与下一档库存 nxt。
# 每批最多可卖出 tot = cnt * (inventory[0] - nxt) 个球，用等差数列求和公式批量累加价值，
# 若 tot > orders 则拆分为整轮 decr = orders / cnt 与余数 orders % cnt，最后对 10^9 + 7 取模。
#
# 【图示推演】
# 示例：inventory = [2, 5], orders = 4 -> 降序为 [5, 2]
#   轮次 1：最高档 5（cnt=1），nxt=2，差值 x=3，tot=1*3=3 <= 4
#     卖出 5,4,3 -> 价值 (3+5)*3/2*1 = 12，inventory[0] 降至 2，剩余 orders = 1
#   轮次 2：最高档 2（cnt=2），nxt=0，差值 x=2，tot=2*2=4 > 1
#     decr = 1/2 = 0，余数 1%2 = 1 -> 卖出 1 个价值为 2 的球，总价值 12 + 2 = 14
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序耗时 O(n log n)，双指针批量模拟耗时 O(n)。
# 空间复杂度：O(log n)，排序递归栈空间。
# ============================================================================

class Solution:
    def maxProfit(self, inventory: list[int], orders: int) -> int:
        # 降序排列库存，贪心优先卖出价值最高的球
        inventory.sort(reverse=True)
        mod = 10**9 + 7
        ans = i = 0
        n = len(inventory)
        while orders > 0:
            # 统计当前并列最高库存的颜色数 cnt
            while i < n and inventory[i] >= inventory[0]:
                i += 1
            nxt = 0
            if i < n:
                nxt = inventory[i]
            cnt = i
            x = inventory[0] - nxt
            # 计算本批次降至下一档 nxt 可卖出的总球数
            tot = cnt * x
            if tot > orders:
                decr = orders // cnt
                a1, an = inventory[0] - decr + 1, inventory[0]
                # 剩余订单不足整批，按等差数列累加整轮价值
                ans += (a1 + an) * decr // 2 * cnt
                # 累加余数 orders % cnt 个球的价值
                ans += (inventory[0] - decr) * (orders % cnt)
            else:
                a1, an = nxt + 1, inventory[0]
                # 整批卖出，累加等差数列价值并将最高档更新为 nxt
                ans += (a1 + an) * x // 2 * cnt
                inventory[0] = nxt
            orders -= tot
            ans %= mod
        return ans
