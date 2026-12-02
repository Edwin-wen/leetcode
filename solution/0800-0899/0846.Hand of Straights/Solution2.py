# ============================================================================
# 846. 一手顺子 - 方法二：有序映射（平衡树）贪心
# 【算法思路】
# 使用有序映射（如 C++ map、Java TreeMap、Python SortedDict）统计每张牌的出现次数，按键自动升序维护。
# 只要有序映射非空，直接取出当前最小键 x 作为下一组顺子的起点，依次检查并扣减 x, x+1, ..., x+groupSize-1 的计数；若某牌不存在则返回 false，若某牌计数归零则将其从有序映射中删除。
# 相比方法一，无需对原数组排序且不会重复扫描已消耗完的牌。
# 【图示推演】
# 以 hand = [1,2,3,6,2,3,4,7,8], groupSize = 3 为例：
#   有序表: {1:1, 2:2, 3:2, 4:1, 6:1, 7:1, 8:1}
#   取最小键 1 -> 扣减 1,2,3 并删 1 -> {2:1, 3:1, 4:1, 6:1, 7:1, 8:1}
#   取最小键 2 -> 扣减 2,3,4 并全删 -> {6:1, 7:1, 8:1}
#   取最小键 6 -> 扣减 6,7,8 并全删 -> 表空，返回 true。
# 【复杂度分析】
# 时间复杂度：O(n log n)，共 n 次有序映射的插入、查找与删除操作。
# 空间复杂度：O(n)，有序映射最多存储 n 个键值对。
# ============================================================================

class Solution:
    def isNStraightHand(self, hand: list[int], groupSize: int) -> bool:
        if len(hand) % groupSize:
            return False
        cnt = Counter(hand)
        sd = SortedDict(cnt)
        while sd:
            # 取出有序字典 sd 中的最小键 x 作为当前顺子起点
            x = next(iter(sd))
            for y in range(x, x + groupSize):
                # 若顺子中某张牌不存在则返回 False
                if y not in sd:
                    return False
                if sd[y] == 1:
                    # 计数归零时从有序字典中删除该牌
                    del sd[y]
                else:
                    sd[y] -= 1
        return True
