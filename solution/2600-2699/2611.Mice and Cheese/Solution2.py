# ============================================================================
# 2611. 老鼠和奶酪 - 方法二：贪心 + 原地排序
# 【算法思路】
# 先累加所有 reward2[i] 作为初始总分，同时将差值 reward1[i] - reward2[i] 原地写回 reward1[i]。
# 随后将 reward1 降序排序，把最大的 k 个差值累加到总分中，省去额外的下标映射数组。
# 【图示推演】
# reward1 = [1, 1, 3, 4], reward2 = [4, 4, 1, 1], k = 2：
#   初始总分 sum(reward2) = 10，原地更新 reward1 = [-3, -3, 2, 3]
#   降序排序后 reward1 = [3, 2, -3, -3]
#   加上前 k=2 个最大差值: 10 + 3 + 2 = 15
# 【复杂度分析】
# 时间复杂度：O(n log n)，其中 n 为奶酪数量。
# 空间复杂度：O(log n)，原地排序所需栈空间。
# ============================================================================

class Solution:
    def miceAndCheese(self, reward1: list[int], reward2: list[int], k: int) -> int:
        for i, x in enumerate(reward2):
            # 原地将 reward1 更新为收益差并降序取前 k 项累加
            reward1[i] -= x
        reward1.sort(reverse=True)
        return sum(reward2) + sum(reward1[:k])
