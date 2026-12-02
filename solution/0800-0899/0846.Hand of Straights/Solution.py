# ============================================================================
# 846. 一手顺子 - 方法一：排序 + 哈希表贪心
# 【算法思路】
# 若总牌数不能被 groupSize 整除，必然无法分组，直接返回 false。
# 将手牌升序排序并用哈希表 cnt 统计每张牌的剩余数量；按从小到大的顺序遍历排序后的牌 x：若 cnt[x] > 0，则 x 必须是当前某一组顺子的最小起点。
# 贪心地将连续的 groupSize 张牌 x, x+1, ..., x+groupSize-1 的计数各减 1；若其中任一张牌缺失（计数为 0），则无解返回 false。
# 【图示推演】
# 以 hand = [1,2,3,6,2,3,4,7,8], groupSize = 3 为例：
#   排序: [1,2,2,3,3,4,6,7,8]，cnt = {1:1, 2:2, 3:2, 4:1, 6:1, 7:1, 8:1}
#   x=1 -> 消耗 [1,2,3] -> cnt 剩 {2:1, 3:1, 4:1, 6:1, 7:1, 8:1}
#   x=2 -> 消耗 [2,3,4] -> cnt 剩 {6:1, 7:1, 8:1}
#   x=6 -> 消耗 [6,7,8] -> 全部消耗完毕，返回 true。
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序耗时 O(n log n)，每张牌在哈希表中最多被增减各一次。
# 空间复杂度：O(n)，用于哈希表存储牌面频次。
# ============================================================================

class Solution:
    def isNStraightHand(self, hand: list[int], groupSize: int) -> bool:
        if len(hand) % groupSize:
            return False
        cnt = Counter(hand)
        # 按牌面升序遍历，遇到仍有剩余的牌 x 即作为顺子起点
        for x in sorted(hand):
            if cnt[x]:
                for y in range(x, x + groupSize):
                    # 若连续 groupSize 张牌中缺牌则返回 False，否则各减 1
                    if cnt[y] == 0:
                        return False
                    cnt[y] -= 1
        return True
