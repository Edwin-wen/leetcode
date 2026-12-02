# ============================================================================
# 638. 大礼包 - 方法一：状态压缩 + 记忆化搜索
#
# 【算法思路】
# 物品种类 n <= 6 且每种需求至多 10 件，因此可用 4 个二进制位编码一种物品的剩余需求量，整个购物清单压缩为一个不超过 24 位的整数 mask。
# 定义 dfs(cur) 返回满足剩余清单 cur 的最低花费：先计算全部按单品原价购买的花费作为基准，再遍历每个大礼包，若该礼包内每种物品均不超过当前剩余需求，则扣除对应位段得到 nxt 并递归转移，同时用哈希表记忆化每个状态。
#
# 【图示推演】
# price = [2, 5], special = [[3,0,5], [1,2,10]], needs = [3, 2]
#   压缩编码 (每项4位): needs=[3,2] -> mask = (2 << 4) | 3 = 0x23
#   dfs(0x23):
#     原价直接买: 3*2 + 2*5 = 16
#     用礼包1 [3,0,5]: 剩 [0,2] -> 5 + dfs(0x20) = 5 + 10 = 15
#     用礼包2 [1,2,10]: 剩 [2,0] -> 10 + dfs(0x02) = 10 + 4 = 14 (最优)
#
# 【复杂度分析】
# 时间复杂度 O(n * k * m^n)，空间复杂度 O(m^n)，其中 n <= 6 为物品种数，k 为大礼包数，m <= 11 为每种需求的状态数。
# ============================================================================

class Solution:
    def shoppingOffers(
        self, price: list[int], special: list[list[int]], needs: list[int]
    ) -> int:
        @cache
        def dfs(cur: int) -> int:
            # 计算当前状态下全部单独购买的基准总价
            ans = sum(p * (cur >> (i * bits) & 0xF) for i, p in enumerate(price))
            for offer in special:
                nxt = cur
                for j in range(len(needs)):
                    # 若大礼包中任一商品超过当前所需数量则中断尝试
                    if (cur >> (j * bits) & 0xF) < offer[j]:
                        break
                    nxt -= offer[j] << (j * bits)
                else:
                    # 完整通过检查（for-else）时采用该礼包并递归取最小值
                    ans = min(ans, offer[-1] + dfs(nxt))
            return ans

        bits, mask = 4, 0
        # 将初始 needs 列表压缩编码为整数 mask
        for i, need in enumerate(needs):
            mask |= need << i * bits
        return dfs(mask)
