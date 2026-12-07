# ============================================================================
# 3690. 拆分合并数组 - 方法一：BFS
#
# 【算法思路】
# 1. 数组长度 n <= 6，所有可能的状态数至多为 n! <= 720，适合以数组状态为节点、一次拆分合并操作为无权边进行广度优先搜索（BFS）。
# 2. 维护队列 q 和已访问集合 vis；按层扩展时，对当前状态 cur 枚举所有子数组 [l, r]，将其切出后插入剩余数组 remain 的任意位置，生成新状态 nxt。
# 3. 首次从队列中取出等于 nums2 的状态时，当前 BFS 层数 ans 即为最少操作次数。
#
# 【图示推演】
# 示例: nums1 = [3, 1, 2], nums2 = [1, 2, 3]
#   第 0 层: [3, 1, 2] (不等于目标)
#     切出 sub=[3] (l=0,r=0), remain=[1, 2]
#     插入位置 2 -> nxt = [1, 2, 3] (入队)
#   第 1 层: 取出 [1, 2, 3] == target -> 返回 ans = 1
#
# 【复杂度分析】
# 时间复杂度：O(n! * n^4)，至多访问 n! 个状态，每个状态枚举 O(n^2) 个子数组和 O(n) 个插入位置，构造新状态耗时 O(n)。
# 空间复杂度：O(n! * n)，用于存储队列和已访问集合中的状态。
# ============================================================================

class Solution:
    def minSplitMerge(self, nums1: list[int], nums2: list[int]) -> int:
        n = len(nums1)
        target = tuple(nums2)
        start = tuple(nums1)

        q = [start]
        # 用集合记录已访问过的元组状态
        vis = set()
        vis.add(start)

        for ans in count(0):
            t = q
            q = []
            for cur in t:
                if cur == target:
                    return ans
                # 枚举所有可拆分的子数组区间 [l, r]
                for l in range(n):
                    for r in range(l, n):
                        remain = list(cur[:l]) + list(cur[r + 1 :])
                        sub = cur[l : r + 1]
                        # 枚举将子数组插入剩余数组的所有位置
                        for i in range(len(remain) + 1):
                            nxt = tuple(remain[:i] + list(sub) + remain[i:])
                            # 若新状态未访问过则入队
                            if nxt not in vis:
                                vis.add(nxt)
                                q.append(nxt)
