# ============================================================================
# 3378. 统计最小公倍数图中的连通块数目 - 方法一：倍数枚举 + 并查集
# 【题目描述】
# 给你一个长度为 n 的整数数组 nums 和一个 正 整数 threshold 。
#
# 有一张 n 个节点的图，其中第 i 个节点的值为 nums[i] 。如果两个节点对应的值满足 lcm(nums[i], nums[j]) <= threshold ，那么这两个节点在图中有一条 无向 边连接。
#
# 请你返回这张图中 连通块 的数目。
#
# 一个 连通块 指的是一张图中的一个子图，子图中任意两个节点都存在路径相连，且子图中没有任何一个节点与子图以外的任何节点有边相连。
#
# lcm(a, b) 的意思是 a 和 b 的 最小公倍数 。
#
# 示例 1：
#
# 输入：nums = [2,4,8,3,9], threshold = 5
#
# 输出：4
#
# 解释：
#
# [图示见题面]
#
# 四个连通块分别为 (2, 4) ，(3) ，(8) ，(9) 。
#
# 示例 2：
#
# 输入：nums = [2,4,8,3,9,12], threshold = 10
#
# 输出：2
#
# 解释：
#
# [图示见题面]
#
# 两个连通块分别为 (2, 3, 4, 8, 9) 和 (12) 。
#
# 提示：
#
# - 1 <= nums.length <= 10^5
#
# - 1 <= nums[i] <= 10^9
#
# - nums 中所有元素互不相同。
#
# - 1 <= threshold <= 2 * 10^5
#
# 【算法思路】
# 若两数 a, b 满足 lcm(a, b) <= threshold，则它们的公倍数 m = lcm(a, b) 也在 [1, threshold] 范围内。因此无需两两枚举数对，只需将数组中每个不超过 threshold 的数 num 与其所有倍数 j = num, 2*num, ... <= threshold 在并查集中合并。
# 所有大于 threshold 的数无法与任何其他数连边，各自独立成为一个连通块；最后统计所有元素在并查集中的不同根节点数（大于 threshold 的数直接计入）即可。
# 【图示推演】
# 示例: nums = [2, 4, 8, 3, 9], threshold = 5
# num=2: 合并 (2, 2), (2, 4)
# num=4: 合并 (4, 4); num=3: 合并 (3, 3)
# num=8, 9 > 5: 各自独立成块
# 最终不同连通块: {2, 4}, {3}, {8}, {9} -> 返回 4
# 【复杂度分析】
# 时间复杂度：O((n + threshold * log(threshold)) * alpha(threshold))，调和级数枚举倍数。空间复杂度：O(threshold)。
# ============================================================================

class DSU:
    def __init__(self, n):
        self.parent = {i: i for i in range(n)}
        self.rank = {i: 0 for i in range(n)}

    def make_set(self, v):
        self.parent[v] = v
        self.rank[v] = 1

    # 带路径压缩的并查集查找根节点
    def find(self, x):
        if self.parent[x] != x:
            self.parent[x] = self.find(self.parent[x])
        return self.parent[x]

    def union_set(self, u, v):
        u = self.find(u)
        v = self.find(v)
        if u != v:
            if self.rank[u] < self.rank[v]:
                u, v = v, u
            self.parent[v] = u
            if self.rank[u] == self.rank[v]:
                self.rank[u] += 1


class Solution:
    def countComponents(self, nums, threshold):
        dsu = DSU(threshold + 1)

        for num in nums:
            # 将每个 num 与其不超过 threshold 的所有倍数合并
            for j in range(num, threshold + 1, num):
                dsu.union_set(num, j)

        unique_parents = set()
        for num in nums:
            # 大于 threshold 的数独立成块，其余数按根节点去重
            if num > threshold:
                unique_parents.add(num)
            else:
                unique_parents.add(dsu.find(num))

        return len(unique_parents)
