# ============================================================================
# 2611. 老鼠和奶酪 - 方法一：贪心 + 排序
# 【算法思路】
# 先假设全部奶酪都由第二只老鼠吃掉，再从中选出 k 块改由第一只老鼠吃掉。
# 第 i 块奶酪改分给第一只老鼠时，总得分的增量为 reward1[i] - reward2[i]。
# 为使总得分最大，将所有下标按 reward1[i] - reward2[i] 降序排序，前 k 个取 reward1，其余取 reward2 即可。
# 【图示推演】
# reward1 = [1, 1, 3, 4], reward2 = [4, 4, 1, 1], k = 2：
#   差值 diff = [-3, -3, 2, 3]
#   按差值降序排列下标 idx = [3, 2, 0, 1]
#   前 k=2 块由老鼠 1 吃: 4 + 3 = 7；其余由老鼠 2 吃: 4 + 4 = 8 -> 总分 15
# 【复杂度分析】
# 时间复杂度：O(n log n)，其中 n 为奶酪数量。
# 空间复杂度：O(n)，用于存储下标数组及排序栈空间。
# ============================================================================

class Solution:
    def miceAndCheese(self, reward1: list[int], reward2: list[int], k: int) -> int:
        n = len(reward1)
        # 按收益差降序排列下标，前 k 块取 reward1，其余取 reward2
        idx = sorted(range(n), key=lambda i: reward1[i] - reward2[i], reverse=True)
        return sum(reward1[i] for i in idx[:k]) + sum(reward2[i] for i in idx[k:])
