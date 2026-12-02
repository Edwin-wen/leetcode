# ============================================================================
# 1659. 最大化网格幸福感 - 方法二：轮廓线记忆化搜索
#
# 【算法思路】
# 按格子逐个搜索 pos = 0 .. m*n - 1，用长度为 n 的三进制数 pre 维护最近 n 个已填格子的状态（轮廓线）。
# 当前格 pos 的上方邻居状态为 up = pre / 3^(n-1)，左侧邻居状态为 left = pre % 3（第 0 列时为 0）。
# 枚举当前格填 0/1/2，滚动更新轮廓线 cur = (pre % 3^(n-1)) * 3 + i，累加自身幸福感与 h[up][i] + h[left][i] 后递归。
#
# 【图示推演】
#   假设 n = 3，轮廓线 pre 保存最近 3 格 [up, ..., left]：
#     当前格 pos 填 i 后，弹出最高位 up，低位左移并拼入 i -> cur = (pre % 3^(n-1)) * 3 + i
#     本步增量 = 自身(0/120/40) + h[up][i] + h[left][i]
#     递归求解 dfs(pos + 1, cur, nic, nec) 并取最大值
#
# 【复杂度分析】
# 时间复杂度：O(m * n * 3^n * ic * ec)，每个状态仅需枚举 3 种填法。
# 空间复杂度：O(m * n * 3^n * ic * ec)，记忆化搜索状态表空间。
# ============================================================================

class Solution:
    def getMaxGridHappiness(
        self, m: int, n: int, introvertsCount: int, extrovertsCount: int
    ) -> int:
        @cache
        def dfs(pos: int, pre: int, ic: int, ec: int) -> int:
            if pos == m * n or (ic == 0 and ec == 0):
                return 0
            ans = 0
            # 轮廓线最高位为上方邻居状态 up
            up = pre // p
            # 轮廓线最低位为左侧邻居状态 left（第 0 列为 0）
            left = 0 if pos % n == 0 else pre % 3
            for i in range(3):
                if (i == 1 and ic == 0) or (i == 2 and ec == 0):
                    continue
                # 滚动轮廓线：去掉 up 并在末尾加入当前格状态 i
                cur = pre % p * 3 + i
                # 计算与上、左邻居的幸福感修正之和
                a = h[up][i] + h[left][i]
                b = dfs(pos + 1, cur, ic - (i == 1), ec - (i == 2))
                c = 0
                if i == 1:
                    c = 120
                elif i == 2:
                    c = 40
                ans = max(ans, a + b + c)
            return ans

        p = pow(3, n - 1)
        h = [[0, 0, 0], [0, -60, -10], [0, -10, 40]]
        return dfs(0, 0, introvertsCount, extrovertsCount)
