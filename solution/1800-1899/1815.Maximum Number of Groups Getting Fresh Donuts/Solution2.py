# ============================================================================
# 1815. 得到新鲜甜甜圈的最多组数 - 方法二：按组状压 + 记忆化搜索
#
# 【算法思路】
# 先将人数为 batchSize 整数倍的组贪心计入答案，仅保留余数非 0 的组构成数组 g。
# 用二进制掩码 state 表示哪些组已被安排，dfs(state, x) 表示已安排集合 state、当前前缀余数 x 时的最大开心组数。
# 每次枚举尚未安排的组，利用 vis 数组对相同余数去重剪枝，若 x == 0 则当前安排的一组开心加 1。
#
# 【图示推演】
# batchSize = 3, groups = [1, 2, 3, 4, 5, 6]
#   余 0 组数 = 2, 非零余数组 g = [1, 2, 1, 2]
#   dfs(0, 0): 选 1 或 2(同余数去重) -> 依次凑出余数 0
#   返回 2 + dfs(0, 0) = 4。
#
# 【复杂度分析】
# 时间复杂度：O(2^m * m)，其中 m 为余数非 0 的组数（经同余去重剪枝实际远小）。
# 空间复杂度：O(2^m)，记忆化缓存空间。
# ============================================================================

class Solution:
    def maxHappyGroups(self, batchSize: int, groups: list[int]) -> int:
        @cache
        def dfs(state, x):
            if state == mask:
                return 0
            vis = [False] * batchSize
            res = 0
            for i, v in enumerate(g):
                # 枚举未安排的组，并对相同余数去重剪枝
                if state >> i & 1 == 0 and not vis[v]:
                    vis[v] = True
                    y = (x + v) % batchSize
                    res = max(res, dfs(state | 1 << i, y))
            # 当前前缀余数为 0 时，本轮新安排的一组开心加 1
            return res + (x == 0)

        g = [v % batchSize for v in groups if v % batchSize]
        mask = (1 << len(g)) - 1
        # 余数为 0 的组直接贪心计入答案，再加上非零组的最优解
        return len(groups) - len(g) + dfs(0, 0)
