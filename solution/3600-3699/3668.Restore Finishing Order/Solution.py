# ============================================================================
# 3668. 重排完成顺序 - 方法一：自定义排序
# 【算法思路】
# 先遍历 order 数组，建立从参赛者 ID 到其完赛名次（下标）的映射数组（或哈希表）d，使得 d[order[i]] = i。
# 随后对 friends 数组按 d[x] 升序自定义排序，即可得到朋友们按实际完成顺序排列的结果。
# 【图示推演】
# 示例 order = [3, 1, 2, 5, 4], friends = [1, 3, 4]：
#   名次映射：d[3]=0, d[1]=1, d[2]=2, d[5]=3, d[4]=4
#   friends 按 d[x] 排序：3(0) < 1(1) < 4(4) -> 返回 [3, 1, 4]
# 【复杂度分析】
# 时间复杂度：O(n + m log m)，其中 n = order.length，m = friends.length；空间复杂度：O(n)。
# ============================================================================

class Solution:
    def recoverOrder(self, order: list[int], friends: list[int]) -> list[int]:
        d = {x: i for i, x in enumerate(order)}
        # 建立 ID 到名次的映射 d，再按 d[x] 排序 friends
        return sorted(friends, key=lambda x: d[x])
