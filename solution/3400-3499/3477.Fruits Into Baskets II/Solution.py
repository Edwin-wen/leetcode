# ============================================================================
# 3477. 水果成篮 II - 方法一：模拟
# 【题目描述】
# 给你两个长度为 n 的整数数组，fruits 和 baskets，其中 fruits[i] 表示第 i 种水果的 数量，baskets[j] 表示第 j 个篮子的 容量。
#
# 你需要对 fruits 数组从左到右按照以下规则放置水果：
#
# - 每种水果必须放入第一个 容量大于等于 该水果数量的 最左侧可用篮子 中。
#
# - 每个篮子只能装 一种 水果。
#
# - 如果一种水果 无法放入 任何篮子，它将保持 未放置。
#
# 返回所有可能分配完成后，剩余未放置的水果种类的数量。
#
# 示例 1
#
# 输入： fruits = [4,2,5], baskets = [3,5,4]
#
# 输出： 1
#
# 解释：
#
# - fruits[0] = 4 放入 baskets[1] = 5。
#
# - fruits[1] = 2 放入 baskets[0] = 3。
#
# - fruits[2] = 5 无法放入 baskets[2] = 4。
#
# 由于有一种水果未放置，我们返回 1。
#
# 示例 2
#
# 输入： fruits = [3,6,1], baskets = [6,4,7]
#
# 输出： 0
#
# 解释：
#
# - fruits[0] = 3 放入 baskets[0] = 6。
#
# - fruits[1] = 6 无法放入 baskets[1] = 4（容量不足），但可以放入下一个可用的篮子 baskets[2] = 7。
#
# - fruits[2] = 1 放入 baskets[1] = 4。
#
# 由于所有水果都已成功放置，我们返回 0。
#
# 提示：
#
# - n == fruits.length == baskets.length
#
# - 1 <= n <= 100
#
# - 1 <= fruits[i], baskets[i] <= 1000
#
# 【算法思路】
# 题目数据规模较小（n <= 100），可直接按题意顺序模拟：用布尔数组 vis 记录每个篮子是否已被占用，初始未放置水果数 ans = n。
# 从左到右遍历每种水果数量 x，在内层从左到右扫描篮子数组，找到第一个满足容量 >= x 且未被占用的篮子 i。
# 若找到则标记 vis[i] = true 并将 ans 减 1 后立即跳出内层循环；全部遍历结束后返回剩余未放置的水果种类数 ans。
# 【图示推演】
# 以 fruits = [4, 2, 5], baskets = [3, 5, 4] 为例（初始 ans = 3, vis = [F, F, F]）：
#   x = 4: 扫描 baskets -> i=0(3<4), i=1(5>=4, 未用) -> 占用 i=1, vis=[F,T,F], ans=2
#   x = 2: 扫描 baskets -> i=0(3>=2, 未用)           -> 占用 i=0, vis=[T,T,F], ans=1
#   x = 5: 扫描 baskets -> i=0(已用), i=1(已用), i=2(4<5) -> 无法放置, ans=1
#   最终返回 1。
# 【复杂度分析】
# 时间复杂度：O(n^2)，其中 n 为数组长度，外层遍历水果、内层最坏扫描全部篮子。
# 空间复杂度：O(n)，用于存储篮子占用标记数组 vis。
# ============================================================================

class Solution:
    def numOfUnplacedFruits(self, fruits: list[int], baskets: list[int]) -> int:
        n = len(fruits)
        # vis 记录篮子占用情况，ans 初始为全部水果种类数
        vis = [False] * n
        ans = n
        for x in fruits:
            for i, y in enumerate(baskets):
                # 顺序查找第一个容量足够且未使用的篮子并放置
                if y >= x and not vis[i]:
                    vis[i] = True
                    ans -= 1
                    break
        return ans
