# ============================================================================
# 170. 两数之和 III - 数据结构设计 - 方法一：哈希表
#
# 【算法思路】
# 数据结构需支持动态插入（add）和两数之和查询（find）。使用哈希表 cnt 记录每个加入整数的出现频次。
# add(number)：直接将 cnt[number] 自增 1，保证插入为 O(1) 时间。
# find(value)：枚举哈希表中每个去重后的键 x（频次为 v），计算补数 y = value - x。
# 若 y 存在于 cnt 中，还需区分「两数不同（x != y）」与「两数相同（x == y 且 v > 1）」两种情况，防止同一元素被重复使用。
#
# 【图示推演】
# 操作序列: add(1), add(3), add(5), find(4), find(7)
#   三次 add 后 cnt = {1:1, 3:1, 5:1}
#   find(4): 遍历到 x=1, y=4-1=3, 3 in cnt 且 1 != 3 -> 返回 true
#   find(7): x=1->y=6(无), x=3->y=4(无), x=5->y=2(无) -> 返回 false
#
# 【复杂度分析】
# 时间复杂度：add 为 O(1)，find 为 O(n)，其中 n 为当前已添加的不同数字个数。
# 空间复杂度：O(n)，哈希表存储所有出现过的数字及其频次。
# ============================================================================

class TwoSum:

    def __init__(self):
        self.cnt = defaultdict(int)

    def add(self, number: int) -> None:
        # O(1) 更新数字出现次数
        self.cnt[number] += 1

    def find(self, value: int) -> bool:
        # 遍历哈希表中的不同数字 x 及其频次 v
        for x, v in self.cnt.items():
            y = value - x
            # 只有不同数字配对或同数字频次大于 1 时才有效
            if y in self.cnt and (x != y or v > 1):
                return True
        return False


# Your TwoSum object will be instantiated and called as such:
# obj = TwoSum()
# obj.add(number)
# param_2 = obj.find(value)
