# ============================================================================
# 365. 水壶问题 - 方法一：状态空间搜索（DFS）
#
# 【算法思路】
# 将两个水壶当前的水量 (i, j) 视为一个状态，从初始状态 (0, 0) 出发进行深度优先搜索，并用哈希集合 vis 记录已访问状态防止无限循环。
# 对于状态 (i, j)，若满足 i == z、j == z 或 i + j == z，则说明可以准确量出 target 升水，直接返回 true。
# 否则，从当前状态可转移到 6 种后继状态：
# 1）装满壶 1：(x, j)；2）装满壶 2：(i, y)；
# 3）清空壶 1：(0, j)；4）清空壶 2：(i, 0)；
# 5）壶 1 倒入壶 2：转移量 a = min(i, y - j)，得到 (i - a, j + a)；
# 6）壶 2 倒入壶 1：转移量 b = min(j, x - i)，得到 (i + b, j - b)。
#
# 【图示推演】
# 示例 x = 3, y = 5, target = 4：
#   (0,0) --装满y--> (0,5) --y倒x--> (3,2) --清空x--> (0,2)
#   --y倒x--> (2,0) --装满y--> (2,5) --y倒x--> (3,4)
#   此时 j = 4 == target，返回 true。
#
# 【复杂度分析】
# 时间复杂度：O(xy)，实际每次状态至少有一壶为空或满，可达状态数为 O(x + y)；空间复杂度：O(x + y)，用于 visited 集合与搜索栈。
# ============================================================================

class Solution:
    def canMeasureWater(self, x: int, y: int, z: int) -> bool:
        def dfs(i: int, j: int) -> bool:
            # 遇到已访问状态 (i, j) 立即剪枝，避免死循环
            if (i, j) in vis:
                return False
            vis.add((i, j))
            # 当单壶水量或两壶总量等于 z 时即找到可行方案
            if i == z or j == z or i + j == z:
                return True
            if dfs(x, j) or dfs(i, y) or dfs(0, j) or dfs(i, 0):
                return True
            # 计算相互倾倒时的实际水量 a 与 b 并递归搜索后继状态
            a = min(i, y - j)
            b = min(j, x - i)
            return dfs(i - a, j + a) or dfs(i + b, j - b)

        vis = set()
        return dfs(0, 0)
