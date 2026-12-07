# ============================================================================
# 3728. 边界与内部和相等的稳定子数组 - 方法一：前缀和 + 哈希表 + 枚举
#
# 【算法思路】
# 设前缀和 s[i] = sum(capacity[0..i-1])。子数组 [l..r]（r - l >= 2）稳定的充要条件为：
# capacity[l] == capacity[r] 且 s[r] - s[l + 1] == capacity[l]，即 capacity[l] + s[l + 1] == s[r]。
# 枚举右端点 r（从 2 到 n-1），先将刚满足长度 >= 3 的左端点 l = r - 2 对应的二元组
# (capacity[l], capacity[l] + s[l + 1]) 记入哈希表，再查询 (capacity[r], s[r]) 的出现次数累加到答案。
#
# 【图示推演】
# 以 capacity = [9, 3, 3, 3, 9] 为例，前缀和 s = [0, 9, 12, 15, 18, 27]：
# r = 2, l = 0: 插入 (9, 9+9=18)，查询 (3, 12) -> 0
# r = 3, l = 1: 插入 (3, 3+12=15)，查询 (3, 15) -> 1（子数组 [3,3,3]）
# r = 4, l = 2: 插入 (3, 3+15=18)，查询 (9, 18) -> 1（子数组 [9,3,3,3,9]）
# 总计返回 2。
#
# 【复杂度分析】
# 时间复杂度：O(n)，预处理前缀和与单次枚举右端点均为线性时间。
# 空间复杂度：O(n)，用于存储前缀和数组与哈希表。
# ============================================================================

class Solution:
    def countStableSubarrays(self, capacity: list[int]) -> int:
        # 利用 accumulate 生成前缀和数组 s
        s = list(accumulate(capacity, initial=0))
        n = len(capacity)
        ans = 0
        cnt = defaultdict(int)
        for r in range(2, n):
            l = r - 2
            # 插入新满足长度 >= 3 的左端点 l = r - 2 的特征键
            cnt[(capacity[l], capacity[l] + s[l + 1])] += 1
            # 累加与当前右端点 r 匹配的左端点计数
            ans += cnt[(capacity[r], s[r])]
        return ans
